package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.PrescriptionMedicationDoseSearchDto;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.dto.PrescriptionMedicationDoseDto;
import co.egen.somch.opd.entity.*;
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

import static co.egen.somch.opd.service.predicate.PrescriptionMedicationDosePredicateService.getPrescriptionMedicationDosePredicate;
import static co.egen.somch.opd.service.transform.PrescriptionMedicationDoseTransform.mapPrescriptionMedicationDoseDto;
import static co.egen.somch.opd.service.transform.PrescriptionMedicationDoseTransform.mapPrescriptionMedicationDoseDtoList;
import static co.egen.somch.opd.service.transform.PrescriptionTransform.mapPrescriptionDto;

@Service
@AllArgsConstructor
public class PrescriptionMedicationDoseService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public List<PrescriptionMedicationDoseDto> prescriptionMedicationDoseDtoListByPrescriptionId(String prescriptionId, PrescriptionDto prescriptionDto) {
    final QPrescriptionMedicationDose md = QPrescriptionMedicationDose.prescriptionMedicationDose;
    final QPrescriptionMedication m = QPrescriptionMedication.prescriptionMedication;
    final QPrescriptionDose d = QPrescriptionDose.prescriptionDose;
    final JPAQuery<PrescriptionMedicationDose> query = new JPAQuery<>(entityManager);

    var prescriptionMedicationDoseList = query.from(md)
        .leftJoin(md.prescriptionMedication, m).fetchJoin()
        .leftJoin(md.prescriptionDose, d).fetchJoin()
        .where((m.enabled.eq(true))
            .and(d.enabled.eq(true))
            .and(m.prescriptionId.eq(prescriptionId)))
/*        .orderBy(m.createdDate.asc())
        .orderBy(d.createdDate.asc())*/
        .orderBy(m.medicationReferenceId.asc())
        .orderBy(m.medicationSequence.asc())
        .orderBy(d.doseSequence.asc())
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionMedicationDoseList)) {
      return mapPrescriptionMedicationDoseDtoList(prescriptionMedicationDoseList, prescriptionDto);
    }
    return Collections.EMPTY_LIST;
  }

  public Page<PrescriptionMedicationDoseDto> searchPrescriptionMedicationDoseList(PrescriptionMedicationDoseSearchDto searchDto) {
    Prescription prescription = entityValidationService.validatePrescription(searchDto.getPrescriptionId());
    PrescriptionDto prescriptionDto = mapPrescriptionDto(prescription);
    Predicate predicate = getPrescriptionMedicationDosePredicate(searchDto);

    final QPrescriptionMedicationDose md = QPrescriptionMedicationDose.prescriptionMedicationDose;
    final QPrescriptionMedication m = QPrescriptionMedication.prescriptionMedication;
    final QPrescriptionDose d = QPrescriptionDose.prescriptionDose;
    final QPrescription p = QPrescription.prescription;
    final JPAQuery<PrescriptionMedicationDose> query = new JPAQuery<>(entityManager);

    var prescriptionMedicationDoseList = query.from(md)
        .leftJoin(md.prescriptionMedication, m).fetchJoin()
        .leftJoin(m.prescription, p).fetchJoin()
        .leftJoin(p.prescriptionDoseList, d).fetchJoin()
        .where(p.enabled.eq(true)
            .and(m.enabled.eq(true))
            .and(d.enabled.eq(true))
            .and(predicate))
        .fetch();

    List<PrescriptionMedicationDoseDto> resultList = prescriptionMedicationDoseList.stream()
        .map(prescriptionMedicationDose -> mapPrescriptionMedicationDoseDto(prescriptionMedicationDose))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
