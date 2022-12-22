package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionDentalTreatmentPlanDto;
import co.egen.somch.common.dto.opd_service.PrescriptionTherapyDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionTherapySearchDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.repository.PrescriptionTherapyRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.predicate.PrescriptionTherapyPredicateService;
import co.egen.somch.opd.service.transform.PrescriptionTherapyTransform;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.transform.PrescriptionDentalTreatmentPlanTransform.mapPrescriptionDentalTreatmentPlan;


@Service
@AllArgsConstructor
public class PrescriptionTherapyService {
  private final PrescriptionTherapyRepository prescriptionTherapyRepository;
  private final EntityManager entityManager;



  public void updatePrescriptionTherapy(Prescription prescription, List<PrescriptionTherapyDto> prescriptionTherapyDtoList) {
    if (Objects.nonNull(prescription) && !CollectionUtils.isEmpty(prescriptionTherapyDtoList)) {
      List<PrescriptionTherapy> prescriptionTherapyList = prescriptionTherapyDtoList.stream()
        .map(prescriptionTherapyDto -> PrescriptionTherapyTransform.toPrescriptionTherapy(prescription, prescriptionTherapyDto))
        .collect(Collectors.toList());
      prescriptionTherapyRepository.saveAll(prescriptionTherapyList);
    }
  }


  public Page<PrescriptionTherapyDto> searchPrescriptionTherapyPage(PrescriptionTherapySearchDto searchDto) {
    Predicate predicate = PrescriptionTherapyPredicateService.getPredicate(searchDto);
    Pageable pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize(),
      Sort.by("createdDate").descending());

    final QPrescriptionTherapy pad = QPrescriptionTherapy.prescriptionTherapy;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionTherapy> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionTherapy.class));
    var prescriptionTherapyList = querydsl.applySorting(pageable.getSort(), query).from(pad)
      .leftJoin(pad.prescription, p)
      .where(predicate)
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .fetch();

    List<PrescriptionTherapyDto> resultList = prescriptionTherapyList.stream()
      .map(prescriptionTherapy -> PrescriptionTherapyTransform.toPrescriptionTherapyDto(prescriptionTherapy))
      .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<PrescriptionTherapyDto> searchPrescriptionTherapyList(PrescriptionTherapySearchDto searchDto) {
    Predicate predicate = PrescriptionTherapyPredicateService.getPredicate(searchDto);

    final QPrescriptionTherapy pad = QPrescriptionTherapy.prescriptionTherapy;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionTherapy> query = new JPAQuery<>(entityManager);
    var prescriptionTherapyList = query.from(pad)
      .leftJoin(pad.prescription, p)
      .where(predicate)
      .fetch();

    List<PrescriptionTherapyDto> resultList = prescriptionTherapyList.stream()
      .map(prescriptionTherapy -> PrescriptionTherapyTransform.toPrescriptionTherapyDto(prescriptionTherapy))
      .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  /*public List<PrescriptionTherapyDto> prescriptionTherapyDtoListByPrescriptionId(String prescriptionId) {
    final QPrescriptionTherapy ppro = QPrescriptionTherapy.prescriptionTherapy;
    final JPAQuery<PrescriptionTherapy> procedureQuery = new JPAQuery<>(entityManager);
    var prescriptionTherapyList = procedureQuery.from(ppro)
      .where(ppro.enabled.eq(true)
        .and(ppro.prescriptionId.eq(prescriptionId)))
      .fetch();

    if (!CollectionUtils.isEmpty(prescriptionTherapyList)) {
      return PrescriptionTherapyTransform.mapPrescriptionTherapyDtoList(prescriptionTherapyList);
    }
    return Collections.EMPTY_LIST;
  }




  public void updatePrescriptionTherapyByPrescriptionId(Prescription prescription, List<PrescriptionTherapyDto> requestedPrescriptionTherapyDtoList) {
    if (Objects.nonNull(prescription) && !CollectionUtils.isEmpty(requestedPrescriptionTherapyDtoList)) {
      List<PrescriptionTherapy> requestedPrescriptionTherapyList = requestedPrescriptionTherapyDtoList.stream()
        .map(prescriptionTherapyDto -> mapPrescriptionTherapy(prescription, prescriptionTherapyDto))
        .collect(Collectors.toList());
      prescriptionTherapyRepository.saveAll(requestedPrescriptionTherapyList);
    }
  }*/
}
