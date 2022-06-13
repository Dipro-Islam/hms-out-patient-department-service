package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.PrescriptionDiagnosisSearchDto;
import co.egen.somch.opd.dto.PrescriptionDiagnosisDto;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionDiagnosis;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionDiagnosis;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.predicate.PrescriptionDiagnosisPredicateService.getPrescriptionDiagnosisPredicate;
import static co.egen.somch.opd.service.transform.PrescriptionDiagnosisTransform.mapPrescriptionDiagnosisDto;
import static co.egen.somch.opd.service.transform.PrescriptionDiagnosisTransform.mapPrescriptionDiagnosisDtoList;
import static co.egen.somch.opd.service.transform.PrescriptionTransform.mapPrescriptionDto;

@Service
@AllArgsConstructor
public class PrescriptionDiagnosisService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public List<PrescriptionDiagnosisDto> prescriptionDiagnosisDtoListByPrescriptionId(String id, PrescriptionDto prescriptionDto) {
    final QPrescriptionDiagnosis pdia = QPrescriptionDiagnosis.prescriptionDiagnosis;
    final JPAQuery<PrescriptionDiagnosis> diagnosisQuery = new JPAQuery<>(entityManager);
    var prescriptionDiagnosisList = diagnosisQuery.from(pdia)
        .where(pdia.enabled.eq(true)
            .and(pdia.prescriptionId.eq(id)))
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionDiagnosisList)) {
      return mapPrescriptionDiagnosisDtoList(prescriptionDiagnosisList, prescriptionDto);
    }
    return Collections.EMPTY_LIST;
  }

  public Page<PrescriptionDiagnosisDto> searchPrescriptionDiagnosisList(PrescriptionDiagnosisSearchDto searchDto) {
    Prescription prescription = entityValidationService.validatePrescription(searchDto.getPrescriptionId());
    PrescriptionDto prescriptionDto = mapPrescriptionDto(prescription);
    Predicate predicate = getPrescriptionDiagnosisPredicate(searchDto);

    final QPrescriptionDiagnosis pad = QPrescriptionDiagnosis.prescriptionDiagnosis;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionDiagnosis> query = new JPAQuery<>(entityManager);
    var prescriptionDiagnosisList = query.from(pad)
        .leftJoin(pad.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionDiagnosisDto> resultList = prescriptionDiagnosisList.stream()
        .map(prescriptionDiagnosis -> mapPrescriptionDiagnosisDto(prescriptionDto, prescriptionDiagnosis))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
