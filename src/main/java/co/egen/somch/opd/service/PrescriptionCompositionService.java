package co.egen.somch.opd.service;

import co.egen.somch.common.dto.clinical_service.PatientPoliceCaseDto;
import co.egen.somch.common.dto.opd_service.*;
import co.egen.somch.common.dto.opd_service.request_dto.PrescriptionSearchDto;
import co.egen.somch.common.dto.registration_service.DepartmentSearchDto;
import co.egen.somch.common.enums.opd_service.PrescriptionType;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.common.utill.StringUtil;
import co.egen.somch.common.utill.TransformUtil;
import co.egen.somch.opd.controller.request_dto.PrescriptionTherapySearchDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionWithTreatmentSearchDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.proxy.clinical_service.support.ClinicalSupport;
import co.egen.somch.opd.proxy.pharmacy_service.support.PharmacySupport;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.repository.PrescriptionDentalFindingDetailRepository;
import co.egen.somch.opd.repository.PrescriptionDentalFindingRepository;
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
public class PrescriptionCompositionService {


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
  private final PrescriptionTreatmentService prescriptionTreatmentService;
  private final PrescriptionEyeService prescriptionEyeService;
  private final PrescriptionDentalFindingRepository prescriptionDentalFindingRepository;
  private final PrescriptionDentalFindingDetailRepository prescriptionDentalFindingDetailRepository;

  private final PrescriptionDentalTreatmentPlanService prescriptionDentalTreatmentPlanService;

  private final PrescriptionFileUploadService prescriptionFileUploadService;
  private final PrescriptionTherapyService prescriptionTherapyService;


  private Function<String, InputStream> function = this.getClass()::getResourceAsStream;


  @Transactional
  public PrescriptionDto savePrescriptionComposition1(PrescriptionDto prescriptionDtoRequest, PrescriptionDto prescriptionDtoForReturn) {

    if (!CollectionUtils.isEmpty(prescriptionDtoRequest.getPrescriptionVitalDtoList())) {
      List<PrescriptionVital> prescriptionVitalList = toPrescriptionVitalList(prescriptionDtoForReturn, prescriptionDtoRequest.getPrescriptionVitalDtoList());
      List<PrescriptionVital> prescriptionVitalListSaved = prescriptionVitalService.savePrescriptionVital(prescriptionVitalList);
      List<PrescriptionVitalDto> prescriptionVitalDtoList = TransformUtil.copyList(prescriptionVitalListSaved, PrescriptionVitalDto.class);
      prescriptionDtoForReturn.setPrescriptionVitalDtoList(prescriptionVitalDtoList);
    }

    if (!CollectionUtils.isEmpty(prescriptionDtoRequest.getPrescriptionChiefComplaintDtoList())) {
      List<PrescriptionChiefComplaint> prescriptionChiefComplaintList = toPrescriptionChiefComplaintList(prescriptionDtoForReturn, prescriptionDtoRequest.getPrescriptionChiefComplaintDtoList());
      List<PrescriptionChiefComplaint> prescriptionChiefComplaintListSaved = prescriptionChiefComplaintService.savePrescriptionChiefComplaint(prescriptionChiefComplaintList);
      List<PrescriptionChiefComplaintDto> prescriptionChiefComplaintDtoList = TransformUtil.copyList(prescriptionChiefComplaintListSaved, PrescriptionChiefComplaintDto.class);
      prescriptionDtoForReturn.setPrescriptionChiefComplaintDtoList(prescriptionChiefComplaintDtoList);
    }
    if (!CollectionUtils.isEmpty(prescriptionDtoRequest.getPrescriptionMedicalHistoryDtoList())) {
      List<PrescriptionMedicalHistory> prescriptionMedicalHistoryList = toPrescriptionMedicalHistoryList(prescriptionDtoForReturn, prescriptionDtoRequest.getPrescriptionMedicalHistoryDtoList());
      List<PrescriptionMedicalHistory> prescriptionMedicalHistoryListSaved = prescriptionMedicalHistoryService.savePrescriptionMedicalHistory(prescriptionMedicalHistoryList);
      List<PrescriptionMedicalHistoryDto> prescriptionMedicalHistoryDtoList = TransformUtil.copyList(prescriptionMedicalHistoryListSaved, PrescriptionMedicalHistoryDto.class);
      prescriptionDtoForReturn.setPrescriptionMedicalHistoryDtoList(prescriptionMedicalHistoryDtoList);
    }
    if (!CollectionUtils.isEmpty(prescriptionDtoRequest.getPrescriptionPastHistoryDtoList())) {
      List<PrescriptionPastHistory> prescriptionPastHistoryList = toPrescriptionPastHistoryList(prescriptionDtoForReturn, prescriptionDtoRequest.getPrescriptionPastHistoryDtoList());
      List<PrescriptionPastHistory> prescriptionPastHistoryListSaved = prescriptionPastHistoryService.savePrescriptionPastHistory(prescriptionPastHistoryList);
      List<PrescriptionPastHistoryDto> prescriptionPastHistoryDtoList = TransformUtil.copyList(prescriptionPastHistoryListSaved, PrescriptionPastHistoryDto.class);
      prescriptionDtoForReturn.setPrescriptionPastHistoryDtoList(prescriptionPastHistoryDtoList);
    }
    if (!CollectionUtils.isEmpty(prescriptionDtoRequest.getPrescriptionAdviceDtoList())) {
      List<PrescriptionAdvice> prescriptionAdviceList = toPrescriptionAdviceList(prescriptionDtoForReturn, prescriptionDtoRequest.getPrescriptionAdviceDtoList());
      List<PrescriptionAdvice> prescriptionAdviceListSaved = prescriptionAdviceService.savePrescriptionAdvice(prescriptionAdviceList);
      List<PrescriptionAdviceDto> prescriptionAdviceDtoList = TransformUtil.copyList(prescriptionAdviceListSaved, PrescriptionAdviceDto.class);
      prescriptionDtoForReturn.setPrescriptionAdviceDtoList(prescriptionAdviceDtoList);
    }
    if (!CollectionUtils.isEmpty(prescriptionDtoRequest.getPrescriptionAllergyDtoList())) {
      List<PrescriptionAllergy> prescriptionAllergyList = toPrescriptionAllergyList(prescriptionDtoForReturn, prescriptionDtoRequest.getPrescriptionAllergyDtoList());
      List<PrescriptionAllergy> prescriptionAllergyListSaved = prescriptionAllergyService.savePrescriptionAllergy(prescriptionAllergyList);
      List<PrescriptionAllergyDto> prescriptionAllergyDtoList = TransformUtil.copyList(prescriptionAllergyListSaved, PrescriptionAllergyDto.class);
      prescriptionDtoForReturn.setPrescriptionAllergyDtoList(prescriptionAllergyDtoList);
    }
    if (!CollectionUtils.isEmpty(prescriptionDtoRequest.getPrescriptionDiagnosisDtoList())) {
      List<PrescriptionDiagnosis> prescriptionDiagnosisList = toPrescriptionDiagnosisList(prescriptionDtoForReturn, prescriptionDtoRequest.getPrescriptionDiagnosisDtoList());
      List<PrescriptionDiagnosis> prescriptionDiagnosisListSaved = prescriptionDiagnosisService.savePrescriptionDiagnosis(prescriptionDiagnosisList);
      List<PrescriptionDiagnosisDto> prescriptionDiagnosisDtoList = TransformUtil.copyList(prescriptionDiagnosisListSaved, PrescriptionDiagnosisDto.class);
      prescriptionDtoForReturn.setPrescriptionDiagnosisDtoList(prescriptionDiagnosisDtoList);
    }
    if (!CollectionUtils.isEmpty(prescriptionDtoRequest.getPrescriptionChronicDiseaseDtoList())) {
      List<PrescriptionChronicDisease> prescriptionChronicDiseaseList = toPrescriptionChronicDiseaseList(prescriptionDtoForReturn, prescriptionDtoRequest.getPrescriptionChronicDiseaseDtoList());
      List<PrescriptionChronicDisease> prescriptionChronicDiseaseListSaved = prescriptionChronicDiseaseService.savePrescriptionChronicDisease(prescriptionChronicDiseaseList);
      List<PrescriptionChronicDiseaseDto> prescriptionChronicDiseaseDtoList = TransformUtil.copyList(prescriptionChronicDiseaseListSaved, PrescriptionChronicDiseaseDto.class);
      prescriptionDtoForReturn.setPrescriptionChronicDiseaseDtoList(prescriptionChronicDiseaseDtoList);
    }
    if (!CollectionUtils.isEmpty(prescriptionDtoRequest.getPrescriptionInvestigationDtoList())) {
      List<PrescriptionInvestigation> prescriptionInvestigationList = toPrescriptionInvestigationList(prescriptionDtoForReturn, prescriptionDtoRequest.getPrescriptionInvestigationDtoList());
      List<PrescriptionInvestigation> prescriptionInvestigationListSaved = prescriptionInvestigationService.savePrescriptionInvestigation(prescriptionInvestigationList);
      List<PrescriptionInvestigationDto> prescriptionInvestigationDtoList = TransformUtil.copyList(prescriptionInvestigationListSaved, PrescriptionInvestigationDto.class);
      prescriptionDtoForReturn.setPrescriptionInvestigationDtoList(prescriptionInvestigationDtoList);
    }
    if (!CollectionUtils.isEmpty(prescriptionDtoRequest.getPrescriptionProcedureDtoList())) {
      List<PrescriptionProcedure> prescriptionProcedureList = toPrescriptionProcedureList(prescriptionDtoForReturn, prescriptionDtoRequest.getPrescriptionProcedureDtoList());
      List<PrescriptionProcedure> prescriptionProcedureListSaved = prescriptionProcedureService.savePrescriptionProcedure(prescriptionProcedureList);
      List<PrescriptionProcedureDto> prescriptionProcedureDtoList = TransformUtil.copyList(prescriptionProcedureListSaved, PrescriptionProcedureDto.class);
      prescriptionDtoForReturn.setPrescriptionProcedureDtoList(prescriptionProcedureDtoList);
    }
    if (!CollectionUtils.isEmpty(prescriptionDtoRequest.getPrescriptionFileUploadDtoList())) {
      List<PrescriptionFileUpload> prescriptionFileUploadList = toPrescriptionFileUploadList(prescriptionDtoForReturn, prescriptionDtoRequest.getPrescriptionFileUploadDtoList());
      List<PrescriptionFileUpload> prescriptionFileUploadListSaved = prescriptionFileUploadService.saveFileUpload(prescriptionFileUploadList);
      List<PrescriptionFileUploadDto> prescriptionFileUploadDtoList = TransformUtil.copyList(prescriptionFileUploadListSaved, PrescriptionFileUploadDto.class);
      prescriptionDtoForReturn.setPrescriptionFileUploadDtoList(prescriptionFileUploadDtoList);
    }
    if (!CollectionUtils.isEmpty(prescriptionDtoRequest.getPrescriptionTreatmentDtoList())) {
      List<PrescriptionTreatment> prescriptionTreatmentList = toPrescriptionTreatmentList(prescriptionDtoForReturn, prescriptionDtoRequest.getPrescriptionTreatmentDtoList());
      List<PrescriptionTreatment> prescriptionTreatmentListSaved = prescriptionTreatmentService.savePrescriptionTreatment(prescriptionTreatmentList);
      List<PrescriptionTreatmentDto> prescriptionTreatmentDtoList = TransformUtil.copyList(prescriptionTreatmentListSaved, PrescriptionTreatmentDto.class);
      prescriptionDtoForReturn.setPrescriptionTreatmentDtoList(prescriptionTreatmentDtoList);
    }
    if (!Objects.isNull(prescriptionDtoRequest.getPrescriptionEyeDto())) {
      PrescriptionEye prescriptionEye = toPrescriptionEye(prescriptionDtoForReturn, prescriptionDtoRequest.getPrescriptionEyeDto());
      PrescriptionEye prescriptionEyeSaved = prescriptionEyeService.savePrescriptionEye(prescriptionEye);
      PrescriptionEyeDto prescriptionEyeDto = TransformUtil.copyProp(prescriptionEyeSaved, PrescriptionEyeDto.class);
      prescriptionDtoForReturn.setPrescriptionEyeDto(prescriptionEyeDto);
    }

    if (!CollectionUtils.isEmpty(prescriptionDtoRequest.getPrescriptionDentalFindingDtoList())) {
      List<PrescriptionDentalFinding> prescriptionDentalFindingList = toPrescriptionDentalFindingList(prescriptionDtoForReturn, prescriptionDtoRequest.getPrescriptionDentalFindingDtoList());
      List<PrescriptionDentalFinding> prescriptionDentalFindingListSaved = prescriptionDentalFindingRepository.saveAll(prescriptionDentalFindingList);
      List<PrescriptionDentalFinding> prescriptionDentalFindingListSavedWithDetail = toPrescriptionDentalFindingListWithDetail(
        prescriptionDentalFindingListSaved, prescriptionDtoRequest.getPrescriptionDentalFindingDtoList());
      List<PrescriptionDentalFindingDetail> prescriptionDentalFindingDetailListSaved = this.prescriptionDentalFindingDetailRepository
        .saveAll(prescriptionDentalFindingListSavedWithDetail.stream()
          .filter(e -> !CollectionUtils.isEmpty(e.getPrescriptionDentalFindingDetailList()))
          .map(e -> e.getPrescriptionDentalFindingDetailList())
          .flatMap(List::stream)
          .collect(Collectors.toList()));

      List<PrescriptionDentalFindingDto> prescriptionDentalFindingDtoListWithDetailDtoList = toPrescriptionDentalFindingDtoListWithDetailDtoList(
        prescriptionDentalFindingListSavedWithDetail, prescriptionDentalFindingDetailListSaved);
    }

    if (!CollectionUtils.isEmpty(prescriptionDtoRequest.getPrescriptionDentalTreatmentPlanDtoList())) {
      List<PrescriptionDentalTreatmentPlan> prescriptionDentalTreatmentPlanList = toPrescriptionDentalTreatmentPlanList(prescriptionDtoForReturn, prescriptionDtoRequest.getPrescriptionDentalTreatmentPlanDtoList());
      List<PrescriptionDentalTreatmentPlan> prescriptionDentalTreatmentPlanListSaved = prescriptionDentalTreatmentPlanService.savePrescriptionDentalTreatmentPlan(prescriptionDentalTreatmentPlanList);
      List<PrescriptionDentalTreatmentPlanDto> prescriptionDentalTreatmentPlanDtoList = TransformUtil.copyList(prescriptionDentalTreatmentPlanListSaved, PrescriptionDentalTreatmentPlanDto.class);
      prescriptionDtoForReturn.setPrescriptionDentalTreatmentPlanDtoList(prescriptionDentalTreatmentPlanDtoList);
    }

    if (!CollectionUtils.isEmpty(prescriptionDtoRequest.getPrescriptionTherapyDtoList())) {
      List<PrescriptionTherapy> prescriptionTherapyList = toPrescriptionTherapyList(prescriptionDtoForReturn, prescriptionDtoRequest.getPrescriptionTherapyDtoList());
      List<PrescriptionTherapy> prescriptionTherapyListSaved = prescriptionTherapyService.savePrescriptionTherapy(prescriptionTherapyList);
      List<PrescriptionTherapyDto> prescriptionTherapyDtoList = TransformUtil.copyList(prescriptionTherapyListSaved, PrescriptionTherapyDto.class);
      prescriptionDtoForReturn.setPrescriptionTherapyDtoList(prescriptionTherapyDtoList);
    }

    return prescriptionDtoForReturn;
  }


  List<PrescriptionChiefComplaint> toPrescriptionChiefComplaintList(PrescriptionDto prescriptionDto, List<PrescriptionChiefComplaintDto> prescriptionChiefComplaintDtoList) {
    return prescriptionChiefComplaintDtoList.stream().map(pccd -> {
      PrescriptionChiefComplaint pcc = TransformUtil.copyProp(pccd, PrescriptionChiefComplaint.class);
      pcc.setPatientId(prescriptionDto.getPatientId());
      pcc.setPatientRegId(prescriptionDto.getPatientRegId());
      pcc.setAdmissionId(prescriptionDto.getAdmissionId());
      pcc.setAdmissionNcId(prescriptionDto.getAdmissionNcId());
      pcc.setPrescription(new Prescription(prescriptionDto.getId()));
      pcc.setPrescriptionNcId(prescriptionDto.getPrescriptionNcId());
      return pcc;
    }).collect(Collectors.toList());
  }

  List<PrescriptionVital> toPrescriptionVitalList(PrescriptionDto prescriptionDto, List<PrescriptionVitalDto> prescriptionVitalDtoList) {
    return prescriptionVitalDtoList.stream().map(pvd -> {
      PrescriptionVital prescriptionVital = TransformUtil.copyProp(pvd, PrescriptionVital.class);
      prescriptionVital.setPatientId(prescriptionDto.getPatientId());
      prescriptionVital.setPatientRegId(prescriptionDto.getPatientRegId());
      prescriptionVital.setAdmissionId(prescriptionDto.getAdmissionId());
      prescriptionVital.setAdmissionNcId(prescriptionDto.getAdmissionNcId());
      prescriptionVital.setPrescription(new Prescription(prescriptionDto.getId()));
      prescriptionVital.setPrescriptionNcId(prescriptionDto.getPrescriptionNcId());
      return prescriptionVital;
    }).collect(Collectors.toList());
  }

  List<PrescriptionMedicalHistory> toPrescriptionMedicalHistoryList(PrescriptionDto prescriptionDto, List<PrescriptionMedicalHistoryDto> prescriptionMedicalHistoryDtoList) {
    return prescriptionMedicalHistoryDtoList.stream().map(pmhd -> {
      PrescriptionMedicalHistory prescriptionMedicalHistory = TransformUtil.copyProp(pmhd, PrescriptionMedicalHistory.class);
      prescriptionMedicalHistory.setPatientId(prescriptionDto.getPatientId());
      prescriptionMedicalHistory.setPatientRegId(prescriptionDto.getPatientRegId());
      prescriptionMedicalHistory.setAdmissionId(prescriptionDto.getAdmissionId());
      prescriptionMedicalHistory.setAdmissionNcId(prescriptionDto.getAdmissionNcId());
      prescriptionMedicalHistory.setPrescription(new Prescription(prescriptionDto.getId()));
      prescriptionMedicalHistory.setPrescriptionNcId(prescriptionDto.getPrescriptionNcId());
      return prescriptionMedicalHistory;
    }).collect(Collectors.toList());
  }

  List<PrescriptionPastHistory> toPrescriptionPastHistoryList(PrescriptionDto prescriptionDto, List<PrescriptionPastHistoryDto> prescriptionPastHistoryDtoList) {
    return prescriptionPastHistoryDtoList.stream().map(pphd -> {
      PrescriptionPastHistory prescriptionPastHistory = TransformUtil.copyProp(pphd, PrescriptionPastHistory.class);
      prescriptionPastHistory.setPatientId(prescriptionDto.getPatientId());
      prescriptionPastHistory.setPatientRegId(prescriptionDto.getPatientRegId());
      prescriptionPastHistory.setAdmissionId(prescriptionDto.getAdmissionId());
      prescriptionPastHistory.setAdmissionNcId(prescriptionDto.getAdmissionNcId());
      prescriptionPastHistory.setPrescription(new Prescription(prescriptionDto.getId()));
      prescriptionPastHistory.setPrescriptionNcId(prescriptionDto.getPrescriptionNcId());
      return prescriptionPastHistory;
    }).collect(Collectors.toList());
  }

  List<PrescriptionAdvice> toPrescriptionAdviceList(PrescriptionDto prescriptionDto, List<PrescriptionAdviceDto> prescriptionAdviceDtoList) {
    return prescriptionAdviceDtoList.stream().map(pad -> {
      PrescriptionAdvice prescriptionAdvice = TransformUtil.copyProp(pad, PrescriptionAdvice.class);
      prescriptionAdvice.setPatientId(prescriptionDto.getPatientId());
      prescriptionAdvice.setPatientRegId(prescriptionDto.getPatientRegId());
      prescriptionAdvice.setAdmissionId(prescriptionDto.getAdmissionId());
      prescriptionAdvice.setAdmissionNcId(prescriptionDto.getAdmissionNcId());
      prescriptionAdvice.setPrescription(new Prescription(prescriptionDto.getId()));
      prescriptionAdvice.setPrescriptionNcId(prescriptionDto.getPrescriptionNcId());
      return prescriptionAdvice;
    }).collect(Collectors.toList());
  }

  List<PrescriptionAllergy> toPrescriptionAllergyList(PrescriptionDto prescriptionDto, List<PrescriptionAllergyDto> prescriptionAllergyDtoList) {
    return prescriptionAllergyDtoList.stream().map(pad -> {
      PrescriptionAllergy prescriptionAllergy = TransformUtil.copyProp(pad, PrescriptionAllergy.class);
      prescriptionAllergy.setPatientId(prescriptionDto.getPatientId());
      prescriptionAllergy.setPatientRegId(prescriptionDto.getPatientRegId());
      prescriptionAllergy.setAdmissionId(prescriptionDto.getAdmissionId());
      prescriptionAllergy.setAdmissionNcId(prescriptionDto.getAdmissionNcId());
      prescriptionAllergy.setPrescription(new Prescription(prescriptionDto.getId()));
      prescriptionAllergy.setPrescriptionNcId(prescriptionDto.getPrescriptionNcId());
      return prescriptionAllergy;
    }).collect(Collectors.toList());
  }

  List<PrescriptionDiagnosis> toPrescriptionDiagnosisList(PrescriptionDto prescriptionDto, List<PrescriptionDiagnosisDto> prescriptionDiagnosisDtoList) {
    return prescriptionDiagnosisDtoList.stream().map(pdd -> {
      PrescriptionDiagnosis prescriptionDiagnosis = TransformUtil.copyProp(pdd, PrescriptionDiagnosis.class);
      prescriptionDiagnosis.setPatientId(prescriptionDto.getPatientId());
      prescriptionDiagnosis.setPatientRegId(prescriptionDto.getPatientRegId());
      prescriptionDiagnosis.setAdmissionId(prescriptionDto.getAdmissionId());
      prescriptionDiagnosis.setAdmissionNcId(prescriptionDto.getAdmissionNcId());
      prescriptionDiagnosis.setPrescription(new Prescription(prescriptionDto.getId()));
      prescriptionDiagnosis.setPrescriptionNcId(prescriptionDto.getPrescriptionNcId());
      return prescriptionDiagnosis;
    }).collect(Collectors.toList());
  }

  List<PrescriptionChronicDisease> toPrescriptionChronicDiseaseList(PrescriptionDto prescriptionDto, List<PrescriptionChronicDiseaseDto> prescriptionChronicDiseaseDtoList) {
    return prescriptionChronicDiseaseDtoList.stream().map(pcdd -> {
      PrescriptionChronicDisease prescriptionChronicDisease = TransformUtil.copyProp(pcdd, PrescriptionChronicDisease.class);
      prescriptionChronicDisease.setPatientId(prescriptionDto.getPatientId());
      prescriptionChronicDisease.setPatientRegId(prescriptionDto.getPatientRegId());
      prescriptionChronicDisease.setAdmissionId(prescriptionDto.getAdmissionId());
      prescriptionChronicDisease.setAdmissionNcId(prescriptionDto.getAdmissionNcId());
      prescriptionChronicDisease.setPrescription(new Prescription(prescriptionDto.getId()));
      prescriptionChronicDisease.setPrescriptionNcId(prescriptionDto.getPrescriptionNcId());
      return prescriptionChronicDisease;
    }).collect(Collectors.toList());
  }

  List<PrescriptionInvestigation> toPrescriptionInvestigationList(PrescriptionDto prescriptionDto, List<PrescriptionInvestigationDto> prescriptionInvestigationDtoList) {
    return prescriptionInvestigationDtoList.stream().map(pid -> {
      PrescriptionInvestigation prescriptionInvestigation = TransformUtil.copyProp(pid, PrescriptionInvestigation.class);
      prescriptionInvestigation.setPatientId(prescriptionDto.getPatientId());
      prescriptionInvestigation.setPatientRegId(prescriptionDto.getPatientRegId());
      prescriptionInvestigation.setAdmissionId(prescriptionDto.getAdmissionId());
      prescriptionInvestigation.setAdmissionNcId(prescriptionDto.getAdmissionNcId());
      prescriptionInvestigation.setPrescription(new Prescription(prescriptionDto.getId()));
      prescriptionInvestigation.setPrescriptionNcId(prescriptionDto.getPrescriptionNcId());
      return prescriptionInvestigation;
    }).collect(Collectors.toList());
  }

  List<PrescriptionProcedure> toPrescriptionProcedureList(PrescriptionDto prescriptionDto, List<PrescriptionProcedureDto> prescriptionProcedureDtoList) {
    return prescriptionProcedureDtoList.stream().map(ppd -> {
      PrescriptionProcedure prescriptionProcedure = TransformUtil.copyProp(ppd, PrescriptionProcedure.class);
      prescriptionProcedure.setPatientId(prescriptionDto.getPatientId());
      prescriptionProcedure.setPatientRegId(prescriptionDto.getPatientRegId());
      prescriptionProcedure.setAdmissionId(prescriptionDto.getAdmissionId());
      prescriptionProcedure.setAdmissionNcId(prescriptionDto.getAdmissionNcId());
      prescriptionProcedure.setPrescription(new Prescription(prescriptionDto.getId()));
      prescriptionProcedure.setPrescriptionNcId(prescriptionDto.getPrescriptionNcId());
      return prescriptionProcedure;
    }).collect(Collectors.toList());
  }

  List<PrescriptionFileUpload> toPrescriptionFileUploadList(PrescriptionDto prescriptionDto, List<PrescriptionFileUploadDto> prescriptionFileUploadDtoList) {
    return prescriptionFileUploadDtoList.stream().map(pfud -> {
      PrescriptionFileUpload prescriptionFileUpload = TransformUtil.copyProp(pfud, PrescriptionFileUpload.class);
      prescriptionFileUpload.setPatientId(prescriptionDto.getPatientId());
      prescriptionFileUpload.setPatientRegId(prescriptionDto.getPatientRegId());
      prescriptionFileUpload.setAdmissionId(prescriptionDto.getAdmissionId());
      prescriptionFileUpload.setAdmissionNcId(prescriptionDto.getAdmissionNcId());
      prescriptionFileUpload.setPrescription(new Prescription(prescriptionDto.getId()));
      prescriptionFileUpload.setPrescriptionNcId(prescriptionDto.getPrescriptionNcId());
      return prescriptionFileUpload;
    }).collect(Collectors.toList());
  }

  PrescriptionEye toPrescriptionEye(PrescriptionDto prescriptionDto, PrescriptionEyeDto prescriptionEyeDto) {
    PrescriptionEye prescriptionEye = TransformUtil.copyProp(prescriptionEyeDto, PrescriptionEye.class);
    prescriptionEye.setPatientId(prescriptionDto.getPatientId());
    prescriptionEye.setPatientRegId(prescriptionDto.getPatientRegId());
    prescriptionEye.setAdmissionId(prescriptionDto.getAdmissionId());
    prescriptionEye.setAdmissionNcId(prescriptionDto.getAdmissionNcId());
    prescriptionEye.setPrescription(new Prescription(prescriptionDto.getId()));
    prescriptionEye.setPrescriptionNcId(prescriptionDto.getPrescriptionNcId());
    return prescriptionEye;
  }

  List<PrescriptionDentalFinding> toPrescriptionDentalFindingList(PrescriptionDto prescriptionDto,
                                                                  List<PrescriptionDentalFindingDto> prescriptionDentalFindingDtoList) {
    return prescriptionDentalFindingDtoList.stream().map(pdfd -> {
      PrescriptionDentalFinding prescriptionDentalFinding = TransformUtil.copyProp(pdfd, PrescriptionDentalFinding.class);
      prescriptionDentalFinding.setPatientId(prescriptionDto.getPatientId());
      prescriptionDentalFinding.setPatientRegId(prescriptionDto.getPatientRegId());
      prescriptionDentalFinding.setAdmissionId(prescriptionDto.getAdmissionId());
      prescriptionDentalFinding.setAdmissionNcId(prescriptionDto.getAdmissionNcId());
      prescriptionDentalFinding.setPrescription(new Prescription(prescriptionDto.getId()));
      prescriptionDentalFinding.setPrescriptionNcId(prescriptionDto.getPrescriptionNcId());
      prescriptionDentalFinding.setIdTemp(pdfd.getId());
      return prescriptionDentalFinding;
    }).collect(Collectors.toList());
  }

  List<PrescriptionDentalFindingDto> toPrescriptionDentalFindingDtoListWithDetailDtoList(List<PrescriptionDentalFinding> prescriptionDentalFindingListSavedWithDetail,
                                                                                         List<PrescriptionDentalFindingDetail> prescriptionDentalFindingDetailListSaved) {
    return prescriptionDentalFindingListSavedWithDetail.stream().map(pdf -> {
      var prescriptionDentalFindingDto = TransformUtil.copyProp(pdf, PrescriptionDentalFindingDto.class);
      List<PrescriptionDentalFindingDetailDto> prescriptionDentalFindingDetailList = prescriptionDentalFindingDetailListSaved.stream()
        .filter(pdfDetail -> Objects.equals(pdfDetail.getPrescriptionDentalFindingId(), pdf.getId()))
        .map(pdfDetail -> TransformUtil.copyProp(pdfDetail, PrescriptionDentalFindingDetailDto.class)).collect(Collectors.toList());
      prescriptionDentalFindingDto.setPrescriptionDentalFindingDetailDtoList(prescriptionDentalFindingDetailList);
      return prescriptionDentalFindingDto;
    }).collect(Collectors.toList());
  }

  List<PrescriptionDentalFinding> toPrescriptionDentalFindingListWithDetail(List<PrescriptionDentalFinding> prescriptionDentalFindingListSaved,
                                                                            List<PrescriptionDentalFindingDto> prescriptionDentalFindingDtoList) {
    return prescriptionDentalFindingListSaved.stream().map(pdfSaved -> {
      return prescriptionDentalFindingDtoList.stream()
        .filter(pdfDtoWithDetail -> Objects.equals(pdfDtoWithDetail.getId(), pdfSaved.getIdTemp()))
        .map(pdfDtoWithDetail -> {
          List<PrescriptionDentalFindingDetail> pdfd2 = pdfDtoWithDetail.getPrescriptionDentalFindingDetailDtoList().stream().map(e3 -> {
            PrescriptionDentalFindingDetail t = TransformUtil.copyProp(e3, PrescriptionDentalFindingDetail.class);
            t.setPrescriptionDentalFinding(new PrescriptionDentalFinding(pdfSaved.getId()));
            t.setPrescriptionDentalFindingId(pdfSaved.getId());
            return t;
          }).collect(Collectors.toList());

          pdfSaved.setPrescriptionDentalFindingDetailList(pdfd2);
          return pdfSaved;
        }).findFirst().orElse(null);
    }).collect(Collectors.toList());
  }

  List<PrescriptionDentalFinding> toPrescriptionDentalFindingDetailList(PrescriptionDto prescriptionDto,
                                                                        List<PrescriptionDentalFinding> prescriptionDentalFindingList,
                                                                        List<PrescriptionDentalFindingDto> prescriptionDentalFindingDtoList
  ) {
    return prescriptionDentalFindingDtoList.stream().map(pdfd -> {
      PrescriptionDentalFinding prescriptionDentalFinding = TransformUtil.copyProp(pdfd, PrescriptionDentalFinding.class);
      prescriptionDentalFinding.setPatientId(prescriptionDto.getPatientId());
      prescriptionDentalFinding.setPatientRegId(prescriptionDto.getPatientRegId());
      prescriptionDentalFinding.setAdmissionId(prescriptionDto.getAdmissionId());
      prescriptionDentalFinding.setAdmissionNcId(prescriptionDto.getAdmissionNcId());
      prescriptionDentalFinding.setPrescription(new Prescription(prescriptionDto.getId()));
      prescriptionDentalFinding.setPrescriptionNcId(prescriptionDto.getPrescriptionNcId());
     /* prescriptionDentalFinding.setPrescriptionDentalFindingDetailList(
        TransformUtil.copyList(pdfd.getPrescriptionDentalFindingDetailDtoList(), PrescriptionDentalFindingDetail.class));*/
      return prescriptionDentalFinding;
    }).collect(Collectors.toList());
  }

  List<PrescriptionDentalTreatmentPlan> toPrescriptionDentalTreatmentPlanList(PrescriptionDto prescriptionDto, List<PrescriptionDentalTreatmentPlanDto> prescriptionDentalTreatmentPlanDtoList) {
    return prescriptionDentalTreatmentPlanDtoList.stream().map(pdtpd -> {
      PrescriptionDentalTreatmentPlan prescriptionDentalTreatmentPlan = TransformUtil.copyProp(pdtpd, PrescriptionDentalTreatmentPlan.class);
      prescriptionDentalTreatmentPlan.setPatientId(prescriptionDto.getPatientId());
      prescriptionDentalTreatmentPlan.setPatientRegId(prescriptionDto.getPatientRegId());
      prescriptionDentalTreatmentPlan.setAdmissionId(prescriptionDto.getAdmissionId());
      prescriptionDentalTreatmentPlan.setAdmissionNcId(prescriptionDto.getAdmissionNcId());
      prescriptionDentalTreatmentPlan.setPrescription(new Prescription(prescriptionDto.getId()));
      prescriptionDentalTreatmentPlan.setPrescriptionNcId(prescriptionDto.getPrescriptionNcId());
      return prescriptionDentalTreatmentPlan;
    }).collect(Collectors.toList());
  }

  List<PrescriptionTherapy> toPrescriptionTherapyList(PrescriptionDto prescriptionDto, List<PrescriptionTherapyDto> prescriptionTherapyDtoList) {
    return prescriptionTherapyDtoList.stream().map(ptd -> {
      PrescriptionTherapy prescriptionTherapy = TransformUtil.copyProp(ptd, PrescriptionTherapy.class);
      prescriptionTherapy.setPatientId(prescriptionDto.getPatientId());
      prescriptionTherapy.setPatientRegId(prescriptionDto.getPatientRegId());
      prescriptionTherapy.setAdmissionId(prescriptionDto.getAdmissionId());
      prescriptionTherapy.setAdmissionNcId(prescriptionDto.getAdmissionNcId());
      prescriptionTherapy.setPrescription(new Prescription(prescriptionDto.getId()));
      prescriptionTherapy.setPrescriptionNcId(prescriptionDto.getPrescriptionNcId());
      return prescriptionTherapy;
    }).collect(Collectors.toList());
  }

  List<PrescriptionTreatment> toPrescriptionTreatmentList(PrescriptionDto prescriptionDto, List<PrescriptionTreatmentDto> prescriptionTreatmentDtoList) {
    return prescriptionTreatmentDtoList.stream().map(ptd -> {
      PrescriptionTreatment prescriptionTreatment = TransformUtil.copyProp(ptd, PrescriptionTreatment.class);
      prescriptionTreatment.setPatientId(prescriptionDto.getPatientId());
      prescriptionTreatment.setPatientRegId(prescriptionDto.getPatientRegId());
      prescriptionTreatment.setAdmissionId(prescriptionDto.getAdmissionId());
      prescriptionTreatment.setAdmissionNcId(prescriptionDto.getAdmissionNcId());
      prescriptionTreatment.setPrescription(new Prescription(prescriptionDto.getId()));
      prescriptionTreatment.setPrescriptionNcId(prescriptionDto.getPrescriptionNcId());
      return prescriptionTreatment;
    }).collect(Collectors.toList());
  }

}
