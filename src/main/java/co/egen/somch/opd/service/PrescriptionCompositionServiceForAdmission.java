package co.egen.somch.opd.service;

import co.egen.somch.common.dto.clinical_service.PatientAdmissionInfoDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionAdvice;
import co.egen.somch.opd.entity.QPrescriptionAllergy;
import co.egen.somch.opd.entity.QPrescriptionChiefComplaint;
import co.egen.somch.opd.entity.QPrescriptionChronicDisease;
import co.egen.somch.opd.entity.QPrescriptionDentalFinding;
import co.egen.somch.opd.entity.QPrescriptionDentalTreatmentPlan;
import co.egen.somch.opd.entity.QPrescriptionDiagnosis;
import co.egen.somch.opd.entity.QPrescriptionEye;
import co.egen.somch.opd.entity.QPrescriptionFileUpload;
import co.egen.somch.opd.entity.QPrescriptionInvestigation;
import co.egen.somch.opd.entity.QPrescriptionMedicalHistory;
import co.egen.somch.opd.entity.QPrescriptionPastHistory;
import co.egen.somch.opd.entity.QPrescriptionProcedure;
import co.egen.somch.opd.entity.QPrescriptionTherapy;
import co.egen.somch.opd.entity.QPrescriptionTreatment;
import co.egen.somch.opd.entity.QPrescriptionVital;
import co.egen.somch.opd.repository.*;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PrescriptionCompositionServiceForAdmission {

  private final PrescriptionRepository prescriptionRepository;
  private final EntityManager entityManager;
  private final PrescriptionVitalRepository prescriptionVitalRepository;
  private final PrescriptionChiefComplaintRepository prescriptionChiefComplaintRepository;
  private final PrescriptionChronicDiseaseRepository prescriptionChronicDiseaseRepository;
  private final PrescriptionDiagnosisRepository prescriptionDiagnosisRepository;
  private final PrescriptionAllergyRepository prescriptionAllergyRepository;
  private final PrescriptionAdviceRepository prescriptionAdviceRepository;
  private final PrescriptionInvestigationRepository prescriptionInvestigationRepository;
  private final PrescriptionPastHistoryRepository prescriptionPastHistoryRepository;
  private final PrescriptionProcedureRepository prescriptionProcedureRepository;
  private final PrescriptionDentalTreatmentPlanRepository prescriptionDentalTreatmentPlanRepository;
  private final PrescriptionDentalFindingRepository prescriptionDentalFindingRepository;
  private final PrescriptionTreatmentRepository prescriptionTreatmentRepository;
  private final PrescriptionFileUploadRepository prescriptionFileUploadRepository;
  private final PrescriptionTherapyRepository prescriptionTherapyRepository;
  private final PrescriptionMedicalHistoryRepository prescriptionMedicalHistoryRepository;
  private final PrescriptionEyeRepository prescriptionEyeRepository;

  @Transactional
  public PrescriptionDto updatePrescriptionWithCompositionListForAdmissionInfo(
    PatientAdmissionInfoDto patientAdmissionInfoDto) {
    final QPrescription qPrescription = QPrescription.prescription;
    final JPAQuery<Prescription> prescriptionJPAQuery = new JPAQuery<>(entityManager);
    var prescriptionFromDb = prescriptionJPAQuery.from(qPrescription)
      .where(qPrescription.id.eq(patientAdmissionInfoDto.getPrescriptionId()))
      .fetchFirst();
    if (Objects.isNull(prescriptionFromDb)) {
      throw new UserInformException("Prescription not found");
    }
    prescriptionFromDb.setAdmissionId(patientAdmissionInfoDto.getId());
    prescriptionFromDb.setAdmissionNcId(patientAdmissionInfoDto.getAdmissionNcId());
    prescriptionRepository.save(prescriptionFromDb);

    // vital
    final QPrescriptionVital qPrescriptionVital = QPrescriptionVital.prescriptionVital;
    var prescriptionVitalList = new JPAQuery<PrescriptionVital>(entityManager).from(qPrescriptionVital)
      .where(qPrescriptionVital.prescriptionId.eq(patientAdmissionInfoDto.getPrescriptionId()))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionVitalList)) {
      var prescriptionVitalListForSave = prescriptionVitalList.stream().map(e -> {
        e.setAdmissionId(patientAdmissionInfoDto.getId());
        e.setAdmissionNcId(patientAdmissionInfoDto.getAdmissionNcId());
        return e;
      }).collect(Collectors.toList());
      prescriptionVitalRepository.saveAll(prescriptionVitalListForSave);
    }

    // chief complain
    final QPrescriptionChiefComplaint qPrescriptionChiefComplaint = QPrescriptionChiefComplaint.prescriptionChiefComplaint;
    final JPAQuery<PrescriptionChiefComplaint> prescriptionChiefComplaintJPAQuery = new JPAQuery<>(entityManager);
    var prescriptionChiefComplaintList = prescriptionChiefComplaintJPAQuery.from(qPrescriptionChiefComplaint)
      .where(qPrescriptionChiefComplaint.prescriptionId.eq(patientAdmissionInfoDto.getPrescriptionId()))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionChiefComplaintList)) {
      var prescriptionChiefComplaintListForSave = prescriptionChiefComplaintList.stream().map(e -> {
        e.setAdmissionId(patientAdmissionInfoDto.getId());
        e.setAdmissionNcId(patientAdmissionInfoDto.getAdmissionNcId());
        return e;
      }).collect(Collectors.toList());
      prescriptionChiefComplaintRepository.saveAll(prescriptionChiefComplaintListForSave);
    }

    // chronic disease
    final QPrescriptionChronicDisease qPrescriptionChronicDisease = QPrescriptionChronicDisease.prescriptionChronicDisease;
    final JPAQuery<PrescriptionChronicDisease> prescriptionChronicDiseaseJPAQuery = new JPAQuery<>(entityManager);
    var prescriptionChronicDiseaseList = prescriptionChronicDiseaseJPAQuery.from(qPrescriptionChronicDisease)
      .where(qPrescriptionChronicDisease.prescriptionId.eq(patientAdmissionInfoDto.getPrescriptionId()))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionChronicDiseaseList)) {
      var prescriptionChronicDiseaseListForSave = prescriptionChronicDiseaseList.stream().map(e -> {
        e.setAdmissionId(patientAdmissionInfoDto.getId());
        e.setAdmissionNcId(patientAdmissionInfoDto.getAdmissionNcId());
        return e;
      }).collect(Collectors.toList());
      prescriptionChronicDiseaseRepository.saveAll(prescriptionChronicDiseaseListForSave);
    }

    // diagnosis
    final QPrescriptionDiagnosis qPrescriptionDiagnosis = QPrescriptionDiagnosis.prescriptionDiagnosis;
    final JPAQuery<PrescriptionDiagnosis> prescriptionDiagnosisJPAQuery = new JPAQuery<>(entityManager);
    var prescriptionDiagnosisList = prescriptionDiagnosisJPAQuery.from(qPrescriptionDiagnosis)
      .where(qPrescriptionDiagnosis.prescriptionId.eq(patientAdmissionInfoDto.getPrescriptionId()))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionDiagnosisList)) {
      var prescriptionDiagnosisListForSave = prescriptionDiagnosisList.stream().map(e -> {
        e.setAdmissionId(patientAdmissionInfoDto.getId());
        e.setAdmissionNcId(patientAdmissionInfoDto.getAdmissionNcId());
        return e;
      }).collect(Collectors.toList());
      prescriptionDiagnosisRepository.saveAll(prescriptionDiagnosisListForSave);
    }

    // allergy
    final QPrescriptionAllergy qPrescriptionAllergy = QPrescriptionAllergy.prescriptionAllergy;
    final JPAQuery<PrescriptionAllergy> prescriptionAllergyJPAQuery = new JPAQuery<>(entityManager);
    var prescriptionAllergyList = prescriptionAllergyJPAQuery.from(qPrescriptionAllergy)
      .where(qPrescriptionAllergy.prescriptionId.eq(patientAdmissionInfoDto.getPrescriptionId()))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionAllergyList)) {
      var prescriptionAllergyListForSave = prescriptionAllergyList.stream().map(e -> {
        e.setAdmissionId(patientAdmissionInfoDto.getId());
        e.setAdmissionNcId(patientAdmissionInfoDto.getAdmissionNcId());
        return e;
      }).collect(Collectors.toList());
      prescriptionAllergyRepository.saveAll(prescriptionAllergyListForSave);
    }

    // advice
    final QPrescriptionAdvice qPrescriptionAdvice = QPrescriptionAdvice.prescriptionAdvice;
    final JPAQuery<PrescriptionAdvice> prescriptionAdviceJPAQuery = new JPAQuery<>(entityManager);
    var prescriptionAdviceList = prescriptionAdviceJPAQuery.from(qPrescriptionAdvice)
      .where(qPrescriptionAdvice.prescriptionId.eq(patientAdmissionInfoDto.getPrescriptionId()))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionAdviceList)) {
      var prescriptionAdviceListForSave = prescriptionAdviceList.stream().map(e -> {
        e.setAdmissionId(patientAdmissionInfoDto.getId());
        e.setAdmissionNcId(patientAdmissionInfoDto.getAdmissionNcId());
        return e;
      }).collect(Collectors.toList());
      prescriptionAdviceRepository.saveAll(prescriptionAdviceListForSave);
    }

    // Investigation
    final QPrescriptionInvestigation qPrescriptionInvestigation = QPrescriptionInvestigation.prescriptionInvestigation;
    final JPAQuery<PrescriptionInvestigation> prescriptionInvestigationJPAQuery = new JPAQuery<>(entityManager);
    var prescriptionInvestigationList = prescriptionInvestigationJPAQuery.from(qPrescriptionInvestigation)
      .where(qPrescriptionInvestigation.prescriptionId.eq(patientAdmissionInfoDto.getPrescriptionId()))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionInvestigationList)) {
      var prescriptionInvestigationListForSave = prescriptionInvestigationList.stream().map(e -> {
        e.setAdmissionId(patientAdmissionInfoDto.getId());
        e.setAdmissionNcId(patientAdmissionInfoDto.getAdmissionNcId());
        return e;
      }).collect(Collectors.toList());
      prescriptionInvestigationRepository.saveAll(prescriptionInvestigationListForSave);
    }

    // past history
    final QPrescriptionPastHistory qPrescriptionPastHistory = QPrescriptionPastHistory.prescriptionPastHistory;
    final JPAQuery<PrescriptionPastHistory> prescriptionPastHistoryJPAQuery = new JPAQuery<>(entityManager);

    var prescriptionPastHistoryList = prescriptionPastHistoryJPAQuery.from(qPrescriptionPastHistory)
      .where(qPrescriptionPastHistory.prescriptionId.eq(patientAdmissionInfoDto.getPrescriptionId()))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionPastHistoryList)) {
      var prescriptionPastHistoryListForSave = prescriptionPastHistoryList.stream().map(e -> {
        e.setAdmissionId(patientAdmissionInfoDto.getId());
        e.setAdmissionNcId(patientAdmissionInfoDto.getAdmissionNcId());
        return e;
      }).collect(Collectors.toList());
      prescriptionPastHistoryRepository.saveAll(prescriptionPastHistoryListForSave);
    }

    // procedure
    final QPrescriptionProcedure qPrescriptionProcedure = QPrescriptionProcedure.prescriptionProcedure;
    final JPAQuery<PrescriptionProcedure> prescriptionProcedureJPAQuery = new JPAQuery<>(entityManager);

    var prescriptionProcedureList = prescriptionProcedureJPAQuery.from(qPrescriptionProcedure)
      .where(qPrescriptionProcedure.prescriptionId.eq(patientAdmissionInfoDto.getPrescriptionId()))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionProcedureList)) {
      var prescriptionProcedureListForSave = prescriptionProcedureList.stream().map(e -> {
        e.setAdmissionId(patientAdmissionInfoDto.getId());
        e.setAdmissionNcId(patientAdmissionInfoDto.getAdmissionNcId());
        return e;
      }).collect(Collectors.toList());
      prescriptionProcedureRepository.saveAll(prescriptionProcedureListForSave);
    }

    // Dental treatment plan
    final QPrescriptionDentalTreatmentPlan qPrescriptionDentalTreatmentPlan = QPrescriptionDentalTreatmentPlan.prescriptionDentalTreatmentPlan;
    final JPAQuery<PrescriptionDentalTreatmentPlan> prescriptionDentalTreatmentPlanJPAQuery = new JPAQuery<>(entityManager);

    var prescriptionDentalTreatmentPlanList = prescriptionDentalTreatmentPlanJPAQuery.from(qPrescriptionDentalTreatmentPlan)
      .where(qPrescriptionDentalTreatmentPlan.prescriptionId.eq(patientAdmissionInfoDto.getPrescriptionId()))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionDentalTreatmentPlanList)) {
      var prescriptionDentalTreatmentPlanListForSave = prescriptionDentalTreatmentPlanList.stream().map(e -> {
        e.setAdmissionId(patientAdmissionInfoDto.getId());
        e.setAdmissionNcId(patientAdmissionInfoDto.getAdmissionNcId());
        return e;
      }).collect(Collectors.toList());
      prescriptionDentalTreatmentPlanRepository.saveAll(prescriptionDentalTreatmentPlanListForSave);
    }

    // Dental Finding
    final QPrescriptionDentalFinding qPrescriptionDentalFinding = QPrescriptionDentalFinding.prescriptionDentalFinding;
    final JPAQuery<PrescriptionDentalFinding> prescriptionDentalFindingJPAQuery = new JPAQuery<>(entityManager);

    var prescriptionDentalFindingList = prescriptionDentalFindingJPAQuery.from(qPrescriptionDentalFinding)
      .where(qPrescriptionDentalFinding.prescriptionId.eq(patientAdmissionInfoDto.getPrescriptionId()))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionDentalFindingList)) {
      var prescriptionDentalFindingListForSave = prescriptionDentalFindingList.stream().map(e -> {
        e.setAdmissionId(patientAdmissionInfoDto.getId());
        e.setAdmissionNcId(patientAdmissionInfoDto.getAdmissionNcId());
        return e;
      }).collect(Collectors.toList());
      prescriptionDentalFindingRepository.saveAll(prescriptionDentalFindingListForSave);
    }

    // Treatment
    final QPrescriptionTreatment qPrescriptionTreatment = QPrescriptionTreatment.prescriptionTreatment;
    final JPAQuery<PrescriptionTreatment> prescriptionTreatmentJPAQuery = new JPAQuery<>(entityManager);

    var prescriptionTreatmentList = prescriptionTreatmentJPAQuery.from(qPrescriptionTreatment)
      .where(qPrescriptionTreatment.prescriptionId.eq(patientAdmissionInfoDto.getPrescriptionId()))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionTreatmentList)) {
      var prescriptionTreatmentListForSave = prescriptionTreatmentList.stream().map(e -> {
        e.setAdmissionId(patientAdmissionInfoDto.getId());
        e.setAdmissionNcId(patientAdmissionInfoDto.getAdmissionNcId());
        return e;
      }).collect(Collectors.toList());
      prescriptionTreatmentRepository.saveAll(prescriptionTreatmentListForSave);
    }

    // file
    final QPrescriptionFileUpload qPrescriptionFileUpload = QPrescriptionFileUpload.prescriptionFileUpload;
    final JPAQuery<PrescriptionFileUpload> prescriptionFileUploadJPAQuery = new JPAQuery<>(entityManager);

    var prescriptionFileUploadList = prescriptionFileUploadJPAQuery.from(qPrescriptionFileUpload)
      .where(qPrescriptionFileUpload.prescriptionId.eq(patientAdmissionInfoDto.getPrescriptionId()))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionFileUploadList)) {
      var prescriptionFileUploadListForSave = prescriptionFileUploadList.stream().map(e -> {
        e.setAdmissionId(patientAdmissionInfoDto.getId());
        e.setAdmissionNcId(patientAdmissionInfoDto.getAdmissionNcId());
        return e;
      }).collect(Collectors.toList());
      prescriptionFileUploadRepository.saveAll(prescriptionFileUploadListForSave);
    }

    // therapy
    final QPrescriptionTherapy qPrescriptionTherapy = QPrescriptionTherapy.prescriptionTherapy;
    final JPAQuery<PrescriptionTherapy> prescriptionTherapyJPAQuery = new JPAQuery<>(entityManager);

    var prescriptionTherapyList = prescriptionTherapyJPAQuery.from(qPrescriptionTherapy)
      .where(qPrescriptionTherapy.prescriptionId.eq(patientAdmissionInfoDto.getPrescriptionId()))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionTherapyList)) {
      var prescriptionTherapyListForSave = prescriptionTherapyList.stream().map(e -> {
        e.setAdmissionId(patientAdmissionInfoDto.getId());
        e.setAdmissionNcId(patientAdmissionInfoDto.getAdmissionNcId());
        return e;
      }).collect(Collectors.toList());
      prescriptionTherapyRepository.saveAll(prescriptionTherapyListForSave);
    }

    // Medical History
    final QPrescriptionMedicalHistory qPrescriptionMedicalHistory = QPrescriptionMedicalHistory.prescriptionMedicalHistory;
    final JPAQuery<PrescriptionMedicalHistory> prescriptionMedicalHistoryJPAQuery = new JPAQuery<>(entityManager);

    var prescriptionMedicalHistoryList = prescriptionMedicalHistoryJPAQuery.from(qPrescriptionMedicalHistory)
      .where(qPrescriptionMedicalHistory.prescriptionId.eq(patientAdmissionInfoDto.getPrescriptionId()))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionMedicalHistoryList)) {
      var prescriptionMedicalHistoryListForSave = prescriptionMedicalHistoryList.stream().map(e -> {
        e.setAdmissionId(patientAdmissionInfoDto.getId());
        e.setAdmissionNcId(patientAdmissionInfoDto.getAdmissionNcId());
        return e;
      }).collect(Collectors.toList());
      prescriptionMedicalHistoryRepository.saveAll(prescriptionMedicalHistoryListForSave);
    }

    // Eye
    final QPrescriptionEye qPrescriptionEye = QPrescriptionEye.prescriptionEye;
    final JPAQuery<PrescriptionEye> prescriptionEyeJPAQuery = new JPAQuery<>(entityManager);

    var prescriptionEye = prescriptionEyeJPAQuery.from(qPrescriptionEye)
      .where(qPrescriptionEye.prescriptionId.eq(patientAdmissionInfoDto.getPrescriptionId()))
      .fetchFirst();
    if (Objects.nonNull(prescriptionEye)) {
      prescriptionEye.setAdmissionId(patientAdmissionInfoDto.getId());
      prescriptionEye.setAdmissionNcId(patientAdmissionInfoDto.getAdmissionNcId());
      prescriptionEyeRepository.save(prescriptionEye);
    }
    return new PrescriptionDto();
  }

}
