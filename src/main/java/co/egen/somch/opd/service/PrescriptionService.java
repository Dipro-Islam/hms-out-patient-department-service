package co.egen.somch.opd.service;

import co.egen.somch.common.dto.clinical_service.PatientAdmissionInfoDto;
import co.egen.somch.common.dto.opd_service.AppointmentDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.dto.opd_service.request_dto.PrescriptionSearchDto;
import co.egen.somch.common.enums.opd_service.PrescriptionType;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.common.utill.StringUtil;
import co.egen.somch.common.utill.TransformUtil;
import co.egen.somch.opd.controller.request_dto.PrescriptionPreviousTherapySearchDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionTherapySearchDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionWithTreatmentSearchDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.entity.QAppointment;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionAdvice;
import co.egen.somch.opd.entity.QPrescriptionAllergy;
import co.egen.somch.opd.entity.QPrescriptionChiefComplaint;
import co.egen.somch.opd.entity.QPrescriptionChronicDisease;
import co.egen.somch.opd.entity.QPrescriptionDentalFinding;
import co.egen.somch.opd.entity.QPrescriptionDentalTreatmentPlan;
import co.egen.somch.opd.entity.QPrescriptionDiagnosis;
import co.egen.somch.opd.entity.QPrescriptionEye;
import co.egen.somch.opd.entity.QPrescriptionInvestigation;
import co.egen.somch.opd.entity.QPrescriptionPastHistory;
import co.egen.somch.opd.entity.QPrescriptionProcedure;
import co.egen.somch.opd.entity.QPrescriptionTreatment;
import co.egen.somch.opd.entity.QPrescriptionVital;
import co.egen.somch.opd.entity.QTicket;
import co.egen.somch.opd.proxy.clinical_service.support.ClinicalSupport;
import co.egen.somch.opd.proxy.pharmacy_service.support.PharmacySupport;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.repository.PrescriptionRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.enums.PrescriptionSortKey;
import co.egen.somch.opd.service.predicate.PrescriptionPredicateService;
import co.egen.somch.opd.service.transform.IpdReferredInfoTransform;
import co.egen.somch.opd.service.transform.PrescriptionTransform;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.support.Querydsl;

import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.opd.service.predicate.PrescriptionPredicateService.getPrescriptionPredicate;
import static co.egen.somch.opd.service.transform.PrescriptionTransform.*;

@Service
@RequiredArgsConstructor
public class PrescriptionService {

  public static final String HOSPITAL_ID = "01";
  private final AppointmentService appointmentService;
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final PrescriptionRepository prescriptionRepository;
  private final PrescriptionAdviceService prescriptionAdviceService;
  private final PrescriptionVitalService prescriptionVitalService;
  private final PrescriptionAllergyService prescriptionAllergyService;
  private final PrescriptionChiefComplaintService prescriptionChiefComplaintService;
  private final PrescriptionMedicalHistoryService prescriptionMedicalHistoryService;
  private final PrescriptionChronicDiseaseService prescriptionChronicDiseaseService;
  private final PrescriptionDiagnosisService prescriptionDiagnosisService;
  private final PrescriptionInvestigationService prescriptionInvestigationService;
  private final PrescriptionPastHistoryService prescriptionPastHistoryService;
  private final PrescriptionProcedureService prescriptionProcedureService;
  private final PrescriptionEyeService prescriptionEyeService;
  private final PrescriptionDentalFindingService prescriptionDentalFindingService;
  private final PrescriptionDentalTreatmentPlanService prescriptionDentalTreatmentPlanService;
  private final ReferredAppointmentInfoService referredAppointmentInfoService;
  private final CurrentEmployeeProvider currentEmployeeProvider;
  private final ClinicalSupport clinicalSupport;
  private final PrescriptionTreatmentService prescriptionTreatmentService;
  private final PrescriptionFileUploadService prescriptionFileUploadService;
  private final PrescriptionTherapyService prescriptionTherapyService;
  private final PrescriptionPreviousTherapyService prescriptionPreviousTherapyService;
  private final IpdReferredInfoService ipdReferredInfoService;
  private final PrescriptionCompositionService prescriptionCompositionService;

  @org.springframework.transaction.annotation.Transactional
  public PrescriptionDto savePrescriptionWithoutComposition(PrescriptionDto prescriptionDtoRequest) {
    Prescription prescriptionForSave = TransformUtil.copyProp(prescriptionDtoRequest, Prescription.class);
    if (StringUtils.isEmpty(prescriptionDtoRequest.getId())) {
      prescriptionForSave.setPrescriptionNcId(generateNcId("P"));
    }
    prescriptionForSave.setPrescriptionDate(LocalDateTime.now());
    prescriptionForSave.setPrescribedById(currentEmployeeProvider.getCurrentEmployee().getId());
    prescriptionForSave.setPrescribedByName(currentEmployeeProvider.getCurrentEmployee().getFullName());
    if (Objects.nonNull(prescriptionDtoRequest.getAppointmentId())) {
      prescriptionForSave.setAppointment(new Appointment(prescriptionDtoRequest.getAppointmentId()));
      prescriptionForSave.setAppointmentId(prescriptionDtoRequest.getAppointmentId());
    }
    if (Objects.nonNull(prescriptionDtoRequest.getPoliceCaseFlag())) {
      prescriptionForSave.setPoliceCaseFlag(prescriptionDtoRequest.getPoliceCaseFlag());
      prescriptionForSave.setPoliceCaseReason(prescriptionDtoRequest.getPoliceCaseReason());
    }
    Prescription prescriptionSaved = prescriptionRepository.save(prescriptionForSave);
    return TransformUtil.copyProp(prescriptionSaved, PrescriptionDto.class);
  }

  @Retryable(maxAttempts = 1, backoff = @Backoff(delay = 500))
  @org.springframework.transaction.annotation.Transactional
  public PrescriptionDto savePrescriptionMain(PrescriptionDto prescriptionDtoRequest) {
    PrescriptionDto prescriptionDtoForReturn = savePrescriptionWithoutComposition(prescriptionDtoRequest);
    prescriptionDtoForReturn = this.prescriptionCompositionService.savePrescriptionComposition(prescriptionDtoRequest, prescriptionDtoForReturn);
    if (Objects.nonNull(prescriptionDtoRequest.getAppointmentDto()) && StringUtils.isNotBlank(prescriptionDtoRequest.getAppointmentDto().getId())) {
      var appointment = appointmentService
        .updateAppointmentStatusForPrescriptionSaveAndUpdate(prescriptionDtoRequest.getAppointmentDto().getId());
      prescriptionDtoForReturn.setAppointmentDto(TransformUtil.copyProp(appointment, AppointmentDto.class));
      prescriptionDtoForReturn.getAppointmentDto().setTicket(prescriptionDtoRequest.getAppointmentDto().getTicket());
    }
    if (prescriptionDtoRequest.getPrescriptionTypeKey().equals(PrescriptionType.IPD_GENERAL) ||
      prescriptionDtoRequest.getPrescriptionTypeKey().equals(PrescriptionType.IPD_DISCHARGE) ||
      prescriptionDtoRequest.getPrescriptionTypeKey().equals(PrescriptionType.IPD_NURSE) ||
      prescriptionDtoRequest.getPrescriptionTypeKey().equals(PrescriptionType.ICU_NURSE)) {
      if (!StringUtils.isEmpty(prescriptionDtoRequest.getReferredDepartmentId()) ||
        !StringUtils.isEmpty(prescriptionDtoRequest.getReferredHospitalId())) {
        ipdReferredInfoService.save(IpdReferredInfoTransform.toIpdReferredInfoDto(prescriptionDtoForReturn));
      }
    } else {
      this.referredAppointmentInfoService.saveReferredAppointmentInfo(prescriptionDtoForReturn);
    }
    PrescriptionDto prescriptionDtoFromClinical = clinicalSupport.saveAdmissionWithRequisition(prescriptionDtoForReturn);
    Prescription prescriptionFromClinical = TransformUtil.copyProp(prescriptionDtoFromClinical, Prescription.class);
    /*if (Objects.nonNull(prescriptionDtoRequest.getAppointmentId())) {
      prescriptionFromClinical.setAppointment(new Appointment(prescriptionDtoRequest.getAppointmentId()));
      prescriptionFromClinical.setAppointmentId(prescriptionDtoRequest.getAppointmentId());
    }
    this.prescriptionRepository.save(prescriptionFromClinical);
    */

    return prescriptionDtoForReturn;
  }

  @Retryable(maxAttempts = 1, backoff = @Backoff(delay = 500))
  @org.springframework.transaction.annotation.Transactional
  public PrescriptionDto updatePrescription(PrescriptionDto prescriptionDtoRequest) {
    PrescriptionDto prescriptionDtoForReturn = savePrescriptionWithoutComposition(prescriptionDtoRequest);
    prescriptionDtoForReturn = this.prescriptionCompositionService.savePrescriptionComposition(prescriptionDtoRequest, prescriptionDtoForReturn);
    if (Objects.nonNull(prescriptionDtoRequest.getAppointmentDto()) && StringUtils.isNotBlank(prescriptionDtoRequest.getAppointmentDto().getId())) {
      var appointment = appointmentService
        .updateAppointmentStatusForPrescriptionSaveAndUpdate(prescriptionDtoRequest.getAppointmentDto().getId());
      prescriptionDtoForReturn.setAppointmentDto(TransformUtil.copyProp(appointment, AppointmentDto.class));
      prescriptionDtoForReturn.getAppointmentDto().setTicket(prescriptionDtoRequest.getAppointmentDto().getTicket());
    }
    if (prescriptionDtoRequest.getPrescriptionTypeKey().equals(PrescriptionType.IPD_GENERAL) ||
      prescriptionDtoRequest.getPrescriptionTypeKey().equals(PrescriptionType.IPD_DISCHARGE) ||
      prescriptionDtoRequest.getPrescriptionTypeKey().equals(PrescriptionType.IPD_NURSE) ||
      prescriptionDtoRequest.getPrescriptionTypeKey().equals(PrescriptionType.ICU_NURSE)) {
      ipdReferredInfoService.update(prescriptionDtoForReturn);
    } else {
      this.referredAppointmentInfoService.updateReferredAppointmentInfo(prescriptionDtoForReturn);
    }
    PrescriptionDto prescriptionDtoFromClinical = clinicalSupport.updateAdmissionWithRequisition(prescriptionDtoForReturn);
    Prescription prescriptionFromClinical = TransformUtil.copyProp(prescriptionDtoFromClinical, Prescription.class);
    /*if (Objects.nonNull(prescriptionDtoRequest.getAppointmentId())) {
      prescriptionFromClinical.setAppointment(new Appointment(prescriptionDtoRequest.getAppointmentId()));
      prescriptionFromClinical.setAppointmentId(prescriptionDtoRequest.getAppointmentId());
    }
    this.prescriptionRepository.save(prescriptionFromClinical);
     */
    return prescriptionDtoForReturn;
  }

  @org.springframework.transaction.annotation.Transactional
  public void disablePrescription(String id) {
    Prescription prescription = entityValidationService.validatePrescription(id);
    if (Objects.nonNull(prescription)) {
      disablePrescription(prescription);
      disablePrescriptionAdviceList(prescription);
      disablePrescriptionVitalList(prescription);
      disablePrescriptionAllergyList(prescription);
      disablePrescriptionChiefComplaintList(prescription);
      disablePrescriptionChronicDiseaseList(prescription);
      disablePrescriptionDiagnosisList(prescription);
      disablePrescriptionInvestigationList(prescription);
      disablePrescriptionPastHistoryList(prescription);
      disablePrescriptionProcedureList(prescription);
      disablePrescriptionTreatmentList(prescription);
      disablePrescriptionEye(prescription);
    }
  }

  public PrescriptionDto getOnePrescription(PrescriptionSearchDto searchDto) {
    //todo: cannot see other prescription
    //if prescription id is present then no need to apply current employee id in predicate
    if (Objects.isNull(searchDto.getId()) && Objects.nonNull(this.currentEmployeeProvider.getCurrentEmployee())) {
      searchDto.setPrescribedById(this.currentEmployeeProvider.getCurrentEmployee().getId());
    }
    Predicate predicate = getPrescriptionPredicate(searchDto);
    final QPrescription qPrescription = QPrescription.prescription;
    final QAppointment qAppointment = QAppointment.appointment;
    final QTicket qTicket = QTicket.ticket;
    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);
    var prescription = query.from(qPrescription)
      .leftJoin(qPrescription.appointment, qAppointment).fetchJoin()
      .leftJoin(qAppointment.ticket, qTicket).fetchJoin()
      .where(predicate)
      .orderBy(qPrescription.prescriptionDate.desc())
      .fetchFirst();
    if (Objects.isNull(prescription)) {
      throw new UserInformException("This prescription is not done by you, so you can not edit this prescription");
    }
    return prepareResponsePrescriptionDto(prescription.getId(), prescription);
  }

  public PrescriptionDto getOnePrescriptionForReferred(PrescriptionSearchDto searchDto) {
    if (Objects.nonNull(searchDto.getReferredAppointmentInfoId())) {
      final QReferredAppointmentInfo qReferredAppointmentInfo = QReferredAppointmentInfo.referredAppointmentInfo;
      final JPAQuery<ReferredAppointmentInfo> query = new JPAQuery<>(entityManager);
      var referredAppointmentInfoFromDB = query.from(qReferredAppointmentInfo)
        .where(qReferredAppointmentInfo.id.eq(searchDto.getReferredAppointmentInfoId()))
        .fetchFirst();
      if (Objects.isNull(referredAppointmentInfoFromDB)) {
        throw new UserInformException("Referred Appointment is not found!");
      }
      if (Objects.isNull(referredAppointmentInfoFromDB.getPrescriptionId())) {
        throw new UserInformException("Prescription Id Not Found in referred appointment!");
      }
      return this.getOnePrescription(new PrescriptionSearchDto().setId(referredAppointmentInfoFromDB.getPrescriptionId()));
    } else {
      throw new UserInformException("Referred Appointment Id not found!");
    }
  }

  public PrescriptionDto getOnePrescriptionForDischarge(PrescriptionSearchDto searchDto) {
    //need to check from clinical whether the discharge request status is pending/completed
    Predicate predicate = getPrescriptionPredicate(searchDto);
    final QPrescription qPrescription = QPrescription.prescription;

    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);
    var prescription = query.from(qPrescription)
      .where(predicate)
      .orderBy(qPrescription.prescriptionDate.desc())
      .fetchFirst();
    if (Objects.isNull(prescription)) {
      return new PrescriptionDto();
    }
    return prepareResponsePrescriptionDto(prescription.getId(), prescription);
  }

  public PrescriptionDto getOnePrescriptionByPatient(PrescriptionSearchDto searchDto) {
    //todo check if patient have access to this prescription
    final QPrescription qPrescription = QPrescription.prescription;
    final QAppointment qAppointment = QAppointment.appointment;
    final QTicket qTicket = QTicket.ticket;
    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);
    BooleanBuilder bb = new BooleanBuilder();
    if (!StringUtils.isEmpty(searchDto.getId())) {
      bb.and(qPrescription.id.eq(searchDto.getId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAppointmentId())) {
      bb.and(qPrescription.appointmentId.eq(searchDto.getAppointmentId()));
    }
    bb.and(qPrescription.enabled.eq(true));
    var prescription = query.from(qPrescription)
      .leftJoin(qPrescription.appointment, qAppointment).fetchJoin()
      .leftJoin(qAppointment.ticket, qTicket).fetchJoin()
      .where(bb)
      .orderBy(qPrescription.prescriptionDate.desc())
      .fetchFirst();
    if (Objects.isNull(prescription)) {
      throw new UserInformException("No prescription found");
    }
    return prepareResponsePrescriptionDto(prescription.getId(), prescription);
  }

  private PrescriptionDto prepareResponsePrescriptionDto(String prescriptionId, Prescription prescription) {
    PrescriptionDto prescriptionDto = mapPrescriptionDto(prescription);
    prescriptionDto.setPrescriptionAdviceDtoList(prescriptionAdviceService.prescriptionAdviceDtoListByPrescriptionId(prescriptionId));
    prescriptionDto.setPrescriptionVitalDtoList(prescriptionVitalService.prescriptionVitalDtoListByPrescriptionId(prescriptionId));
    prescriptionDto.setPrescriptionAllergyDtoList(prescriptionAllergyService.prescriptionAllergyDtoListByPrescriptionId(prescriptionId));
    prescriptionDto.setPrescriptionChiefComplaintDtoList(prescriptionChiefComplaintService.prescriptionChiefComplaintDtoListByPrescriptionId(prescriptionId));
    prescriptionDto.setPrescriptionMedicalHistoryDtoList(prescriptionMedicalHistoryService.prescriptionMedicalHistoryListByPrescriptionId(prescriptionId));
    prescriptionDto.setPrescriptionChronicDiseaseDtoList(prescriptionChronicDiseaseService.prescriptionChronicDiseaseDtoListByPrescriptionId(prescriptionId));
    prescriptionDto.setPrescriptionDiagnosisDtoList(prescriptionDiagnosisService.prescriptionDiagnosisDtoListByPrescriptionId(prescriptionId));
    prescriptionDto.setPrescriptionInvestigationDtoList(prescriptionInvestigationService.prescriptionInvestigationDtoListByPrescriptionId(prescriptionId));
    prescriptionDto.setPrescriptionPastHistoryDtoList(prescriptionPastHistoryService.prescriptionPastHistoryDtoListByPrescriptionId(prescriptionId));
    prescriptionDto.setPrescriptionProcedureDtoList(prescriptionProcedureService.prescriptionProcedureDtoListByPrescriptionId(prescriptionId));
    prescriptionDto.setPrescriptionTreatmentDtoList(prescriptionTreatmentService.prescriptionTreatmentDtoListByPrescriptionId(prescriptionId));
    prescriptionDto.setPrescriptionFileUploadDtoList(prescriptionFileUploadService.prescriptionFileUploadDtoListByPrescriptionId(prescriptionId));
    if (PrescriptionType.OPD_EYE.equals(prescription.getPrescriptionTypeKey())) {
      prescriptionDto.setPrescriptionEyeDto(prescriptionEyeService.getPrescriptionEyeById(prescriptionId));
    }
    if (PrescriptionType.OPD_DENTAL.equals(prescription.getPrescriptionTypeKey())) {
      prescriptionDto.setPrescriptionDentalFindingDtoList(
        prescriptionDentalFindingService.prescriptionDentalFindingDtoListByPrescriptionId(prescriptionId));
      prescriptionDto.setPrescriptionDentalTreatmentPlanDtoList(
        prescriptionDentalTreatmentPlanService.prescriptionDentalTreatmentPlanDtoListByPrescriptionId(prescriptionId));
    }
    if (PrescriptionType.THERAPY.equals(prescription.getPrescriptionTypeKey())) {
      prescriptionDto.setPrescriptionTherapyDtoList(prescriptionTherapyService.searchPrescriptionTherapyList(
        new PrescriptionTherapySearchDto().setPrescriptionId(prescriptionId)));
    }
    if (PrescriptionType.THERAPY.equals(prescription.getPrescriptionTypeKey())) {
      prescriptionDto.setPrescriptionPreviousTherapyDtoList(prescriptionPreviousTherapyService.searchPrescriptionPreviousTherapyList(
        new PrescriptionPreviousTherapySearchDto().setPrescriptionId(prescriptionId)));
    }
    return prescriptionDto;
  }

  public Page<PrescriptionDto> searchPrescriptionPage(PrescriptionSearchDto searchDto) {
    Predicate predicate = getPrescriptionPredicate(searchDto);
    Pageable pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize(),
      Sort.by("createdDate").descending());
    final QPrescription qPrescription = QPrescription.prescription;
    final QAppointment ap = new QAppointment("ap");
    final QTicket t = new QTicket("t");
    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(Prescription.class));
    var prescriptionList = querydsl.applySorting(pageable.getSort(), query)
      .from(qPrescription)
      .leftJoin(qPrescription.appointment, ap).fetchJoin()
      .leftJoin(ap.ticket, t).fetchJoin()
      .where(predicate)
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .fetch();
    List<PrescriptionDto> resultList = prescriptionList.stream()
      .map(prescription -> mapPrescriptionDto(prescription))
      .collect(Collectors.toList());
    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  //todo why eager fetching
  public Page<PrescriptionDto> searchPrescriptionList(PrescriptionSearchDto searchDto) {
    Predicate predicate = getPrescriptionPredicate(searchDto);
    final QPrescription qPrescription = QPrescription.prescription;
    final QAppointment qAppointment = QAppointment.appointment;
    final QTicket qTicket = QTicket.ticket;
    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);
    var prescriptionList = query.from(qPrescription)
      .leftJoin(qPrescription.appointment, qAppointment).fetchJoin()
      .leftJoin(qAppointment.ticket, qTicket).fetchJoin()
      .where(predicate)
      .fetch();
    List<PrescriptionDto> resultList = prescriptionList.stream()
      .map(prescription -> mapPrescriptionDto(prescription))
      .collect(Collectors.toList());
    return new PageImpl<>(resultList);
  }

  public Page<PrescriptionDto> searchPrescriptionEyePage(PrescriptionSearchDto searchDto) {
    Predicate predicate = getPrescriptionPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PrescriptionSortKey.sortKeyMap);
    final QPrescription qPrescription = QPrescription.prescription;
    final QAppointment ap = new QAppointment("ap");
    final QTicket t = new QTicket("t");
    final QPrescriptionEye pe = new QPrescriptionEye("pe");
    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(Prescription.class));
    var prescriptionList = querydsl.applySorting(pageable.getSort(), query)
      .from(qPrescription)
      .leftJoin(qPrescription.appointment, ap).fetchJoin()
      .leftJoin(ap.ticket, t).fetchJoin()
      .leftJoin(qPrescription.prescriptionEye, pe).fetchJoin()
      .where(predicate)
      .where(pe.id.isNotNull())
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .fetch();
    List<PrescriptionDto> resultList = prescriptionList.stream()
      .map(prescription -> mapPrescriptionWithEyeDto(prescription))
      .collect(Collectors.toList());
    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<PrescriptionDto> searchPrescriptionEyeList(PrescriptionSearchDto searchDto) {
    Predicate predicate = getPrescriptionPredicate(searchDto);
    final QPrescription qPrescription = QPrescription.prescription;
    final QAppointment ap = new QAppointment("ap");
    final QTicket t = new QTicket("t");
    final QPrescriptionEye pe = new QPrescriptionEye("pe");
    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);
    var prescriptionList = query.from(qPrescription)
      .leftJoin(qPrescription.appointment, ap).fetchJoin()
      .leftJoin(ap.ticket, t).fetchJoin()
      .leftJoin(qPrescription.prescriptionEye, pe).fetchJoin()
      .where(predicate)
      .where(pe.id.isNotNull())
      .fetch();
    List<PrescriptionDto> resultList = prescriptionList.stream()
      .map(prescription -> mapPrescriptionWithEyeDto(prescription))
      .collect(Collectors.toList());
    return new PageImpl<>(resultList);
  }

  public Page<PrescriptionDto> searchPrescriptionDentalClinicalFindingPage(PrescriptionSearchDto searchDto) {
    Predicate predicate = getPrescriptionPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PrescriptionSortKey.sortKeyMap);

    final QPrescription qPrescription = QPrescription.prescription;
    final QAppointment ap = new QAppointment("ap");
    final QTicket t = new QTicket("t");
    final QPrescriptionDentalFinding pdcf = new QPrescriptionDentalFinding("pdcf");
    final JPAQuery<Prescription> queryFinding = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(Prescription.class));
    var prescriptionDentalClinicalFindingList = querydsl.applySorting(pageable.getSort(), queryFinding)
      .from(qPrescription)
      .leftJoin(qPrescription.appointment, ap).fetchJoin()
      .leftJoin(ap.ticket, t).fetchJoin()
      .where(predicate)
      .where(pdcf.id.isNotNull())
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .fetch();
    List<PrescriptionDto> resultList = prescriptionDentalClinicalFindingList.stream()
      .map(prescription -> mapPrescriptionWithDentalClinicalFindingDto(prescription))
      .collect(Collectors.toList());
    return new PageImpl<>(resultList, pageable, queryFinding.fetchCount());
  }

  public Page<PrescriptionDto> searchPrescriptionDentalClinicalFindingList(PrescriptionSearchDto searchDto) {
    Predicate predicate = getPrescriptionPredicate(searchDto);
    final QPrescription qPrescription = QPrescription.prescription;
    final QAppointment ap = new QAppointment("ap");
    final QTicket t = new QTicket("t");
    final QPrescription co = new QPrescription("co");
    final QPrescription rf = new QPrescription("rf");
    final QPrescriptionDentalFinding pdcf = new QPrescriptionDentalFinding("pdcf");
    final QPrescriptionDentalTreatmentPlan pdtp = new QPrescriptionDentalTreatmentPlan("pdtp");
    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);
    var prescriptionWithDentalClinicalFindingList = query.from(qPrescription)
      .leftJoin(qPrescription.appointment, ap).fetchJoin()
      .leftJoin(ap.ticket, t).fetchJoin()
      .where(predicate)
      .where(pdcf.id.isNotNull())
      .fetch();
    List<PrescriptionDto> resultList = prescriptionWithDentalClinicalFindingList.stream()
      .map(prescription -> mapPrescriptionWithDentalClinicalFindingDto(prescription))
      .collect(Collectors.toList());
    return new PageImpl<>(resultList);
  }

  public Page<PrescriptionDto> searchPrescriptionDentalTreatmentPlanPage(PrescriptionSearchDto searchDto) {
    Predicate predicate = getPrescriptionPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PrescriptionSortKey.sortKeyMap);
    final QPrescription qPrescription = QPrescription.prescription;
    final QAppointment ap = new QAppointment("ap");
    final QTicket t = new QTicket("t");
    final QPrescription co = new QPrescription("co");
    final QPrescription rf = new QPrescription("rf");
    final QPrescriptionDentalFinding pdcf = new QPrescriptionDentalFinding("pdcf");
    final QPrescriptionDentalTreatmentPlan pdtp = new QPrescriptionDentalTreatmentPlan("pdtp");
    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(Prescription.class));
    var prescriptionList = querydsl.applySorting(pageable.getSort(), query)
      .from(qPrescription)
      .leftJoin(qPrescription.appointment, ap).fetchJoin()
      .leftJoin(ap.ticket, t).fetchJoin()
      .where(predicate)
      .where(pdtp.id.isNotNull())
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .fetch();
    List<PrescriptionDto> resultList = prescriptionList.stream()
      .map(prescription -> mapPrescriptionWithDentalTreatmentPlanDto(prescription))
      .collect(Collectors.toList());
    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<PrescriptionDto> searchPrescriptionDentalTreatmentPlanList(PrescriptionSearchDto searchDto) {
    Predicate predicate = getPrescriptionPredicate(searchDto);
    final QPrescription qPrescription = QPrescription.prescription;
    final QAppointment ap = new QAppointment("ap");
    final QTicket t = new QTicket("t");
    final QPrescriptionDentalTreatmentPlan pdtp = new QPrescriptionDentalTreatmentPlan("pdtp");
    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);
    var prescriptionList = query.from(qPrescription)
      .leftJoin(qPrescription.appointment, ap).fetchJoin()
      .leftJoin(ap.ticket, t).fetchJoin()
      .leftJoin(qPrescription.prescriptionDentalTreatmentPlanList, pdtp).fetchJoin()
      .where(predicate)
      .where(pdtp.id.isNotNull())
      .fetch();
    List<PrescriptionDto> resultList = prescriptionList.stream()
      .map(prescription -> mapPrescriptionWithDentalTreatmentPlanDto(prescription))
      .collect(Collectors.toList());
    return new PageImpl<>(resultList);
  }

  public String generateNcId(String prefix) {
    synchronized (this) {
      LocalDate localDate = LocalDate.now();
      String year = localDate.format(DateTimeFormatter.ofPattern("yy"));
      String month = localDate.format(DateTimeFormatter.ofPattern("MM"));
      String prescriptionValue = prefix + HOSPITAL_ID + year + month;
      String prescriptionDb = getLastNcId(prescriptionValue, prefix);
      String prescriptionIdAuto;
      if (StringUtils.isNotBlank(prescriptionDb)) {
        prescriptionIdAuto = prescriptionValue + StringUtil.joinerStringLastPartIncrement(prescriptionDb, 7, 1);
      } else {
        prescriptionIdAuto = prescriptionValue + StringUtil.intToZeroAddedString(1, 7);
      }
      return prescriptionIdAuto;
    }
  }

  public String getLastNcId(String prescriptionValue, String prefix) {
    synchronized (this) {
      final QPrescription prescription = QPrescription.prescription;
      final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);
      Prescription data = query.from(prescription)
        .where(prescription.prescriptionNcId.like("%" + prescriptionValue + "%"))
        .orderBy(prescription.prescriptionNcId.desc())
        .fetchFirst();
      if (Objects.nonNull(data)) {
        return data.getPrescriptionNcId();
      }
      return StringUtils.EMPTY;
    }
  }

  @org.springframework.transaction.annotation.Transactional
  public void disablePrescriptionChronicDiseaseList(Prescription prescription) {
    final QPrescriptionChronicDisease pinv = QPrescriptionChronicDisease.prescriptionChronicDisease;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pinv)
      .set(pinv.enabled, false)
      .set(pinv.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(pinv.lastModifiedDate, LocalDateTime.now())
      .where(pinv.prescriptionId.eq(prescription.getId()))
      .execute();
  }

  @org.springframework.transaction.annotation.Transactional
  public void disablePrescriptionAllergyList(Prescription prescription) {
    final QPrescriptionAllergy pinv = QPrescriptionAllergy.prescriptionAllergy;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pinv)
      .set(pinv.enabled, false)
      .set(pinv.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(pinv.lastModifiedDate, LocalDateTime.now())
      .where(pinv.prescriptionId.eq(prescription.getId()))
      .execute();
  }

  @org.springframework.transaction.annotation.Transactional
  public void disablePrescriptionVitalList(Prescription prescription) {
    final QPrescriptionVital pinv = QPrescriptionVital.prescriptionVital;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pinv)
      .set(pinv.enabled, false)
      .set(pinv.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(pinv.lastModifiedDate, LocalDateTime.now())
      .where(pinv.prescriptionId.eq(prescription.getId()))
      .execute();
  }

  @org.springframework.transaction.annotation.Transactional
  public void disablePrescriptionTreatmentList(Prescription prescription) {
    final QPrescriptionTreatment qPrescriptionTreatment = QPrescriptionTreatment.prescriptionTreatment;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(qPrescriptionTreatment)
      .set(qPrescriptionTreatment.enabled, false)
      .set(qPrescriptionTreatment.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(qPrescriptionTreatment.lastModifiedDate, LocalDateTime.now())
      .where(qPrescriptionTreatment.prescriptionId.eq(prescription.getId()))
      .execute();
  }

  @org.springframework.transaction.annotation.Transactional
  public void disablePrescriptionInvestigationList(Prescription prescription) {
    final QPrescriptionInvestigation pinv = QPrescriptionInvestigation.prescriptionInvestigation;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pinv)
      .set(pinv.enabled, false)
      .set(pinv.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(pinv.lastModifiedDate, LocalDateTime.now())
      .where(pinv.prescriptionId.eq(prescription.getId()))
      .execute();
  }

  @org.springframework.transaction.annotation.Transactional
  public void disablePrescriptionPastHistoryList(Prescription prescription) {
    final QPrescriptionPastHistory phis = QPrescriptionPastHistory.prescriptionPastHistory;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(phis)
      .set(phis.enabled, false)
      .set(phis.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(phis.lastModifiedDate, LocalDateTime.now())
      .where(phis.prescriptionId.eq(prescription.getId()))
      .execute();
  }

  @org.springframework.transaction.annotation.Transactional
  public void disablePrescriptionEye(Prescription prescription) {
    final QPrescriptionEye pe = QPrescriptionEye.prescriptionEye;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pe)
      .set(pe.enabled, false)
      .set(pe.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(pe.lastModifiedDate, LocalDateTime.now())
      .where(pe.prescriptionId.eq(prescription.getId()))
      .execute();
  }

  @org.springframework.transaction.annotation.Transactional
  public void disablePrescriptionProcedureList(Prescription prescription) {
    final QPrescriptionProcedure ppro = QPrescriptionProcedure.prescriptionProcedure;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(ppro)
      .set(ppro.enabled, false)
      .set(ppro.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(ppro.lastModifiedDate, LocalDateTime.now())
      .where(ppro.prescriptionId.eq(prescription.getId()))
      .execute();
  }

  @org.springframework.transaction.annotation.Transactional
  public void disablePrescriptionChiefComplaintList(Prescription prescription) {
    final QPrescriptionChiefComplaint pcom = QPrescriptionChiefComplaint.prescriptionChiefComplaint;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pcom)
      .set(pcom.enabled, false)
      .set(pcom.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(pcom.lastModifiedDate, LocalDateTime.now())
      .where(pcom.prescriptionId.eq(prescription.getId()))
      .execute();
  }

  @org.springframework.transaction.annotation.Transactional
  public void disablePrescriptionAdviceList(Prescription prescription) {
    final QPrescriptionAdvice pad = QPrescriptionAdvice.prescriptionAdvice;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pad)
      .set(pad.enabled, false)
      .set(pad.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(pad.lastModifiedDate, LocalDateTime.now())
      .where(pad.prescriptionId.eq(prescription.getId()))
      .execute();
  }

  @org.springframework.transaction.annotation.Transactional
  public void disablePrescriptionDiagnosisList(Prescription prescription) {
    final QPrescriptionDiagnosis pdia = QPrescriptionDiagnosis.prescriptionDiagnosis;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pdia)
      .set(pdia.enabled, false)
      .set(pdia.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(pdia.lastModifiedDate, LocalDateTime.now())
      .where(pdia.prescriptionId.eq(prescription.getId()))
      .execute();
  }

  @org.springframework.transaction.annotation.Transactional
  public void disablePrescription(Prescription prescription) {
    prescription.setEnabled(false);
    prescriptionRepository.save(prescription);
  }

  public Page<PrescriptionDto> searchPrescriptionTreatmentPage(PrescriptionWithTreatmentSearchDto prescriptionWithTreatmentSearchDto) {
    Predicate predicate = PrescriptionPredicateService.getPrescriptionWithTreatmentPredicate(prescriptionWithTreatmentSearchDto);
    Pageable pageable = getPageable(prescriptionWithTreatmentSearchDto, PrescriptionSortKey.sortKeyMap);
    final QPrescription qPrescription = QPrescription.prescription;
    final QAppointment qAppointment = QAppointment.appointment;
    final QTicket qTicket = QTicket.ticket;
    final QPrescriptionTreatment qPrescriptionTreatment = QPrescriptionTreatment.prescriptionTreatment;
    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);
    var prescriptionList = query.from(qPrescription)
      .leftJoin(qPrescription.appointment, qAppointment).fetchJoin()
      .leftJoin(qAppointment.ticket, qTicket).fetchJoin()
      .leftJoin(qPrescription.prescriptionTreatmentList, qPrescriptionTreatment).fetchJoin()
      .where(predicate)
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .fetch();
    List<PrescriptionDto> resultList = prescriptionList.stream()
      .map(prescription -> mapPrescriptionWithTreatmentDto(prescription))
      .collect(Collectors.toList());
    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public PrescriptionDto getOnePrescriptionPrescribeByAnyone(PrescriptionSearchDto searchDto) {
    Predicate predicate = getPrescriptionPredicate(searchDto);
    final QPrescription qPrescription = QPrescription.prescription;
    final QAppointment qAppointment = QAppointment.appointment;
    final QTicket qTicket = QTicket.ticket;
    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);
    var prescription = query.from(qPrescription)
      .leftJoin(qPrescription.appointment, qAppointment).fetchJoin()
      .leftJoin(qAppointment.ticket, qTicket).fetchJoin()
      .where(predicate)
      .orderBy(qPrescription.prescriptionDate.desc())
      .fetchFirst();
    if (Objects.isNull(prescription)) {
      throw new UserInformException("No prescription found");
    }
    return prepareResponsePrescriptionDto(prescription.getId(), prescription);
  }
}