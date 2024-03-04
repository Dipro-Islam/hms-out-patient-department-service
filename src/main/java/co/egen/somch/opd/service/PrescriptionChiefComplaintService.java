package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionChiefComplaintDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.opd.controller.request_dto.PrescriptionChiefComplaintSearchDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionChiefComplaint;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionChiefComplaint;
import co.egen.somch.opd.repository.PrescriptionChiefComplaintRepository;
import co.egen.somch.opd.service.enums.PrescriptionChiefComplaintSortKey;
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
import static co.egen.somch.opd.service.predicate.PrescriptionChiefComplaintPredicateService.getPrescriptionChiefComplaintPredicate;
import static co.egen.somch.opd.service.transform.PrescriptionChiefComplaintTransform.*;

@Service
@AllArgsConstructor
public class PrescriptionChiefComplaintService {

  private final PrescriptionChiefComplaintRepository prescriptionChiefComplaintRepository;
  private final EntityManager entityManager;

  @org.springframework.transaction.annotation.Transactional
  public List<PrescriptionChiefComplaint> savePrescriptionChiefComplaint(List<PrescriptionChiefComplaint> prescriptionChiefComplaintList) {
    prescriptionChiefComplaintList.forEach(e -> {
      if (Objects.isNull(e.getPrescription()) || Objects.isNull(e.getPrescription().getId())) {
        throw new UserInformException("Prescription id is not present in Prescription chief complaint");
      }
    });
    if (!CollectionUtils.isEmpty(prescriptionChiefComplaintList)) {
      return prescriptionChiefComplaintRepository.saveAll(prescriptionChiefComplaintList);
    } else {
      throw new UserInformException("Prescription Chief Complaint List is empty");
    }
  }

  public List<PrescriptionChiefComplaintDto> prescriptionChiefComplaintDtoListByPrescriptionId(String prescriptionId) {
    final QPrescriptionChiefComplaint pcom = QPrescriptionChiefComplaint.prescriptionChiefComplaint;
    final JPAQuery<PrescriptionChiefComplaint> complaintQuery = new JPAQuery<>(entityManager);
    var prescriptionChiefComplaintList = complaintQuery.from(pcom)
      .where(pcom.enabled.eq(true)
        .and(pcom.prescriptionId.eq(prescriptionId)))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionChiefComplaintList)) {
      return mapPrescriptionChiefComplaintDtoList(new Prescription(), prescriptionChiefComplaintList);
    }
    return Collections.EMPTY_LIST;
  }

  public Page<PrescriptionChiefComplaintDto> searchPrescriptionChiefComplaintList(
    PrescriptionChiefComplaintSearchDto searchDto) {
    Predicate predicate = getPrescriptionChiefComplaintPredicate(searchDto);
    final QPrescriptionChiefComplaint pad = QPrescriptionChiefComplaint.prescriptionChiefComplaint;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionChiefComplaint> query = new JPAQuery<>(entityManager);
    var prescriptionChiefComplaintList = query.from(pad)
      .leftJoin(pad.prescription, p)
      .where(predicate)
      .fetch();
    List<PrescriptionChiefComplaintDto> resultList = prescriptionChiefComplaintList.stream()
      .map(prescriptionChiefComplaint -> mapPrescriptionChiefComplaintDto(new Prescription(), prescriptionChiefComplaint))
      .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  public Page<PrescriptionChiefComplaintDto> searchPrescriptionChiefComplaintPage(PrescriptionChiefComplaintSearchDto searchDto) {
    Predicate predicate = getPrescriptionChiefComplaintPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PrescriptionChiefComplaintSortKey.sortKeyMap);
    final QPrescriptionChiefComplaint pad = QPrescriptionChiefComplaint.prescriptionChiefComplaint;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionChiefComplaint> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionChiefComplaint.class));
    var prescriptionChiefComplaintList = querydsl.applySorting(pageable.getSort(), query).from(pad)
      .leftJoin(pad.prescription, p)
      .where(predicate)
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .fetch();
    List<PrescriptionChiefComplaintDto> resultList = prescriptionChiefComplaintList.stream()
      .map(prescriptionChiefComplaint -> mapPrescriptionChiefComplaintDto(new Prescription(), prescriptionChiefComplaint))
      .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  @org.springframework.transaction.annotation.Transactional
  public void updatePrescriptionChiefComplaintByPrescriptionId(Prescription prescription, List<PrescriptionChiefComplaintDto> requestedPrescriptionChiefComplaintDtoList) {
    if (Objects.nonNull(prescription) && !CollectionUtils.isEmpty(requestedPrescriptionChiefComplaintDtoList)) {
      List<PrescriptionChiefComplaint> requestedPrescriptionChiefComplaintList = requestedPrescriptionChiefComplaintDtoList.stream()
        .map(prescriptionChiefComplaintDto -> mapPrescriptionChiefComplaint(prescription, prescriptionChiefComplaintDto))
        .collect(Collectors.toList());
      prescriptionChiefComplaintRepository.saveAll(requestedPrescriptionChiefComplaintList);
    }
  }
}
