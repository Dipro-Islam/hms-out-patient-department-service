package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionDiagnosisDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.opd.controller.request_dto.PrescriptionDiagnosisSearchDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionDiagnosis;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionDiagnosis;
import co.egen.somch.opd.repository.PrescriptionDiagnosisRepository;
import co.egen.somch.opd.service.enums.PrescriptionDiagnosisSortKey;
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

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.opd.service.predicate.PrescriptionDiagnosisPredicateService.getPrescriptionDiagnosisPredicate;
import static co.egen.somch.opd.service.transform.PrescriptionDiagnosisTransform.*;

@Service
@AllArgsConstructor
public class PrescriptionDiagnosisService {

  private final PrescriptionDiagnosisRepository prescriptionDiagnosisRepository;
  private final EntityManager entityManager;

  @org.springframework.transaction.annotation.Transactional
  public List<PrescriptionDiagnosis> savePrescriptionDiagnosis(List<PrescriptionDiagnosis> prescriptionDiagnosisList) {
    prescriptionDiagnosisList.forEach(e -> {
      if (Objects.isNull(e.getPrescription()) || Objects.isNull(e.getPrescription().getId())) {
        throw new UserInformException("Prescription id is not present in Prescription Diagnosis");
      }
    });
    if (!CollectionUtils.isEmpty(prescriptionDiagnosisList)) {
      return prescriptionDiagnosisRepository.saveAll(prescriptionDiagnosisList);
    } else {
      throw new UserInformException("Prescription Diagnosis List is empty");
    }
  }

  public List<PrescriptionDiagnosisDto> prescriptionDiagnosisDtoListByPrescriptionId(String prescriptionId) {
    final QPrescriptionDiagnosis pdia = QPrescriptionDiagnosis.prescriptionDiagnosis;
    final JPAQuery<PrescriptionDiagnosis> diagnosisQuery = new JPAQuery<>(entityManager);
    var prescriptionDiagnosisList = diagnosisQuery.from(pdia)
      .where(pdia.enabled.eq(true)
        .and(pdia.prescriptionId.eq(prescriptionId)))
      .fetch();

    if (!CollectionUtils.isEmpty(prescriptionDiagnosisList)) {
      return mapPrescriptionDiagnosisDtoList(prescriptionDiagnosisList);
    }
    return Collections.EMPTY_LIST;
  }

  // ###use_pagination
  public Page<PrescriptionDiagnosisDto> searchPrescriptionDiagnosisList(PrescriptionDiagnosisSearchDto searchDto) {
    Predicate predicate = getPrescriptionDiagnosisPredicate(searchDto);

    final QPrescriptionDiagnosis pad = QPrescriptionDiagnosis.prescriptionDiagnosis;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionDiagnosis> query = new JPAQuery<>(entityManager);
    var prescriptionDiagnosisList = query.from(pad)
      .leftJoin(pad.prescription, p)
      .where(predicate)
      .fetch();
    List<PrescriptionDiagnosisDto> resultList = prescriptionDiagnosisList.stream()
      .map(prescriptionDiagnosis -> mapPrescriptionDiagnosisDto(prescriptionDiagnosis))
      .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  public Page<PrescriptionDiagnosisDto> searchPrescriptionDiagnosisPage(PrescriptionDiagnosisSearchDto searchDto) {
    Predicate predicate = getPrescriptionDiagnosisPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PrescriptionDiagnosisSortKey.sortKeyMap);
    final QPrescriptionDiagnosis pad = QPrescriptionDiagnosis.prescriptionDiagnosis;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionDiagnosis> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionDiagnosis.class));
    var prescriptionDiagnosisList = querydsl.applySorting(pageable.getSort(), query).from(pad)
      .leftJoin(pad.prescription, p)
      .where(predicate)
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .fetch();
    List<PrescriptionDiagnosisDto> resultList = prescriptionDiagnosisList.stream()
      .map(prescriptionDiagnosis -> mapPrescriptionDiagnosisDto(prescriptionDiagnosis))
      .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  @org.springframework.transaction.annotation.Transactional
  public void updatePrescriptionDiagnosisByPrescriptionId(Prescription prescription, List<PrescriptionDiagnosisDto> requestedPrescriptionDiagnosisDtoList) {
    if (Objects.nonNull(prescription) && !CollectionUtils.isEmpty(requestedPrescriptionDiagnosisDtoList)) {
      List<PrescriptionDiagnosis> requestedPrescriptionDiagnosisList = requestedPrescriptionDiagnosisDtoList.stream()
        .map(prescriptionDiagnosisDto -> mapPrescriptionDiagnosis(prescription, prescriptionDiagnosisDto))
        .collect(Collectors.toList());
      prescriptionDiagnosisRepository.saveAll(requestedPrescriptionDiagnosisList);
    }
  }
}
