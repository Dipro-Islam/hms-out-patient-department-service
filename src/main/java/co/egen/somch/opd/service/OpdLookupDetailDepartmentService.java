package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.OpdLookupDetailDepartmentSearchDto;
import co.egen.somch.opd.dto.OpdLookupDetailDepartmentDto;
import co.egen.somch.opd.entity.OpdLookupDetailDepartment;
import co.egen.somch.opd.entity.QOpdLookupDetail;
import co.egen.somch.opd.entity.QOpdLookupDetailDepartment;
import co.egen.somch.opd.enums.LookupDetailDepartmentSortKey;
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

import static co.egen.somch.opd.service.predicate.OpdLookupDetailDepartmentPredicateService.getLookupDetailDepartmentPredicate;
import static co.egen.somch.opd.service.transform.OpdLookupDetailDepartmentTransform.prepareLookupDetailDepartmentDto;

@Service
@Transactional
@AllArgsConstructor
public class OpdLookupDetailDepartmentService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public OpdLookupDetailDepartmentDto getLookupDetailDepartmentById(String id) {
    entityValidationService.validateOpdLookupDetailDepartment(id);

    final QOpdLookupDetailDepartment oldd = QOpdLookupDetailDepartment.opdLookupDetailDepartment;
    final QOpdLookupDetail old = new QOpdLookupDetail("old");
    final JPAQuery<OpdLookupDetailDepartment> query = new JPAQuery<>(entityManager);

    var lookupDetailDepartment = query.from(oldd)
        .leftJoin(oldd.opdLookupDetail, old)
        .where(oldd.enabled.eq(true)
            .and(oldd.id.eq(id)))
        .fetchFirst();

    return prepareLookupDetailDepartmentDto(lookupDetailDepartment, new OpdLookupDetailDepartmentDto());
  }

  public Page<OpdLookupDetailDepartmentDto> searchLookupDetailDepartmentPage(OpdLookupDetailDepartmentSearchDto searchDto) {
    Predicate predicate = getLookupDetailDepartmentPredicate(searchDto);
    Pageable pageable = getPageable(searchDto);

    final QOpdLookupDetailDepartment ldd = QOpdLookupDetailDepartment.opdLookupDetailDepartment;
    final QOpdLookupDetail ld = new QOpdLookupDetail("ld");
    final JPAQuery<OpdLookupDetailDepartment> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(OpdLookupDetailDepartment.class));
    var lookupDetailDepartmentList = querydsl.applySorting(pageable.getSort(), query)
        .from(ldd)
        .leftJoin(ldd.opdLookupDetail, ld)
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();

    List<OpdLookupDetailDepartmentDto> resultList = lookupDetailDepartmentList.stream()
        .map(lookupDetailDepartment -> prepareLookupDetailDepartmentDto(lookupDetailDepartment, new OpdLookupDetailDepartmentDto()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<OpdLookupDetailDepartmentDto> searchLookupDetailDepartmentList(OpdLookupDetailDepartmentSearchDto searchDto) {
    Predicate predicate = getLookupDetailDepartmentPredicate(searchDto);

    final QOpdLookupDetailDepartment ldd = QOpdLookupDetailDepartment.opdLookupDetailDepartment;
    final QOpdLookupDetail ld = new QOpdLookupDetail("ld");
    final JPAQuery<OpdLookupDetailDepartment> query = new JPAQuery<>(entityManager);

    var lookupDetailDepartmentList = query.from(ldd)
        .leftJoin(ldd.opdLookupDetail, ld)
        .where(predicate)
        .fetch();

    List<OpdLookupDetailDepartmentDto> resultList = lookupDetailDepartmentList.stream()
        .map(lookupDetailDepartment -> prepareLookupDetailDepartmentDto(lookupDetailDepartment, new OpdLookupDetailDepartmentDto()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  private Pageable getPageable(OpdLookupDetailDepartmentSearchDto searchDto) {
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
    return LookupDetailDepartmentSortKey.sortKeyMap.get(key);
  }
}
