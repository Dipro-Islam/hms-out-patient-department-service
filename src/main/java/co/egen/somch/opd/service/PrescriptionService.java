package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.PrescriptionSearchDto;
import co.egen.somch.opd.controller.response_dto.PrescriptionResponse;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.QAppointment;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.enums.PrescriptionSortKey;
import co.egen.somch.opd.enums.SortOrder;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.repository.PrescriptionRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.predicate.PrescriptionPredicateService.getPrescriptionPredicate;
import static co.egen.somch.opd.service.transform.PrescriptionTransform.preparePrescription;
import static co.egen.somch.opd.service.transform.PrescriptionTransform.preparePrescriptionResponse;

@Service
@Transactional
@AllArgsConstructor
public class PrescriptionService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final RegistrationSupport registrationSupport;
  private final PrescriptionRepository prescriptionRepository;

  public PrescriptionResponse savePrescription(PrescriptionDto prescriptionDto) {
    Prescription prescription = preparePrescription(new Prescription(), prescriptionDto);
    prescription = prescriptionRepository.save(prescription);
    return preparePrescriptionResponse(prescription, new PrescriptionResponse());
  }

  public PrescriptionResponse updatePrescriptionById(String id, PrescriptionDto prescriptionDto) {
    Prescription prescription = entityValidationService.validatePrescription(id);
    var ref = new Object() {
      Prescription updatedPrescription;
    };
    if (Objects.nonNull(prescription)) {
      prescription.setAppointmentId(prescriptionDto.getAppointmentId());
      prescription.setPrescriptionDate(prescriptionDto.getPrescriptionDate());
      prescription.setDoctorId(prescriptionDto.getDoctorId());
      prescription.setDoctorName(prescriptionDto.getDoctorName());
      prescription.setPatientId(prescriptionDto.getPatientId());
      prescription.setPatientName(prescriptionDto.getPatientName());
      prescription.setDob(prescriptionDto.getDob());
      prescription.setGender(prescriptionDto.getGender());
      prescription.setDepartmentId(prescriptionDto.getDepartmentId());
      prescription.setDepartmentName(prescriptionDto.getDepartmentName());
      prescription.setIpdIndicator(prescriptionDto.getIpdIndicator());
      prescription.setRoomId(prescriptionDto.getRoomId());
      prescription.setRoomName(prescriptionDto.getRoomName());
      prescription.setAdmissionId(prescriptionDto.getAdmissionId());
      prescription.setBedId(prescriptionDto.getBedId());
      prescription.setBedName(prescriptionDto.getBedName());
      prescription.setWardId(prescriptionDto.getWardId());
      prescription.setWardName(prescriptionDto.getWardName());
      prescription.setContinueIndicator(prescriptionDto.getContinueIndicator());
      prescription.setPrescriptionContinueId(prescriptionDto.getPrescriptionContinueId());
      prescription.setReferredPrescriptionIndicator(prescriptionDto.getReferredPrescriptionIndicator());
      prescription.setReferredPrescriptionId(prescriptionDto.getReferredPrescriptionId());
      prescription.setNote(prescriptionDto.getNote());
      prescription.setDisposal(prescriptionDto.getDisposal());
      prescription.setReferredDoctorId(prescriptionDto.getReferredDoctorId());
      prescription.setReferredDoctorName(prescriptionDto.getReferredDoctorName());
      prescription.setReferredDepartmentId(prescriptionDto.getReferredDepartmentId());
      prescription.setReferredDepartmentName(prescriptionDto.getReferredDepartmentName());
      prescription.setDiagnosis(prescriptionDto.getDiagnosis());
      prescription.setChiefComplaints(prescriptionDto.getChiefComplaints());
      prescription.setMedication(prescriptionDto.getMedication());
      prescription.setPrescriptionStatus(prescriptionDto.getPrescriptionStatus());
      prescription.setManualPrescriptionDate(prescriptionDto.getManualPrescriptionDate());
      prescription.setPlaceOfPrescription(prescriptionDto.getPlaceOfPrescription());
      prescription.setFollowupDate(prescriptionDto.getFollowupDate());
      prescription.setFollowupDays(prescriptionDto.getFollowupDays());
      prescription.setFollowupMeasurementUnit(prescriptionDto.getFollowupMeasurementUnit());
      prescription.setDisposalDuration(prescriptionDto.getDisposalDuration());
      prescription.setDisposalMeasurementUnit(prescriptionDto.getDisposalMeasurementUnit());
      prescription.setSmsSendIndicator(prescriptionDto.getSmsSendIndicator());
      prescription.setReferredHospitalId(prescriptionDto.getReferredHospitalId());
      prescription.setReferredHospitalName(prescriptionDto.getReferredHospitalName());
      prescription.setCareOf(prescriptionDto.getCareOf());
      prescription.setEnabled(true);
      ref.updatedPrescription = prescriptionRepository.save(prescription);
    }
    return preparePrescriptionResponse(ref.updatedPrescription, new PrescriptionResponse());
  }

  public void disablePrescription(String id) {
    Prescription prescription = entityValidationService.validatePrescription(id);
    if (Objects.nonNull(prescription)) {
      prescription.setEnabled(false);
      prescriptionRepository.save(prescription);
    }
  }

  public PrescriptionResponse getPrescriptionById(String id) {
    entityValidationService.validatePrescription(id);

    final QPrescription p = QPrescription.prescription;
    final QAppointment ap = QAppointment.appointment;
    final QPrescription co = QPrescription.prescription;
    final QPrescription rf = QPrescription.prescription;
    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);

    var prescription = query.from(p)
        .leftJoin(p.appointment, ap)
        .leftJoin(p.prescriptionContinue, co)
        .leftJoin(p.referredPrescription, rf)
        .where(p.enabled.eq(true)
            .and(p.id.eq(id)))
        .fetchFirst();

    return preparePrescriptionResponse(prescription, new PrescriptionResponse());
  }

  public Page<PrescriptionResponse> searchPrescriptionPage(PrescriptionSearchDto searchDto) {
    Predicate predicate = getPrescriptionPredicate(searchDto);
    Pageable pageable = getPageable(searchDto);

    final QPrescription p = QPrescription.prescription;
    final QAppointment ap = QAppointment.appointment;
    final QPrescription co = QPrescription.prescription;
    final QPrescription rf = QPrescription.prescription;
    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(Prescription.class));
    var prescriptionList = querydsl.applySorting(pageable.getSort(), query)
        .from(p)
        .leftJoin(p.appointment, ap)
        .leftJoin(p.prescriptionContinue, co)
        .leftJoin(p.referredPrescription, rf)
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();

    List<PrescriptionResponse> resultList = prescriptionList.stream()
        .map(prescription -> preparePrescriptionResponse(prescription, new PrescriptionResponse()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<PrescriptionResponse> searchPrescriptionList(PrescriptionSearchDto searchDto) {
    Predicate predicate = getPrescriptionPredicate(searchDto);

    final QPrescription p = QPrescription.prescription;
    final QAppointment ap = QAppointment.appointment;
    final QPrescription co = QPrescription.prescription;
    final QPrescription rf = QPrescription.prescription;
    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);

    var prescriptionList = query.from(p)
        .leftJoin(p.appointment, ap)
        .leftJoin(p.prescriptionContinue, co)
        .leftJoin(p.referredPrescription, rf)
        .where(predicate)
        .fetch();

    List<PrescriptionResponse> resultList = prescriptionList.stream()
        .map(prescription -> preparePrescriptionResponse(prescription, new PrescriptionResponse()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  private Pageable getPageable(PrescriptionSearchDto searchDto) {
    Pageable pageable;
    if (Objects.nonNull(searchDto.getSortKey())) {
      Sort sortCriteria;
      if (searchDto.getSortOrder().equals(SortOrder.DESC.getParamSortOrder())) {
        sortCriteria = Sort.by(convertToSortKey(searchDto.getSortKey())).descending();
      } else {
        sortCriteria = Sort.by(convertToSortKey(searchDto.getSortKey())).ascending();
      }
      pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize(), sortCriteria);
    } else {
      pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize());
    }
    return pageable;
  }

  private String convertToSortKey(String key) {
    return PrescriptionSortKey.sortKeyMap.get(key);
  }
}
