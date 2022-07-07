package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateDiagnosisDto;
import co.egen.somch.common.dto.opd_service.PrescriptionTemplateDto;
import co.egen.somch.opd.entity.PrescriptionTemplateDiagnosis;
import co.egen.somch.opd.entity.QPrescriptionTemplateDiagnosis;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;

import static co.egen.somch.opd.service.transform.PrescriptionTemplateDiagnosisTransform.mapPrescriptionTemplateDiagnosisDtoList;

@Service
@AllArgsConstructor
public class PrescriptionTemplateDiagnosisService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public List<PrescriptionTemplateDiagnosisDto> prescriptionTemplateDiagnosisDtoListByPrescriptionTemplateId(String prescriptionTemplateId) {
    final QPrescriptionTemplateDiagnosis pdia = QPrescriptionTemplateDiagnosis.prescriptionTemplateDiagnosis;
    final JPAQuery<PrescriptionTemplateDiagnosis> diagnosisQuery = new JPAQuery<>(entityManager);
    var prescriptionTemplateDiagnosisList = diagnosisQuery.from(pdia)
        .where(pdia.enabled.eq(true)
            .and(pdia.prescriptionTemplateId.eq(prescriptionTemplateId)))
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionTemplateDiagnosisList)) {
      return mapPrescriptionTemplateDiagnosisDtoList(prescriptionTemplateDiagnosisList);
    }
    return Collections.EMPTY_LIST;
  }

//  public Page<PrescriptionTemplateDiagnosisDto> searchPrescriptionTemplateDiagnosisList(PrescriptionTemplateDiagnosisSearchDto searchDto) {
//    entityValidationService.validatePrescription(searchDto.getPrescriptionId());
//    Predicate predicate = getPrescriptionDiagnosisPredicate(searchDto);
//
//    final QPrescriptionDiagnosis pad = QPrescriptionDiagnosis.prescriptionDiagnosis;
//    final QPrescription p = new QPrescription("p");
//    final JPAQuery<PrescriptionDiagnosis> query = new JPAQuery<>(entityManager);
//    var prescriptionDiagnosisList = query.from(pad)
//        .leftJoin(pad.prescription, p)
//        .where(predicate)
//        .fetch();
//
//    List<PrescriptionDiagnosisDto> resultList = prescriptionDiagnosisList.stream()
//        .map(prescriptionDiagnosis -> mapPrescriptionDiagnosisDto(prescriptionDiagnosis))
//        .collect(Collectors.toList());
//
//    return new PageImpl<>(resultList);
//  }
//
//  public Page<PrescriptionDiagnosisDto> searchPrescriptionTemplateDiagnosisPage(PrescriptionDiagnosisSearchDto searchDto) {
//    entityValidationService.validatePrescription(searchDto.getPrescriptionId());
//    Predicate predicate = getPrescriptionDiagnosisPredicate(searchDto);
//    Pageable pageable = getPageable(searchDto, PrescriptionDiagnosisSortKey.sortKeyMap);
//
//    final QPrescriptionDiagnosis pad = QPrescriptionDiagnosis.prescriptionDiagnosis;
//    final QPrescription p = new QPrescription("p");
//    final JPAQuery<PrescriptionDiagnosis> query = new JPAQuery<>(entityManager);
//    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionDiagnosis.class));
//    var prescriptionDiagnosisList = querydsl.applySorting(pageable.getSort(), query).from(pad)
//        .leftJoin(pad.prescription, p)
//        .where(predicate)
//        .fetch();
//
//    List<PrescriptionDiagnosisDto> resultList = prescriptionDiagnosisList.stream()
//        .map(prescriptionDiagnosis -> mapPrescriptionDiagnosisDto(prescriptionDiagnosis))
//        .collect(Collectors.toList());
//
//    return new PageImpl<>(resultList, pageable, query.fetchCount());
//  }
}
