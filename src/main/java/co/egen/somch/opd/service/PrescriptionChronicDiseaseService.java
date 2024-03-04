package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionChronicDiseaseDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.opd.controller.request_dto.PrescriptionChronicDiseaseSearchDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionChronicDisease;
import co.egen.somch.opd.repository.PrescriptionChronicDiseaseRepository;
import co.egen.somch.opd.service.enums.PrescriptionChronicDiseaseSortKey;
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
import static co.egen.somch.opd.service.predicate.PrescriptionChronicDiseasePredicateService.getPrescriptionChronicDiseasePredicate;
import static co.egen.somch.opd.service.transform.PrescriptionChronicDiseaseTransform.*;
import static co.egen.somch.opd.service.transform.PrescriptionDiagnosisTransform.mapPrescriptionDiagnosis;

@Service
@AllArgsConstructor
public class PrescriptionChronicDiseaseService {

  private final PrescriptionChronicDiseaseRepository prescriptionChronicDiseaseRepository;
  private final EntityManager entityManager;

  @org.springframework.transaction.annotation.Transactional
  public List<PrescriptionChronicDisease> savePrescriptionChronicDisease(List<PrescriptionChronicDisease> prescriptionChronicDiseaseList) {
    prescriptionChronicDiseaseList.forEach(e -> {
      if (Objects.isNull(e.getPrescription()) || Objects.isNull(e.getPrescription().getId())) {
        throw new UserInformException("Prescription id is not present in Prescription Chronic Disease");
      }
    });
    if (!CollectionUtils.isEmpty(prescriptionChronicDiseaseList)) {
      return prescriptionChronicDiseaseRepository.saveAll(prescriptionChronicDiseaseList);
    } else {
      throw new UserInformException("Prescription Chronic Disease List is empty");
    }
  }

  public List<PrescriptionChronicDiseaseDto> prescriptionChronicDiseaseDtoListByPrescriptionId(String prescriptionId) {
    final QPrescriptionChronicDisease pchr = QPrescriptionChronicDisease.prescriptionChronicDisease;
    final JPAQuery<PrescriptionChronicDisease> chronicQuery = new JPAQuery<>(entityManager);
    var prescriptionChronicDiseaseList = chronicQuery.from(pchr)
      .where(pchr.enabled.eq(true)
        .and(pchr.prescriptionId.eq(prescriptionId)))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionChronicDiseaseList)) {
      return mapPrescriptionChronicDiseaseDtoList(prescriptionChronicDiseaseList);
    }
    return Collections.EMPTY_LIST;
  }

  public Page<PrescriptionChronicDiseaseDto> searchPrescriptionChronicDiseaseList(PrescriptionChronicDiseaseSearchDto searchDto) {
    Predicate predicate = getPrescriptionChronicDiseasePredicate(searchDto);

    final QPrescriptionChronicDisease pad = QPrescriptionChronicDisease.prescriptionChronicDisease;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionChronicDisease> query = new JPAQuery<>(entityManager);
    var prescriptionChronicDiseaseList = query.from(pad)
      .leftJoin(pad.prescription, p)
      .where(predicate)
      .fetch();
    List<PrescriptionChronicDiseaseDto> resultList = prescriptionChronicDiseaseList.stream()
      .map(prescriptionChronicDisease -> mapPrescriptionChronicDiseaseDto(prescriptionChronicDisease))
      .collect(Collectors.toList());
    return new PageImpl<>(resultList);
  }

  public Page<PrescriptionChronicDiseaseDto> searchPrescriptionChronicDiseasePage(PrescriptionChronicDiseaseSearchDto searchDto) {
    Predicate predicate = getPrescriptionChronicDiseasePredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PrescriptionChronicDiseaseSortKey.sortKeyMap);

    final QPrescriptionChronicDisease pad = QPrescriptionChronicDisease.prescriptionChronicDisease;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionChronicDisease> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionChronicDisease.class));
    var prescriptionChronicDiseaseList = querydsl.applySorting(pageable.getSort(), query).from(pad)
      .leftJoin(pad.prescription, p)
      .where(predicate)
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .fetch();
    List<PrescriptionChronicDiseaseDto> resultList = prescriptionChronicDiseaseList.stream()
      .map(prescriptionChronicDisease -> mapPrescriptionChronicDiseaseDto(prescriptionChronicDisease))
      .collect(Collectors.toList());
    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  @org.springframework.transaction.annotation.Transactional
  public void updatePrescriptionChronicDiseaseByPrescriptionId(Prescription prescription, List<PrescriptionChronicDiseaseDto> requestedPrescriptionChronicDiseaseDtoList) {
    if (Objects.nonNull(prescription) && !CollectionUtils.isEmpty(requestedPrescriptionChronicDiseaseDtoList)) {
      List<PrescriptionChronicDisease> requestedPrescriptionChronicDiseaseList = requestedPrescriptionChronicDiseaseDtoList.stream()
        .map(prescriptionChronicDiseaseDto -> mapPrescriptionChronicDisease(prescription, prescriptionChronicDiseaseDto))
        .collect(Collectors.toList());
      prescriptionChronicDiseaseRepository.saveAll(requestedPrescriptionChronicDiseaseList);
    }
  }
}
