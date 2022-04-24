package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.OpdLookupSearchDto;
import co.egen.somch.opd.dto.OpdLookupDto;
import co.egen.somch.opd.entity.OpdLookup;
import co.egen.somch.opd.entity.QOpdLookup;
import co.egen.somch.opd.enums.LookupSortKey;
import co.egen.somch.opd.enums.SortOrder;
import co.egen.somch.opd.repository.OpdLookupRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.predicate.OpdLookupPredicateService.getLookupPredicate;
import static co.egen.somch.opd.service.transform.OpdLookupTransform.prepareLookupDto;

@Service
@Transactional
@AllArgsConstructor
public class OpdLookupService {
    private final OpdLookupRepository lookupRepository;
    private final EntityValidationService entityValidationService;
    private final EntityManager entityManager;

    public OpdLookupDto getLookupById(String id) {
        entityValidationService.validateLookup(id);

        final QOpdLookup ol = QOpdLookup.opdLookup;
        final QOpdLookup olp = new QOpdLookup("olp");
        final JPAQuery<OpdLookup> query = new JPAQuery<>(entityManager);

        var lookup = query.from(ol)
            .leftJoin(ol.parentOpdLookup, olp)
            .where(ol.enabled.eq(true)
                .and(ol.id.eq(id)))
            .fetchFirst();

        return prepareLookupDto(lookup, new OpdLookupDto());
    }

    public Page<OpdLookupDto> searchLookupPage(OpdLookupSearchDto searchDto) {
        Predicate predicate = getLookupPredicate(searchDto);
        Pageable pageable = getPageable(searchDto);

        final QOpdLookup ol = QOpdLookup.opdLookup;
        final QOpdLookup olp = new QOpdLookup("olp");
        final JPAQuery<OpdLookup> query = new JPAQuery<>(entityManager);
        Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(OpdLookup.class));
        var lookupList = querydsl.applySorting(pageable.getSort(), query)
            .from(ol)
            .leftJoin(ol.parentOpdLookup, olp)
            .where(predicate)
            .limit(pageable.getPageSize())
            .offset(pageable.getOffset())
            .fetch();

        List<OpdLookupDto> resultList = lookupList.stream()
            .map(lookup -> prepareLookupDto(lookup, new OpdLookupDto()))
            .collect(Collectors.toList());

        return new PageImpl<>(resultList, pageable, query.fetchCount());
    }

    public Page<OpdLookupDto> searchLookupList(OpdLookupSearchDto searchDto) {
        Predicate predicate = getLookupPredicate(searchDto);

        final QOpdLookup ol = QOpdLookup.opdLookup;
        final QOpdLookup olp = new QOpdLookup("olp");
        final JPAQuery<OpdLookup> query = new JPAQuery<>(entityManager);

        var lookupList = query.from(ol)
            .leftJoin(ol.parentOpdLookup, olp)
            .where(predicate)
            .fetch();

        List<OpdLookupDto> resultList = lookupList.stream()
            .map(lookup -> prepareLookupDto(lookup, new OpdLookupDto()))
            .collect(Collectors.toList());

        return new PageImpl<>(resultList);
    }

    private Pageable getPageable(OpdLookupSearchDto searchDto) {
        Pageable pageable;
        if (Objects.nonNull(searchDto.getSortKey())) {
            Sort sortCriteria;
            if (searchDto.getSortOrder().equals(SortOrder.DESC.getParamSortOrder())) {
                sortCriteria = Sort.by(convertToSortKey(searchDto.getSortKey())).descending();
            } else {
                sortCriteria = Sort.by(convertToSortKey(searchDto.getSortKey())).ascending();
            }
            pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize(), sortCriteria);
        } else {
            pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize());
        }
        return pageable;
    }

    private String convertToSortKey(String key) {
        return LookupSortKey.sortKeyMap.get(key);
    }
}
