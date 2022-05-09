package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.OpdLookupDetailRelationSearchDto;
import co.egen.somch.opd.dto.OpdLookupDetailRelationDto;
import co.egen.somch.opd.entity.OpdLookupDetailRelation;
import co.egen.somch.opd.entity.QOpdLookupDetail;
import co.egen.somch.opd.entity.QOpdLookupDetailRelation;
import co.egen.somch.opd.enums.LookupDetailRelationSortKey;
import co.egen.somch.opd.enums.SortOrder;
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

import static co.egen.somch.opd.service.predicate.OpdLookupDetailRelationPredicateService.getLookupDetailRelationPredicate;
import static co.egen.somch.opd.service.transform.OpdLookupDetailRelationTransform.prepareLookupDetailRelationDto;

@Service
@Transactional
@AllArgsConstructor
public class OpdLookupDetailRelationService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public OpdLookupDetailRelationDto getLookupDetailRelationById(String id) {
    entityValidationService.validateOpdLookupDetailRelation(id);

    final QOpdLookupDetailRelation oldr = QOpdLookupDetailRelation.opdLookupDetailRelation;
    final QOpdLookupDetail oldro = new QOpdLookupDetail("oldro");
    final QOpdLookupDetail oldrm = new QOpdLookupDetail("oldrm");
    final JPAQuery<OpdLookupDetailRelation> query = new JPAQuery<>(entityManager);

    var lookupDetailRelation = query.from(oldr)
        .leftJoin(oldr.opdLookupDetailOne, oldro)
        .leftJoin(oldr.opdLookupDetailMany, oldrm)
        .where(oldr.enabled.eq(true)
            .and(oldr.id.eq(id)))
        .fetchFirst();

    return prepareLookupDetailRelationDto(lookupDetailRelation, new OpdLookupDetailRelationDto());
  }

  public Page<OpdLookupDetailRelationDto> searchLookupDetailRelationPage(OpdLookupDetailRelationSearchDto searchDto) {
    Predicate predicate = getLookupDetailRelationPredicate(searchDto);
    Pageable pageable = getPageable(searchDto);

    final QOpdLookupDetailRelation oldr = QOpdLookupDetailRelation.opdLookupDetailRelation;
    final QOpdLookupDetail oldro = new QOpdLookupDetail("oldro");
    final QOpdLookupDetail oldrm = new QOpdLookupDetail("oldrm");
    final JPAQuery<OpdLookupDetailRelation> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(OpdLookupDetailRelation.class));
    var lookupDetailRelationList = querydsl.applySorting(pageable.getSort(), query)
        .from(oldr)
        .leftJoin(oldr.opdLookupDetailOne, oldro)
        .leftJoin(oldr.opdLookupDetailMany, oldrm)
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();

    List<OpdLookupDetailRelationDto> resultList = lookupDetailRelationList.stream()
        .map(lookupDetailRelation -> prepareLookupDetailRelationDto(lookupDetailRelation, new OpdLookupDetailRelationDto()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<OpdLookupDetailRelationDto> searchLookupDetailRelationList(OpdLookupDetailRelationSearchDto searchDto) {
    Predicate predicate = getLookupDetailRelationPredicate(searchDto);

    final QOpdLookupDetailRelation oldr = QOpdLookupDetailRelation.opdLookupDetailRelation;
    final QOpdLookupDetail oldro = new QOpdLookupDetail("oldro");
    final QOpdLookupDetail oldrm = new QOpdLookupDetail("oldrm");
    final JPAQuery<OpdLookupDetailRelation> query = new JPAQuery<>(entityManager);

    var lookupDetailRelationList = query.from(oldr)
        .leftJoin(oldr.opdLookupDetailOne, oldro)
        .leftJoin(oldr.opdLookupDetailMany, oldrm)
        .where(predicate)
        .fetch();

    List<OpdLookupDetailRelationDto> resultList = lookupDetailRelationList.stream()
        .map(lookupDetailRelation -> prepareLookupDetailRelationDto(lookupDetailRelation, new OpdLookupDetailRelationDto()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  private Pageable getPageable(OpdLookupDetailRelationSearchDto searchDto) {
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
    return LookupDetailRelationSortKey.sortKeyMap.get(key);
  }
}
