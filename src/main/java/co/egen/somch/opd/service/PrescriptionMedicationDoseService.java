package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.dto.opd_service.PrescriptionMedicationDoseDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionMedicationDoseSearchDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.enums.PrescriptionMedicationDoseSortKey;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.opd.service.predicate.PrescriptionMedicationDosePredicateService.getPrescriptionMedicationDosePredicate;
import static co.egen.somch.opd.service.transform.PrescriptionMedicationDoseTransform.mapPrescriptionMedicationDoseDto;
import static co.egen.somch.opd.service.transform.PrescriptionMedicationDoseTransform.mapPrescriptionMedicationDoseDtoList;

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
    entityValidationService.validatePrescription(searchDto.getPrescriptionId());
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
            .and(d.patientId.eq(searchDto.getPatientId()))
            .and(d.patientRegId.eq(searchDto.getPatientRegId()))
            .and(m.patientId.eq(searchDto.getPatientRegId()))
            .and(m.patientRegId.eq(searchDto.getPatientRegId()))
            .and(d.prescribedById.eq(searchDto.getPrescribedById()))
            .and(d.prescribedByName.contains(searchDto.getPrescribedByName()))
            .and(m.prescribedById.eq(searchDto.getPrescribedById()))
            .and(m.prescribedByName.contains(searchDto.getPrescribedByName()))
            .and(predicate))
        .fetch();

    List<PrescriptionMedicationDoseDto> resultList = prescriptionMedicationDoseList.stream()
        .map(prescriptionMedicationDose -> mapPrescriptionMedicationDoseDto(prescriptionMedicationDose))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  public Page<PrescriptionMedicationDoseDto> searchPrescriptionMedicationDosePage(PrescriptionMedicationDoseSearchDto searchDto) {
    entityValidationService.validatePrescription(searchDto.getPrescriptionId());
    Predicate predicate = getPrescriptionMedicationDosePredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PrescriptionMedicationDoseSortKey.sortKeyMap);

    final QPrescriptionMedicationDose md = QPrescriptionMedicationDose.prescriptionMedicationDose;
    final QPrescriptionMedication m = QPrescriptionMedication.prescriptionMedication;
    final QPrescriptionDose d = QPrescriptionDose.prescriptionDose;
    final QPrescription p = QPrescription.prescription;
    final JPAQuery<PrescriptionMedicationDose> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionMedicationDose.class));

    var prescriptionMedicationDoseList = querydsl.applySorting(pageable.getSort(), query).from(md)
        .leftJoin(md.prescriptionMedication, m).fetchJoin()
        .leftJoin(m.prescription, p).fetchJoin()
        .leftJoin(p.prescriptionDoseList, d).fetchJoin()
        .where(p.enabled.eq(true)
            .and(m.enabled.eq(true))
            .and(d.enabled.eq(true))
            .and(d.patientId.eq(searchDto.getPatientId()))
            .and(d.patientRegId.eq(searchDto.getPatientRegId()))
            .and(m.patientId.eq(searchDto.getPatientRegId()))
            .and(m.patientRegId.eq(searchDto.getPatientRegId()))
            .and(d.prescribedById.eq(searchDto.getPrescribedById()))
            .and(d.prescribedByName.contains(searchDto.getPrescribedByName()))
            .and(m.prescribedById.eq(searchDto.getPrescribedById()))
            .and(m.prescribedByName.contains(searchDto.getPrescribedByName()))
            .and(predicate))
        .fetch();

    List<PrescriptionMedicationDoseDto> resultList = prescriptionMedicationDoseList.stream()
        .map(prescriptionMedicationDose -> mapPrescriptionMedicationDoseDto(prescriptionMedicationDose))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }
}
