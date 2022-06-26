package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.PrescriptionDoseSearchDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDoseDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionDose;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionDose;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.enums.PrescriptionDoseSortKey;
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
import static co.egen.somch.opd.service.predicate.PrescriptionDosePredicateService.getPrescriptionDosePredicate;
import static co.egen.somch.opd.service.transform.PrescriptionDoseTransform.mapPrescriptionDoseDto;

@Service
@AllArgsConstructor
public class PrescriptionDoseService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public void retrievePrescriptionDose(String id, QPrescription p, Prescription prescription) {
    final QPrescriptionDose pdose = QPrescriptionDose.prescriptionDose;
    final JPAQuery<PrescriptionDose> doseQuery = new JPAQuery<>(entityManager);
    var prescriptionDoseList = doseQuery.from(pdose)
        .leftJoin(pdose.prescription, p)
        .where(pdose.enabled.eq(true)
            .and(pdose.prescriptionId.eq(id)))
        .fetch();
    prescription.setPrescriptionDoseList(prescriptionDoseList);
  }

  public Page<PrescriptionDoseDto> searchPrescriptionDoseList(PrescriptionDoseSearchDto searchDto) {
    entityValidationService.validatePrescription(searchDto.getPrescriptionId());
    Predicate predicate = getPrescriptionDosePredicate(searchDto);

    final QPrescriptionDose pad = QPrescriptionDose.prescriptionDose;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionDose> query = new JPAQuery<>(entityManager);
    var prescriptionDoseList = query.from(pad)
        .leftJoin(pad.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionDoseDto> resultList = prescriptionDoseList.stream()
        .map(prescriptionDose -> mapPrescriptionDoseDto(prescriptionDose))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  public Page<PrescriptionDoseDto> searchPrescriptionDosePage(PrescriptionDoseSearchDto searchDto) {
    entityValidationService.validatePrescription(searchDto.getPrescriptionId());
    Predicate predicate = getPrescriptionDosePredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PrescriptionDoseSortKey.sortKeyMap);

    final QPrescriptionDose pad = QPrescriptionDose.prescriptionDose;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionDose> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionDose.class));
    var prescriptionDoseList = querydsl.applySorting(pageable.getSort(), query).from(pad)
        .leftJoin(pad.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionDoseDto> resultList = prescriptionDoseList.stream()
        .map(prescriptionDose -> mapPrescriptionDoseDto(prescriptionDose))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }
}
