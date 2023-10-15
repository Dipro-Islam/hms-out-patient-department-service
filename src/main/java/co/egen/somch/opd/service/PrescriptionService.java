package co.egen.somch.opd.service;

import co.egen.somch.common.dto.clinical_service.PatientPoliceCaseDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.dto.opd_service.request_dto.PrescriptionSearchDto;
import co.egen.somch.common.dto.registration_service.DepartmentSearchDto;
import co.egen.somch.common.enums.opd_service.PrescriptionType;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.common.utill.StringUtil;
import co.egen.somch.opd.controller.request_dto.PrescriptionTherapySearchDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionWithTreatmentSearchDto;
import co.egen.somch.opd.entity.*;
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
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.opd.service.predicate.PrescriptionPredicateService.getPrescriptionPredicate;
import static co.egen.somch.opd.service.transform.PrescriptionTransform.*;

@Service
@RequiredArgsConstructor
public class PrescriptionService {

  public static final String HOSPITAL_ID = "01";
  public static final String PRESCRIPTION_PREFIX = "P";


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
  private final PharmacySupport pharmacySupport;
  private final ClinicalSupport clinicalSupport;
  private final RegistrationSupport registrationSupport;
  private final PrescriptionTreatmentService prescriptionTreatmentService;
  private final PrescriptionFileUploadService prescriptionFileUploadService;
  private final PrescriptionTherapyService prescriptionTherapyService;
  private final IpdReferredInfoService ipdReferredInfoService;

  private Function<String, InputStream> function = this.getClass()::getResourceAsStream;

  @Transactional
  public PrescriptionDto savePrescription(PrescriptionDto prescriptionDto) {
    prescriptionDto.setPrescriptionNcId(generateNcId(PRESCRIPTION_PREFIX));
    prescriptionDto.setPrescriptionDate(LocalDateTime.now());
    prescriptionDto.setPrescribedById(currentEmployeeProvider.getCurrentEmployee().getId());
    prescriptionDto.setPrescribedByName(currentEmployeeProvider.getCurrentEmployee().getFullName());

    Prescription prescriptionSaved = prescriptionRepository.save(mapPrescription(prescriptionDto));
    savePrescriptionComposition(prescriptionSaved, prescriptionDto);

    if (prescriptionDto.getPrescriptionTypeKey().equals(PrescriptionType.IPD_GENERAL) ||
      prescriptionDto.getPrescriptionTypeKey().equals(PrescriptionType.IPD_DISCHARGE) ||
      prescriptionDto.getPrescriptionTypeKey().equals(PrescriptionType.IPD_NURSE) ||
      prescriptionDto.getPrescriptionTypeKey().equals(PrescriptionType.ICU_NURSE)) {
      if (!StringUtils.isEmpty(prescriptionDto.getReferredDepartmentId()) ||
        !StringUtils.isEmpty(prescriptionDto.getReferredHospitalId())) {
        ipdReferredInfoService.save(IpdReferredInfoTransform.toIpdReferredInfoDto(prescriptionSaved));
      }
    } else {
      this.referredAppointmentInfoService.saveReferredAppointmentInfo(prescriptionSaved, prescriptionDto);
    }

    var medicineDeliveryDto = PrescriptionTransform.toMedicineDeliveryDtoWithMedicineDeliveryDetailDto(prescriptionSaved, prescriptionDto);
    pharmacySupport.saveMedicineDelivery(medicineDeliveryDto);

    if (!StringUtils.isEmpty(prescriptionDto.getAdmissionRequestDepartmentId())) {
      var admissionRequestDto = PrescriptionTransform.toAdmissionRequestDto(prescriptionSaved, prescriptionDto);
      clinicalSupport.saveAdmissionRequest(admissionRequestDto);
    }

    if (!StringUtils.isEmpty(prescriptionDto.getIpdTransferRequestDepartmentIdTo()) &&
      prescriptionSaved.getPrescriptionTypeKey().equals(PrescriptionType.IPD_GENERAL)) {
      var departmentIdList = new ArrayList<String>();
      departmentIdList.add(prescriptionDto.getDepartmentId());
      departmentIdList.add(prescriptionDto.getIpdTransferRequestDepartmentIdTo());
      var departmentSearchDto = new DepartmentSearchDto().setDepartmentIdList(departmentIdList);
      var departmentDtoList = registrationSupport.searchDepartment(departmentSearchDto).getContent();
      var transferRequestDto = PrescriptionTransform.toTransferRequestDto(prescriptionSaved, prescriptionDto, departmentDtoList);
      var admissionRequestDtoFromClinical = clinicalSupport.saveTransferRequest(transferRequestDto);
      prescriptionSaved.setIpdTransferRequestId(admissionRequestDtoFromClinical.getId());
    }

    if (prescriptionSaved.getPrescriptionTypeKey().equals(PrescriptionType.IPD_DISCHARGE)) {
      var dischargeRequestDto = PrescriptionTransform.toDischargeRequestDto(prescriptionSaved, prescriptionDto);
      clinicalSupport.saveDischargeRequest(dischargeRequestDto);
    }
    if (Objects.nonNull(prescriptionDto.getAppointmentDto()) && StringUtils.isNotBlank(prescriptionDto.getAppointmentDto().getId())) {
      var appointment = appointmentService
        .updateAppointmentStatusForPrescriptionSaveAndUpdate(prescriptionDto.getAppointmentDto().getId());
    }
    if (prescriptionSaved.getPrescriptionTypeKey().equals(PrescriptionType.EMERGENCY_GENERAL)
      && Objects.nonNull(prescriptionSaved.getDeathTypeEnumKey())) {
      var deathDeclarationInfoDto = PrescriptionTransform.toDeathDeclarationInfoDto(prescriptionSaved);
      clinicalSupport.saveDeathDeclarationInfo(deathDeclarationInfoDto);
    }
    if (prescriptionDto.getPoliceCaseFlag().equals(true)) {
      var t = new PatientPoliceCaseDto();
      t.setReason(prescriptionDto.getPoliceCaseReason());
      t.setPrescriptionId(prescriptionSaved.getId());
      t.setPrescriptionNcId(prescriptionSaved.getPrescriptionNcId());
      t.setPatientId(prescriptionSaved.getPatientId());
      t.setPatientRegId(prescriptionSaved.getPatientRegId());
      var patientPoliceCaseDto = clinicalSupport.saveUpdatePoliceCase(t);
      prescriptionSaved.setPoliceCaseId(patientPoliceCaseDto.getId());
      prescriptionSaved.setPoliceCaseNcId(patientPoliceCaseDto.getNcId());
      prescriptionRepository.save(prescriptionSaved);
    }
    return mapPrescriptionDto(prescriptionSaved);
  }

  private void savePrescriptionComposition(Prescription prescription, PrescriptionDto prescriptionDto) {
    prescriptionVitalService.savePrescriptionVital(prescription, prescriptionDto.getPrescriptionVitalDtoList());
    prescriptionChiefComplaintService.savePrescriptionChiefComplaint(prescription, prescriptionDto.getPrescriptionChiefComplaintDtoList());
    prescriptionMedicalHistoryService.savePrescriptionMedicalHistory(prescription, prescriptionDto.getPrescriptionMedicalHistoryDtoList());
    prescriptionPastHistoryService.savePrescriptionPastHistory(prescription, prescriptionDto.getPrescriptionPastHistoryDtoList());
    prescriptionAdviceService.savePrescriptionAdvice(prescription, prescriptionDto.getPrescriptionAdviceDtoList());
    prescriptionAllergyService.savePrescriptionAllergy(prescription, prescriptionDto.getPrescriptionAllergyDtoList());
    prescriptionDiagnosisService.savePrescriptionDiagnosis(prescription, prescriptionDto.getPrescriptionDiagnosisDtoList());
    prescriptionChronicDiseaseService.savePrescriptionChronicDisease(prescription, prescriptionDto.getPrescriptionChronicDiseaseDtoList());
    prescriptionInvestigationService.savePrescriptionInvestigation(prescription, prescriptionDto.getPrescriptionInvestigationDtoList());
    prescriptionProcedureService.savePrescriptionProcedure(prescription, prescriptionDto.getPrescriptionProcedureDtoList());

    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionFileUploadDtoList())) {
      prescriptionFileUploadService.saveFileUpload(prescription, prescriptionDto.getPrescriptionFileUploadDtoList());
    }
    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionTreatmentDtoList())) {
      prescriptionTreatmentService.savePrescriptionTreatment(prescription, prescriptionDto.getPrescriptionTreatmentDtoList());
    }
    if (Objects.nonNull(prescriptionDto.getPrescriptionEyeDto())) {
      prescriptionEyeService.savePrescriptionEye(prescription, prescriptionDto.getPrescriptionEyeDto());
    }
    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionDentalFindingDtoList())) {
      prescriptionDentalFindingService.savePrescriptionDentalFinding(prescription, prescriptionDto.getPrescriptionDentalFindingDtoList());
    }
    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionDentalTreatmentPlanDtoList())) {
      prescriptionDentalTreatmentPlanService.savePrescriptionDentalTreatmentPlan(prescription, prescriptionDto.getPrescriptionDentalTreatmentPlanDtoList());
    }
    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionTherapyDtoList())) {
      prescriptionTherapyService.saveOrUpdatePrescriptionTherapy(prescription, prescriptionDto.getPrescriptionTherapyDtoList());
    }
  }

  @Transactional
  public PrescriptionDto updatePrescription(PrescriptionDto prescriptionDto) {

    Prescription prescriptionFromDb1 = entityValidationService.validatePrescription(prescriptionDto.getId());

    if (prescriptionFromDb1.getPoliceCaseFlag().equals(false) && prescriptionDto.getPoliceCaseFlag().equals(true)) {
      var t = new PatientPoliceCaseDto();
      t.setReason(prescriptionDto.getPoliceCaseReason());
      t.setPrescriptionId(prescriptionFromDb1.getId());
      t.setPrescriptionNcId(prescriptionFromDb1.getPrescriptionNcId());
      t.setPatientId(prescriptionFromDb1.getPatientId());
      t.setPatientRegId(prescriptionFromDb1.getPatientRegId());
      var patientPoliceCaseDto = clinicalSupport.saveUpdatePoliceCase(t);
      prescriptionFromDb1.setPoliceCaseFlag(true);
      prescriptionFromDb1.setPoliceCaseId(patientPoliceCaseDto.getId());
      prescriptionFromDb1.setPoliceCaseNcId(patientPoliceCaseDto.getNcId());
      var prescriptionUpdated = prescriptionRepository.save(prescriptionFromDb1);
      //System.out.println("police case saved ");
    } else if (prescriptionFromDb1.getPoliceCaseFlag().equals(true) && prescriptionDto.getPoliceCaseFlag().equals(false)) {
      var t = new PatientPoliceCaseDto();
      t.setId(prescriptionFromDb1.getPoliceCaseId());
      clinicalSupport.deletePoliceCase(t);
      prescriptionFromDb1.setPoliceCaseFlag(false);
      prescriptionFromDb1.setPoliceCaseId(null);
      prescriptionFromDb1.setPoliceCaseNcId(null);
      var prescriptionUpdated = prescriptionRepository.save(prescriptionFromDb1);
      //System.out.println("police case deleted ");
    } else if (prescriptionFromDb1.getPoliceCaseFlag().equals(true) && prescriptionDto.getPoliceCaseFlag().equals(true)
      && !Objects.equals(prescriptionFromDb1.getPoliceCaseReason(), prescriptionDto.getPoliceCaseReason())) {
      var t = new PatientPoliceCaseDto();
      t.setId(prescriptionDto.getPoliceCaseId());
      t.setReason(prescriptionDto.getPoliceCaseReason());
      t.setPrescriptionId(prescriptionFromDb1.getId());
      t.setPrescriptionNcId(prescriptionFromDb1.getPrescriptionNcId());
      t.setPatientId(prescriptionFromDb1.getPatientId());
      t.setPatientRegId(prescriptionFromDb1.getPatientRegId());
      clinicalSupport.saveUpdatePoliceCase(t);
      //System.out.println("police case updated ");
    }else{
    }

    mapPrescription(prescriptionFromDb1, prescriptionDto);
    var prescriptionSaved = prescriptionRepository.save(prescriptionFromDb1);
    updatePrescriptionComposition(prescriptionSaved, prescriptionDto);

    if (prescriptionDto.getPrescriptionTypeKey().equals(PrescriptionType.IPD_GENERAL) ||
      prescriptionDto.getPrescriptionTypeKey().equals(PrescriptionType.IPD_DISCHARGE) ||
      prescriptionDto.getPrescriptionTypeKey().equals(PrescriptionType.IPD_NURSE) ||
      prescriptionDto.getPrescriptionTypeKey().equals(PrescriptionType.ICU_NURSE)) {
      ipdReferredInfoService.update(prescriptionSaved);
    } else {
      this.referredAppointmentInfoService.updateReferredAppointmentInfo(prescriptionSaved, prescriptionDto);
    }

    if (Objects.nonNull(prescriptionDto.getAppointmentDto()) && StringUtils.isNotBlank(prescriptionDto.getAppointmentDto().getId())) {
      var appointment = appointmentService
        .updateAppointmentStatusForPrescriptionSaveAndUpdate(prescriptionDto.getAppointmentDto().getId());
    }

    var medicineDeliveryDto = PrescriptionTransform.toMedicineDeliveryDtoWithMedicineDeliveryDetailDto(prescriptionSaved, prescriptionDto);
    pharmacySupport.updateMedicineDelivery(medicineDeliveryDto);

    var admissionRequestDto = PrescriptionTransform.toAdmissionRequestDto(prescriptionSaved, prescriptionDto);

    if (!prescriptionDto.getPrescriptionTypeKey().equals(PrescriptionType.EMERGENCY_GENERAL)) {
      clinicalSupport.updateAdmissionRequest(admissionRequestDto);
    }
    if (prescriptionSaved.getPrescriptionTypeKey().equals(PrescriptionType.IPD_DISCHARGE)) {
      var dischargeRequestDto = PrescriptionTransform.toDischargeRequestDto(prescriptionSaved, prescriptionDto);
      clinicalSupport.updateDischargeRequest(dischargeRequestDto);
    }


    return mapPrescriptionDto(prescriptionSaved);
  }

  private void updatePrescriptionComposition(Prescription prescription, PrescriptionDto prescriptionDto) {
    prescriptionAdviceService.updatePrescriptionAdviceByPrescriptionId(prescription, prescriptionDto.getPrescriptionAdviceDtoList());
    prescriptionVitalService.updatePrescriptionVitalByPrescriptionId(prescription, prescriptionDto.getPrescriptionVitalDtoList());
    prescriptionChiefComplaintService.updatePrescriptionChiefComplaintByPrescriptionId(prescription, prescriptionDto.getPrescriptionChiefComplaintDtoList());
    prescriptionMedicalHistoryService.updatePrescriptionMedicalHistoryByPrescriptionId(prescription, prescriptionDto.getPrescriptionMedicalHistoryDtoList());
    prescriptionPastHistoryService.updatePrescriptionPastHistoryByPrescriptionId(prescription, prescriptionDto.getPrescriptionPastHistoryDtoList());
    prescriptionAllergyService.updatePrescriptionAllergyByPrescriptionId(prescription, prescriptionDto.getPrescriptionAllergyDtoList());
    prescriptionDiagnosisService.updatePrescriptionDiagnosisByPrescriptionId(prescription, prescriptionDto.getPrescriptionDiagnosisDtoList());
    prescriptionChronicDiseaseService.updatePrescriptionChronicDiseaseByPrescriptionId(prescription, prescriptionDto.getPrescriptionChronicDiseaseDtoList());
    prescriptionInvestigationService.updatePrescriptionInvestigationByPrescriptionId(prescription, prescriptionDto.getPrescriptionInvestigationDtoList());
    prescriptionProcedureService.updatePrescriptionProcedureByPrescriptionId(prescription, prescriptionDto.getPrescriptionProcedureDtoList());
    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionTreatmentDtoList())) {
      prescriptionTreatmentService.savePrescriptionTreatment(prescription, prescriptionDto.getPrescriptionTreatmentDtoList());
    }
    if (Objects.nonNull(prescriptionDto.getPrescriptionEyeDto())) {
      prescriptionEyeService.updatePrescriptionEye(prescription, prescriptionDto.getPrescriptionEyeDto());
    }
    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionDentalFindingDtoList())) {
      prescriptionDentalFindingService.updatePrescriptionDentalFinding(prescription, prescriptionDto.getPrescriptionDentalFindingDtoList());
    }
    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionDentalTreatmentPlanDtoList())) {
      prescriptionDentalTreatmentPlanService.updatePrescriptionDentalTreatmentPlan(prescription, prescriptionDto.getPrescriptionDentalTreatmentPlanDtoList());
    }
    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionTherapyDtoList())) {
      prescriptionTherapyService.saveOrUpdatePrescriptionTherapy(prescription, prescriptionDto.getPrescriptionTherapyDtoList());
    }
    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionFileUploadDtoList())) {
      prescriptionFileUploadService.updatePrescriptionFileUploadByPrescriptionId(prescription, prescriptionDto.getPrescriptionFileUploadDtoList());
    }
  }

  @Transactional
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

/*    var prescriptionTreatmentSearchDto = new PrescriptionTreatmentSearchDto().setPrescriptionId(prescriptionId);
    prescriptionTreatmentSearchDto.setPage(0);
    prescriptionTreatmentSearchDto.setSize(500);
    prescriptionDto.setPrescriptionTreatmentDtoList(prescriptionTreatmentService.search(prescriptionTreatmentSearchDto).getContent());*/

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

  private String generateNcId(String prefix) {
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

  private String getLastNcId(String prescriptionValue, String prefix) {
    synchronized (this) {
      final QPrescription prescription = QPrescription.prescription;
      final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);
      if (PRESCRIPTION_PREFIX.equals(prefix)) {
        Prescription data = query.from(prescription)
          .where(prescription.prescriptionNcId.like("%" + prescriptionValue + "%"))
          .orderBy(prescription.prescriptionNcId.desc())
          .fetchFirst();
        if (Objects.nonNull(data)) {
          return data.getPrescriptionNcId();
        }
      }
      return StringUtils.EMPTY;
    }
  }


  private void disablePrescriptionChronicDiseaseList(Prescription prescription) {
    final QPrescriptionChronicDisease pinv = QPrescriptionChronicDisease.prescriptionChronicDisease;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pinv)
      .set(pinv.enabled, false)
      .set(pinv.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(pinv.lastModifiedDate, LocalDateTime.now())
      .where(pinv.prescriptionId.eq(prescription.getId()))
      .execute();
  }

  private void disablePrescriptionAllergyList(Prescription prescription) {
    final QPrescriptionAllergy pinv = QPrescriptionAllergy.prescriptionAllergy;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pinv)
      .set(pinv.enabled, false)
      .set(pinv.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(pinv.lastModifiedDate, LocalDateTime.now())
      .where(pinv.prescriptionId.eq(prescription.getId()))
      .execute();
  }

  private void disablePrescriptionVitalList(Prescription prescription) {
    final QPrescriptionVital pinv = QPrescriptionVital.prescriptionVital;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pinv)
      .set(pinv.enabled, false)
      .set(pinv.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(pinv.lastModifiedDate, LocalDateTime.now())
      .where(pinv.prescriptionId.eq(prescription.getId()))
      .execute();
  }

  private void disablePrescriptionTreatmentList(Prescription prescription) {
    final QPrescriptionTreatment qPrescriptionTreatment = QPrescriptionTreatment.prescriptionTreatment;

    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(qPrescriptionTreatment)
      .set(qPrescriptionTreatment.enabled, false)
      .set(qPrescriptionTreatment.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(qPrescriptionTreatment.lastModifiedDate, LocalDateTime.now())
      .where(qPrescriptionTreatment.prescriptionId.eq(prescription.getId()))
      .execute();

  }

  private void disablePrescriptionInvestigationList(Prescription prescription) {
    final QPrescriptionInvestigation pinv = QPrescriptionInvestigation.prescriptionInvestigation;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pinv)
      .set(pinv.enabled, false)
      .set(pinv.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(pinv.lastModifiedDate, LocalDateTime.now())
      .where(pinv.prescriptionId.eq(prescription.getId()))
      .execute();
  }

  private void disablePrescriptionPastHistoryList(Prescription prescription) {
    final QPrescriptionPastHistory phis = QPrescriptionPastHistory.prescriptionPastHistory;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(phis)
      .set(phis.enabled, false)
      .set(phis.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(phis.lastModifiedDate, LocalDateTime.now())
      .where(phis.prescriptionId.eq(prescription.getId()))
      .execute();
  }

  private void disablePrescriptionEye(Prescription prescription) {
    final QPrescriptionEye pe = QPrescriptionEye.prescriptionEye;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pe)
      .set(pe.enabled, false)
      .set(pe.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(pe.lastModifiedDate, LocalDateTime.now())
      .where(pe.prescriptionId.eq(prescription.getId()))
      .execute();
  }

  private void disablePrescriptionProcedureList(Prescription prescription) {
    final QPrescriptionProcedure ppro = QPrescriptionProcedure.prescriptionProcedure;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(ppro)
      .set(ppro.enabled, false)
      .set(ppro.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(ppro.lastModifiedDate, LocalDateTime.now())
      .where(ppro.prescriptionId.eq(prescription.getId()))
      .execute();
  }

  private void disablePrescriptionChiefComplaintList(Prescription prescription) {
    final QPrescriptionChiefComplaint pcom = QPrescriptionChiefComplaint.prescriptionChiefComplaint;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pcom)
      .set(pcom.enabled, false)
      .set(pcom.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(pcom.lastModifiedDate, LocalDateTime.now())
      .where(pcom.prescriptionId.eq(prescription.getId()))
      .execute();
  }

  private void disablePrescriptionAdviceList(Prescription prescription) {
    final QPrescriptionAdvice pad = QPrescriptionAdvice.prescriptionAdvice;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pad)
      .set(pad.enabled, false)
      .set(pad.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(pad.lastModifiedDate, LocalDateTime.now())
      .where(pad.prescriptionId.eq(prescription.getId()))
      .execute();
  }

  private void disablePrescriptionDiagnosisList(Prescription prescription) {
    final QPrescriptionDiagnosis pdia = QPrescriptionDiagnosis.prescriptionDiagnosis;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pdia)
      .set(pdia.enabled, false)
      .set(pdia.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(pdia.lastModifiedDate, LocalDateTime.now())
      .where(pdia.prescriptionId.eq(prescription.getId()))
      .execute();
  }

  private void disablePrescription(Prescription prescription) {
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
