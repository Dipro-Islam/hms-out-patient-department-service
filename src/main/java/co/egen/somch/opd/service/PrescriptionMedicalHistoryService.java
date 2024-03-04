package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionChiefComplaintDto;
import co.egen.somch.common.dto.opd_service.PrescriptionMedicalHistoryDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.opd.controller.request_dto.PrescriptionChiefComplaintSearchDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionMedicalHistorySearchDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionMedicalHistory;
import co.egen.somch.opd.repository.PrescriptionChiefComplaintRepository;
import co.egen.somch.opd.repository.PrescriptionMedicalHistoryRepository;
import co.egen.somch.opd.service.enums.PrescriptionChiefComplaintSortKey;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.opd.service.predicate.PrescriptionChiefComplaintPredicateService.getPrescriptionChiefComplaintPredicate;
import static co.egen.somch.opd.service.predicate.PrescriptionMedicalHistoryPredicateService.getPrescriptionMedicalHistoryPredicate;
import static co.egen.somch.opd.service.transform.PrescriptionChiefComplaintTransform.*;
import static co.egen.somch.opd.service.transform.PrescriptionMedicalHistoryTransform.*;

@Service
@AllArgsConstructor
public class PrescriptionMedicalHistoryService {

  private final PrescriptionMedicalHistoryRepository prescriptionMedicalHistoryRepository;
  private final EntityManager entityManager;

  @org.springframework.transaction.annotation.Transactional
  public List<PrescriptionMedicalHistory> savePrescriptionMedicalHistory(List<PrescriptionMedicalHistory> prescriptionMedicalHistoryList) {
    prescriptionMedicalHistoryList.forEach(e -> {
      if (Objects.isNull(e.getPrescription()) || Objects.isNull(e.getPrescription().getId())) {
        throw new UserInformException("Prescription id is not present in Prescription chief complaint");
      }
    });
    if (!CollectionUtils.isEmpty(prescriptionMedicalHistoryList)) {
      return prescriptionMedicalHistoryRepository.saveAll(prescriptionMedicalHistoryList);
    } else {
      throw new UserInformException("Prescription Medical History List is empty");
    }
  }

  public List<PrescriptionMedicalHistoryDto> prescriptionMedicalHistoryListByPrescriptionId(String prescriptionId) {
    final QPrescriptionMedicalHistory qPrescriptionMedicalHistory = QPrescriptionMedicalHistory.prescriptionMedicalHistory;
    final JPAQuery<PrescriptionMedicalHistory> medicalHistoryQuery = new JPAQuery<>(entityManager);
    var prescriptionMedicalHistoryList = medicalHistoryQuery.from(qPrescriptionMedicalHistory)
      .where(qPrescriptionMedicalHistory.enabled.eq(true)
        .and(qPrescriptionMedicalHistory.prescriptionId.eq(prescriptionId)))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionMedicalHistoryList)) {
      return mapPrescriptionMedicalHistoryDtoList(new Prescription(), prescriptionMedicalHistoryList);
    }
    return Collections.EMPTY_LIST;
  }

  public Page<PrescriptionMedicalHistoryDto> searchPrescriptionMedicalHistoryList(PrescriptionMedicalHistorySearchDto searchDto) {
    Predicate predicate = getPrescriptionMedicalHistoryPredicate(searchDto);
    final QPrescriptionMedicalHistory pad = QPrescriptionMedicalHistory.prescriptionMedicalHistory;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionMedicalHistory> query = new JPAQuery<>(entityManager);
    var prescriptionMedicalHistoryList = query.from(pad)
      .leftJoin(pad.prescription, p)
      .where(predicate)
      .fetch();
    List<PrescriptionMedicalHistoryDto> resultList = prescriptionMedicalHistoryList.stream()
      .map(prescriptionMedicalHistory -> mapPrescriptionMedicalHistoryDto(new Prescription(), prescriptionMedicalHistory))
      .collect(Collectors.toList());
    return new PageImpl<>(resultList);
  }

  public Page<PrescriptionMedicalHistoryDto> searchPrescriptionMedicalHistoryPage(PrescriptionMedicalHistorySearchDto searchDto) {
    Predicate predicate = getPrescriptionMedicalHistoryPredicate(searchDto);
    Pageable pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize(),
      Sort.by("createdDate").descending());
    final QPrescriptionMedicalHistory pad = QPrescriptionMedicalHistory.prescriptionMedicalHistory;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionMedicalHistory> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionMedicalHistory.class));
    var prescriptionMedicalHistoryList = querydsl.applySorting(pageable.getSort(), query).from(pad)
      .leftJoin(pad.prescription, p)
      .where(predicate)
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .fetch();
    List<PrescriptionMedicalHistoryDto> resultList = prescriptionMedicalHistoryList.stream()
      .map(prescriptionMedicalHistory -> mapPrescriptionMedicalHistoryDto(new Prescription(), prescriptionMedicalHistory))
      .collect(Collectors.toList());
    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public void updatePrescriptionMedicalHistoryByPrescriptionId(Prescription prescription, List<PrescriptionMedicalHistoryDto> requestedPrescriptionMedicalHistoryDtoList) {
    if (Objects.nonNull(prescription) && !CollectionUtils.isEmpty(requestedPrescriptionMedicalHistoryDtoList)) {
      List<PrescriptionMedicalHistory> requestedPrescriptionMedicalHistoryList = requestedPrescriptionMedicalHistoryDtoList.stream()
        .map(prescriptionMedicalHistoryDto -> mapPrescriptionMedicalHistory(prescription, prescriptionMedicalHistoryDto))
        .collect(Collectors.toList());
      prescriptionMedicalHistoryRepository.saveAll(requestedPrescriptionMedicalHistoryList);
    }
  }

}
