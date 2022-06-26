package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.PrescriptionMedicationSearchDto;
import co.egen.somch.common.dto.opd_service.PrescriptionMedicationDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionMedication;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionMedication;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.enums.PrescriptionMedicationSortKey;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.opd.service.predicate.PrescriptionMedicationPredicateService.getPrescriptionMedicationPredicate;
import static co.egen.somch.opd.service.transform.PrescriptionMedicationTransform.mapPrescriptionMedicationDto;

@Service
@AllArgsConstructor
public class PrescriptionMedicationService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public void retrievePrescriptionMedication(String id, QPrescription p, Prescription prescription) {
    final QPrescriptionMedication pmed = QPrescriptionMedication.prescriptionMedication;
    final JPAQuery<PrescriptionMedication> medicationQuery = new JPAQuery<>(entityManager);
    var prescriptionMedicationList = medicationQuery.from(pmed)
        .leftJoin(pmed.prescription, p)
        .where(pmed.enabled.eq(true)
            .and(pmed.prescriptionId.eq(id)))
        .fetch();
    prescription.setPrescriptionMedicationList(prescriptionMedicationList);
  }

  public Page<PrescriptionMedicationDto> searchPrescriptionMedicationList(PrescriptionMedicationSearchDto searchDto) {
    entityValidationService.validatePrescription(searchDto.getPrescriptionId());
    Predicate predicate = getPrescriptionMedicationPredicate(searchDto);

    final QPrescriptionMedication pad = QPrescriptionMedication.prescriptionMedication;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionMedication> query = new JPAQuery<>(entityManager);
    var prescriptionMedicationList = query.from(pad)
        .leftJoin(pad.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionMedicationDto> resultList = prescriptionMedicationList.stream()
        .map(prescriptionMedication -> mapPrescriptionMedicationDto(prescriptionMedication))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  public Page<PrescriptionMedicationDto> searchPrescriptionMedicationPage(PrescriptionMedicationSearchDto searchDto) {
    entityValidationService.validatePrescription(searchDto.getPrescriptionId());
    Predicate predicate = getPrescriptionMedicationPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PrescriptionMedicationSortKey.sortKeyMap);

    final QPrescriptionMedication pad = QPrescriptionMedication.prescriptionMedication;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionMedication> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionMedication.class));
    var prescriptionMedicationList = querydsl.applySorting(pageable.getSort(), query).from(pad)
        .leftJoin(pad.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionMedicationDto> resultList = prescriptionMedicationList.stream()
        .map(prescriptionMedication -> mapPrescriptionMedicationDto(prescriptionMedication))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }
}
