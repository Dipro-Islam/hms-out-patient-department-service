package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.OpdLookupDetailSearchDto;
import co.egen.somch.opd.dto.OpdLookupDetailDto;
import co.egen.somch.opd.entity.OpdLookupDetail;
import co.egen.somch.opd.entity.QOpdLookup;
import co.egen.somch.opd.entity.QOpdLookupDetail;
import co.egen.somch.opd.service.enums.LookupDetailSortKey;
import co.egen.somch.opd.repository.OpdLookupRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.common.Utils.getPageable;
import static co.egen.somch.opd.service.predicate.OpdLookupDetailPredicateService.getLookupDetailPredicate;
import static co.egen.somch.opd.service.transform.OpdLookupDetailTransform.prepareLookupDetailDto;

@Service
@Transactional
@AllArgsConstructor
public class OpdLookupDetailService {
  private final OpdLookupRepository lookupRepository;
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public OpdLookupDetailDto getLookupDetailById(String id) {
    entityValidationService.validateLookupDetail(id);

    final QOpdLookup ol = QOpdLookup.opdLookup;
    final QOpdLookupDetail old = QOpdLookupDetail.opdLookupDetail;
    final QOpdLookupDetail oldp = new QOpdLookupDetail("oldp");
    final JPAQuery<OpdLookupDetail> query = new JPAQuery<>(entityManager);

    var lookupDetail = query.from(old)
        .leftJoin(old.parentOpdLookupDetail, oldp)
        .leftJoin(old.opdLookup, ol)
        .where(old.enabled.eq(true)
            .and(old.id.eq(id)))
        .fetchFirst();

    return prepareLookupDetailDto(lookupDetail, OpdLookupDetailDto.builder());
  }

  public Page<OpdLookupDetailDto> searchLookupDetailPage(OpdLookupDetailSearchDto searchDto) {
    Predicate predicate = getLookupDetailPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, LookupDetailSortKey.sortKeyMap);

    final QOpdLookup ol = QOpdLookup.opdLookup;
    final QOpdLookupDetail old = QOpdLookupDetail.opdLookupDetail;
    final QOpdLookupDetail oldp = new QOpdLookupDetail("oldp");

    final JPAQuery<OpdLookupDetail> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(OpdLookupDetail.class));
    var lookupDetailList = querydsl.applySorting(pageable.getSort(), query)
        .from(old)
        .leftJoin(old.parentOpdLookupDetail, oldp)
        .leftJoin(old.opdLookup, ol)
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();

    List<OpdLookupDetailDto> resultList = lookupDetailList.stream()
        .map(lookupDetail -> prepareLookupDetailDto(lookupDetail, OpdLookupDetailDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<OpdLookupDetailDto> searchLookupDetailList(OpdLookupDetailSearchDto searchDto) {
    Predicate predicate = getLookupDetailPredicate(searchDto);

    final QOpdLookup ol = QOpdLookup.opdLookup;
    final QOpdLookupDetail old = QOpdLookupDetail.opdLookupDetail;
    final QOpdLookupDetail oldp = new QOpdLookupDetail("olp");

    final JPAQuery<OpdLookupDetail> query = new JPAQuery<>(entityManager);
    var lookupDetailList = query.from(old)
        .leftJoin(old.parentOpdLookupDetail, oldp)
        .leftJoin(old.opdLookup, ol)
        .where(predicate)
        .fetch();

    List<OpdLookupDetailDto> resultList = lookupDetailList.stream()
        .map(lookupDetail -> prepareLookupDetailDto(lookupDetail, OpdLookupDetailDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
