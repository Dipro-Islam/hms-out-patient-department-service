package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionPastHistoryDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.opd.controller.request_dto.PrescriptionPastHistorySearchDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionPastHistory;
import co.egen.somch.opd.repository.PrescriptionPastHistoryRepository;
import co.egen.somch.opd.service.enums.PrescriptionPastHistorySortKey;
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
import static co.egen.somch.opd.service.predicate.PrescriptionPastHistoryPredicateService.getPrescriptionPastHistoryPredicate;
import static co.egen.somch.opd.service.transform.PrescriptionChiefComplaintTransform.mapPrescriptionChiefComplaint;
import static co.egen.somch.opd.service.transform.PrescriptionPastHistoryTransform.*;

@Service
@AllArgsConstructor
public class PrescriptionPastHistoryService {

  private final PrescriptionPastHistoryRepository prescriptionPastHistoryRepository;
  private final EntityManager entityManager;

  @org.springframework.transaction.annotation.Transactional
  public List<PrescriptionPastHistory> savePrescriptionPastHistory(List<PrescriptionPastHistory> prescriptionPastHistoryList) {
    prescriptionPastHistoryList.forEach(e -> {
      if (Objects.isNull(e.getPrescription()) || Objects.isNull(e.getPrescription().getId())) {
        throw new UserInformException("Prescription id is not present in Prescription Past History");
      }
    });
    if (!CollectionUtils.isEmpty(prescriptionPastHistoryList)) {
      return prescriptionPastHistoryRepository.saveAll(prescriptionPastHistoryList);
    } else {
      throw new UserInformException("Prescription Past History List is empty");
    }
  }

  public List<PrescriptionPastHistoryDto> prescriptionPastHistoryDtoListByPrescriptionId(String prescriptionId) {
    final QPrescriptionPastHistory phis = QPrescriptionPastHistory.prescriptionPastHistory;
    final JPAQuery<PrescriptionPastHistory> pastHistoryQuery = new JPAQuery<>(entityManager);
    var prescriptionPastHistoryList = pastHistoryQuery.from(phis)
      .where(phis.enabled.eq(true)
        .and(phis.prescriptionId.eq(prescriptionId)))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionPastHistoryList)) {
      return mapPrescriptionPastHistoryDtoList(prescriptionPastHistoryList);
    }
    return Collections.EMPTY_LIST;
  }

  public Page<PrescriptionPastHistoryDto> searchPrescriptionPastHistoryList(PrescriptionPastHistorySearchDto searchDto) {
    Predicate predicate = getPrescriptionPastHistoryPredicate(searchDto);
    final QPrescriptionPastHistory pad = QPrescriptionPastHistory.prescriptionPastHistory;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionPastHistory> query = new JPAQuery<>(entityManager);
    var prescriptionPastHistoryList = query.from(pad)
      .leftJoin(pad.prescription, p)
      .where(predicate)
      .fetch();
    List<PrescriptionPastHistoryDto> resultList = prescriptionPastHistoryList.stream()
      .map(prescriptionPastHistory -> mapPrescriptionPastHistoryDto(prescriptionPastHistory))
      .collect(Collectors.toList());
    return new PageImpl<>(resultList);
  }

  public Page<PrescriptionPastHistoryDto> searchPrescriptionPastHistoryPage(PrescriptionPastHistorySearchDto searchDto) {
    Predicate predicate = getPrescriptionPastHistoryPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PrescriptionPastHistorySortKey.sortKeyMap);
    final QPrescriptionPastHistory pad = QPrescriptionPastHistory.prescriptionPastHistory;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionPastHistory> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionPastHistory.class));
    var prescriptionPastHistoryList = querydsl.applySorting(pageable.getSort(), query).from(pad)
      .leftJoin(pad.prescription, p)
      .where(predicate)
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .fetch();
    List<PrescriptionPastHistoryDto> resultList = prescriptionPastHistoryList.stream()
      .map(prescriptionPastHistory -> mapPrescriptionPastHistoryDto(prescriptionPastHistory))
      .collect(Collectors.toList());
    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  @org.springframework.transaction.annotation.Transactional
  public void updatePrescriptionPastHistoryByPrescriptionId(Prescription prescription, List<PrescriptionPastHistoryDto> requestedPrescriptionPastHistoryDtoList) {
    if (Objects.nonNull(prescription) && !CollectionUtils.isEmpty(requestedPrescriptionPastHistoryDtoList)) {
      List<PrescriptionPastHistory> requestedPrescriptionPastHistoryList = requestedPrescriptionPastHistoryDtoList.stream()
        .map(prescriptionPastHistoryDto -> mapPrescriptionPastHistory(prescription, prescriptionPastHistoryDto))
        .collect(Collectors.toList());
      prescriptionPastHistoryRepository.saveAll(requestedPrescriptionPastHistoryList);
    }
  }
}
