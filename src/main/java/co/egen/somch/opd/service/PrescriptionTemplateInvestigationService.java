package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateInvestigationDto;
import co.egen.somch.opd.entity.PrescriptionTemplateInvestigation;
import co.egen.somch.opd.entity.QPrescriptionTemplateInvestigation;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;

import static co.egen.somch.opd.service.transform.PrescriptionTemplateInvestigationTransform.mapPrescriptionTemplateInvestigationDtoList;

@Service
@AllArgsConstructor
public class PrescriptionTemplateInvestigationService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public List<PrescriptionTemplateInvestigationDto> prescriptionTemplateInvestigationDtoListByPrescriptionTemplateId(String prescriptionTemplateId) {
    final QPrescriptionTemplateInvestigation pinv = QPrescriptionTemplateInvestigation.prescriptionTemplateInvestigation;
    final JPAQuery<PrescriptionTemplateInvestigation> investigationQuery = new JPAQuery<>(entityManager);
    var prescriptionInvestigationList = investigationQuery.from(pinv)
        .where(pinv.enabled.eq(true)
            .and(pinv.prescriptionTemplateId.eq(prescriptionTemplateId)))
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionInvestigationList)) {
      return mapPrescriptionTemplateInvestigationDtoList(prescriptionInvestigationList);
    }
    return Collections.EMPTY_LIST;
  }

//  public Page<PrescriptionInvestigationDto> searchPrescriptionInvestigationList(PrescriptionInvestigationSearchDto searchDto) {
//    entityValidationService.validatePrescription(searchDto.getPrescriptionId());
//    Predicate predicate = getPrescriptionInvestigationPredicate(searchDto);
//
//    final QPrescriptionInvestigation pad = QPrescriptionInvestigation.prescriptionInvestigation;
//    final QPrescription p = new QPrescription("p");
//    final JPAQuery<PrescriptionInvestigation> query = new JPAQuery<>(entityManager);
//    var prescriptionInvestigationList = query.from(pad)
//        .leftJoin(pad.prescription, p)
//        .where(predicate)
//        .fetch();
//
//    List<PrescriptionInvestigationDto> resultList = prescriptionInvestigationList.stream()
//        .map(prescriptionInvestigation -> mapPrescriptionInvestigationDto(prescriptionInvestigation))
//        .collect(Collectors.toList());
//
//    return new PageImpl<>(resultList);
//  }
//
//  public Page<PrescriptionInvestigationDto> searchPrescriptionInvestigationPage(PrescriptionInvestigationSearchDto searchDto) {
//    entityValidationService.validatePrescription(searchDto.getPrescriptionId());
//    Predicate predicate = getPrescriptionInvestigationPredicate(searchDto);
//    Pageable pageable = getPageable(searchDto, PrescriptionInvestigationSortKey.sortKeyMap);
//
//    final QPrescriptionInvestigation pad = QPrescriptionInvestigation.prescriptionInvestigation;
//    final QPrescription p = new QPrescription("p");
//    final JPAQuery<PrescriptionInvestigation> query = new JPAQuery<>(entityManager);
//    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionInvestigation.class));
//    var prescriptionInvestigationList = querydsl.applySorting(pageable.getSort(), query).from(pad)
//        .leftJoin(pad.prescription, p)
//        .where(predicate)
//        .fetch();
//
//    List<PrescriptionInvestigationDto> resultList = prescriptionInvestigationList.stream()
//        .map(prescriptionInvestigation -> mapPrescriptionInvestigationDto(prescriptionInvestigation))
//        .collect(Collectors.toList());
//
//    return new PageImpl<>(resultList, pageable, query.fetchCount());
//  }
}
