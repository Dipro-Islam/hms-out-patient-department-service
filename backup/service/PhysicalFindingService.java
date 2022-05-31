package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.PhysicalFindingSearchDto;
import co.egen.somch.opd.dto.PhysicalFindingDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.service.enums.PhysicalFindingSortKey;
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
import static co.egen.somch.opd.service.predicate.PhysicalFindingPredicateService.getPhysicalFindingPredicate;
import static co.egen.somch.opd.service.transform.PhysicalFindingTransform.preparePhysicalFindingDto;

@Service
@Transactional
@AllArgsConstructor
public class PhysicalFindingService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public PhysicalFindingDto getPhysicalFindingById(String id) {
    entityValidationService.validatePhysicalFinding(id);

    final QPhysicalFinding pa = QPhysicalFinding.physicalFinding;
    final QPrescription p = new QPrescription("p");
    final QDynamicGroup dg = new QDynamicGroup("dg");
    final QDynamicGroupDetail dgd = new QDynamicGroupDetail("dgd");
    final QDynamicGroupDetailRelation dgdr = new QDynamicGroupDetailRelation("dgdr");
    final JPAQuery<PhysicalFinding> query = new JPAQuery<>(entityManager);

    var physicalFinding = query.from(pa)
        .leftJoin(pa.prescription, p)
        .leftJoin(pa.dynamicGroup, dg)
        .leftJoin(pa.dynamicGroupDetail, dgd)
        .leftJoin(pa.dynamicGroupDetailRelation, dgdr)
        .where(pa.enabled.eq(true)
            .and(pa.id.eq(id)))
        .fetchFirst();

    return preparePhysicalFindingDto(physicalFinding, PhysicalFindingDto.builder());
  }

  public Page<PhysicalFindingDto> searchPhysicalFinding(PhysicalFindingSearchDto searchDto) {
    Predicate predicate = getPhysicalFindingPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PhysicalFindingSortKey.sortKeyMap);

    final QPhysicalFinding pa = QPhysicalFinding.physicalFinding;
    final QPrescription p = new QPrescription("p");
    final QDynamicGroup dg = new QDynamicGroup("dg");
    final QDynamicGroupDetail dgd = new QDynamicGroupDetail("dgd");
    final QDynamicGroupDetailRelation dgdr = new QDynamicGroupDetailRelation("dgdr");
    final JPAQuery<PhysicalFinding> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PhysicalFinding.class));

    var physicalFindingList = querydsl.applySorting(pageable.getSort(), query)
        .from(pa)
        .leftJoin(pa.prescription, p)
        .leftJoin(pa.dynamicGroup, dg)
        .leftJoin(pa.dynamicGroupDetail, dgd)
        .leftJoin(pa.dynamicGroupDetailRelation, dgdr)
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();

    List<PhysicalFindingDto> resultList = physicalFindingList.stream()
        .map(physicalFinding -> preparePhysicalFindingDto(physicalFinding, PhysicalFindingDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<PhysicalFindingDto> searchPhysicalFindingList(PhysicalFindingSearchDto searchDto) {
    Predicate predicate = getPhysicalFindingPredicate(searchDto);

    final QPhysicalFinding pa = QPhysicalFinding.physicalFinding;
    final QPrescription p = new QPrescription("p");
    final QDynamicGroup dg = new QDynamicGroup("dg");
    final QDynamicGroupDetail dgd = new QDynamicGroupDetail("dgd");
    final QDynamicGroupDetailRelation dgdr = new QDynamicGroupDetailRelation("dgdr");
    final JPAQuery<PhysicalFinding> query = new JPAQuery<>(entityManager);

    var physicalFindingList = query.from(pa)
        .leftJoin(pa.prescription, p)
        .leftJoin(pa.dynamicGroup, dg)
        .leftJoin(pa.dynamicGroupDetail, dgd)
        .leftJoin(pa.dynamicGroupDetailRelation, dgdr)
        .where(predicate)
        .fetch();

    List<PhysicalFindingDto> resultList = physicalFindingList.stream()
        .map(physicalFinding -> preparePhysicalFindingDto(physicalFinding, PhysicalFindingDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
