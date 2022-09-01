package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionAdviceDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionDiagnosisSearchDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDiagnosisDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.repository.PrescriptionDiagnosisRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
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
import java.util.stream.Stream;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.opd.service.predicate.PrescriptionDiagnosisPredicateService.getPrescriptionDiagnosisPredicate;
import static co.egen.somch.opd.service.transform.PrescriptionAdviceTransform.mapPrescriptionAdvice;
import static co.egen.somch.opd.service.transform.PrescriptionDiagnosisTransform.*;

@Service
@AllArgsConstructor
public class PrescriptionDiagnosisService {
  private final PrescriptionDiagnosisRepository prescriptionDiagnosisRepository;
  private final EntityManager entityManager;

  public void savePrescriptionDiagnosis(Prescription prescription, List<PrescriptionDiagnosisDto> prescriptionDiagnosisDtoList){
    if (Objects.nonNull(prescription) && !CollectionUtils.isEmpty(prescriptionDiagnosisDtoList)) {
      prescriptionDiagnosisRepository.saveAll(mapPrescriptionDiagnosisList(prescription, prescriptionDiagnosisDtoList));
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
        .fetch();

    List<PrescriptionDiagnosisDto> resultList = prescriptionDiagnosisList.stream()
        .map(prescriptionDiagnosis -> mapPrescriptionDiagnosisDto(prescriptionDiagnosis))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public void updatePrescriptionDiagnosisByPrescriptionId(Prescription prescription, List<PrescriptionDiagnosisDto> requestedPrescriptionDiagnosisDtoList) {
    if (Objects.nonNull(prescription)) {
      List<PrescriptionDiagnosisDto> fetchedPrescriptionDiagnosisDtoList = prescriptionDiagnosisDtoListByPrescriptionId(prescription.getId());
      List<PrescriptionDiagnosisDto> deletedPrescriptionDiagnosisDtoList = fetchedPrescriptionDiagnosisDtoList.stream()
              .filter(request -> !requestedPrescriptionDiagnosisDtoList.stream().anyMatch(saved -> Objects.equals(request.getId(), saved.getId())))
              .collect(Collectors.toList());
      List<PrescriptionDiagnosis> deletedPrescriptionDiagnosisList = deletedPrescriptionDiagnosisDtoList.stream().map(
              prescriptionDiagnosisDto -> {
                PrescriptionDiagnosis prescriptionDiagnosis = mapPrescriptionDiagnosis(prescription, prescriptionDiagnosisDto);
                prescriptionDiagnosis.setEnabled(false);
                return prescriptionDiagnosis;
              }).collect(Collectors.toList());

      List<PrescriptionDiagnosisDto> savedPrescriptionDiagnosisDtoList = requestedPrescriptionDiagnosisDtoList.stream().filter(
                      request -> !fetchedPrescriptionDiagnosisDtoList.stream().anyMatch(saved -> Objects.equals(request.getId(), saved.getId())))
              .collect(Collectors.toList());
      List<PrescriptionDiagnosis> savedPrescriptionDiagnosisList = savedPrescriptionDiagnosisDtoList.stream()
              .map(prescriptionDiagnosisDto -> mapPrescriptionDiagnosis(prescription, prescriptionDiagnosisDto))
              .collect(Collectors.toList());

      List<PrescriptionDiagnosisDto> updatedPrescriptionDiagnosisDtoList = requestedPrescriptionDiagnosisDtoList.stream().filter(
                      request -> fetchedPrescriptionDiagnosisDtoList.stream().anyMatch(saved -> Objects.equals(request.getId(), saved.getId())))
              .collect(Collectors.toList());
      List<PrescriptionDiagnosis> updatedPrescriptionDiagnosisList = updatedPrescriptionDiagnosisDtoList.stream()
              .map(prescriptionDiagnosisDto -> mapPrescriptionDiagnosis(prescription, prescriptionDiagnosisDto))
              .collect(Collectors.toList());

      List<PrescriptionDiagnosis> tempList = Stream.concat(
              deletedPrescriptionDiagnosisList.stream(),
              savedPrescriptionDiagnosisList.stream()).collect(Collectors.toList());
      List<PrescriptionDiagnosis> prescriptionDiagnosisList = Stream.concat(
              tempList.stream(),
              updatedPrescriptionDiagnosisList.stream()).collect(Collectors.toList());
      prescriptionDiagnosisRepository.saveAll(prescriptionDiagnosisList);
    }
  }
}
