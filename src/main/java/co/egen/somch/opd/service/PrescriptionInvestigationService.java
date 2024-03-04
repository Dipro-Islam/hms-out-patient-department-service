package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionInvestigationDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.opd.controller.request_dto.PrescriptionInvestigationSearchDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionInvestigation;
import co.egen.somch.opd.repository.PrescriptionInvestigationRepository;
import co.egen.somch.opd.service.enums.PrescriptionInvestigationSortKey;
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
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.opd.service.predicate.PrescriptionInvestigationPredicateService.getPrescriptionInvestigationPredicate;
import static co.egen.somch.opd.service.transform.PrescriptionChronicDiseaseTransform.mapPrescriptionChronicDisease;
import static co.egen.somch.opd.service.transform.PrescriptionInvestigationTransform.*;

@Service
@AllArgsConstructor
public class PrescriptionInvestigationService {

  private final PrescriptionInvestigationRepository prescriptionInvestigationRepository;
  private final EntityManager entityManager;

  @org.springframework.transaction.annotation.Transactional
  public List<PrescriptionInvestigation> savePrescriptionInvestigation(List<PrescriptionInvestigation> prescriptionInvestigationList) {
    prescriptionInvestigationList.forEach(e -> {
      if (Objects.isNull(e.getPrescription()) || Objects.isNull(e.getPrescription().getId())) {
        throw new UserInformException("Prescription id is not present in Prescription Investigation");
      }
    });
    if (!CollectionUtils.isEmpty(prescriptionInvestigationList)) {
      return prescriptionInvestigationRepository.saveAll(prescriptionInvestigationList);
    } else {
      throw new UserInformException("Prescription Investigation List is empty");
    }
  }

  public List<PrescriptionInvestigationDto> prescriptionInvestigationDtoListByPrescriptionId(String prescriptionId) {
    final QPrescriptionInvestigation pinv = QPrescriptionInvestigation.prescriptionInvestigation;
    final JPAQuery<PrescriptionInvestigation> investigationQuery = new JPAQuery<>(entityManager);
    var prescriptionInvestigationList = investigationQuery.from(pinv)
      .where(pinv.enabled.eq(true)
        .and(pinv.prescriptionId.eq(prescriptionId)))
      .fetch();

    if (!CollectionUtils.isEmpty(prescriptionInvestigationList)) {
      return mapPrescriptionInvestigationDtoList(prescriptionInvestigationList);
    }
    return Collections.EMPTY_LIST;
  }

  public Page<PrescriptionInvestigationDto> searchPrescriptionInvestigationList(PrescriptionInvestigationSearchDto searchDto) {
    Predicate predicate = getPrescriptionInvestigationPredicate(searchDto);
    final QPrescriptionInvestigation pad = QPrescriptionInvestigation.prescriptionInvestigation;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionInvestigation> query = new JPAQuery<>(entityManager);
    var prescriptionInvestigationList = query.from(pad)
      .leftJoin(pad.prescription, p)
      .where(predicate)
      .fetch();
    List<PrescriptionInvestigationDto> resultList = prescriptionInvestigationList.stream()
      .map(prescriptionInvestigation -> mapPrescriptionInvestigationDto(prescriptionInvestigation))
      .collect(Collectors.toList());
    return new PageImpl<>(resultList);
  }

  public Page<PrescriptionInvestigationDto> searchPrescriptionInvestigationPage(PrescriptionInvestigationSearchDto searchDto) {
    Predicate predicate = getPrescriptionInvestigationPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PrescriptionInvestigationSortKey.sortKeyMap);
    final QPrescriptionInvestigation pad = QPrescriptionInvestigation.prescriptionInvestigation;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionInvestigation> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionInvestigation.class));
    var prescriptionInvestigationList = querydsl.applySorting(pageable.getSort(), query).from(pad)
      .leftJoin(pad.prescription, p)
      .where(predicate)
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .fetch();
    List<PrescriptionInvestigationDto> resultList = prescriptionInvestigationList.stream()
      .map(prescriptionInvestigation -> mapPrescriptionInvestigationDto(prescriptionInvestigation))
      .collect(Collectors.toList());
    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  @org.springframework.transaction.annotation.Transactional
  public void updatePrescriptionInvestigationByPrescriptionId(Prescription prescription, List<PrescriptionInvestigationDto> requestedPrescriptionInvestigationDtoList) {
    if (Objects.nonNull(prescription) && !CollectionUtils.isEmpty(requestedPrescriptionInvestigationDtoList)) {
      List<PrescriptionInvestigation> requestedPrescriptionInvestigationList = requestedPrescriptionInvestigationDtoList.stream()
        .map(prescriptionInvestigationDto -> mapPrescriptionInvestigation(prescription, prescriptionInvestigationDto))
        .collect(Collectors.toList());
      prescriptionInvestigationRepository.saveAll(requestedPrescriptionInvestigationList);
    }
  }
}
