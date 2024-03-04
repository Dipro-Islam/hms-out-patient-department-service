package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.AppointmentDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.dto.opd_service.request_dto.PrescriptionSearchDto;
import co.egen.somch.common.enums.opd_service.PrescriptionType;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.common.utill.StringUtil;
import co.egen.somch.common.utill.TransformUtil;
import co.egen.somch.opd.controller.request_dto.PrescriptionTherapySearchDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionWithTreatmentSearchDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionAdvice;
import co.egen.somch.opd.entity.QPrescriptionAllergy;
import co.egen.somch.opd.entity.QPrescriptionChiefComplaint;
import co.egen.somch.opd.entity.QPrescriptionChronicDisease;
import co.egen.somch.opd.entity.QPrescriptionDentalFinding;
import co.egen.somch.opd.entity.QPrescriptionDentalFindingDetail;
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
import co.egen.somch.opd.proxy.clinical_service.support.ClinicalSupport;
import co.egen.somch.opd.proxy.pharmacy_service.support.PharmacySupport;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.repository.*;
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
import static co.egen.somch.common.utill.TransformUtil.copyProp;
import static co.egen.somch.opd.service.predicate.PrescriptionPredicateService.getPrescriptionPredicate;
import static co.egen.somch.opd.service.transform.PrescriptionTransform.*;

@Service
@RequiredArgsConstructor
public class PrescriptionServiceForContinuePrescription {

  public static final String HOSPITAL_ID = "01";
  private final AppointmentService appointmentService;
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final PrescriptionRepository prescriptionRepository;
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
  private final PrescriptionDentalFindingDetailRepository prescriptionDentalFindingDetailRepository;
  private final PrescriptionTreatmentRepository prescriptionTreatmentRepository;
  private final PrescriptionFileUploadRepository prescriptionFileUploadRepository;
  private final PrescriptionTherapyRepository prescriptionTherapyRepository;
  private final PrescriptionMedicalHistoryRepository prescriptionMedicalHistoryRepository;
  private final PrescriptionEyeRepository prescriptionEyeRepository;
  private final CurrentEmployeeProvider currentEmployeeProvider;

  @org.springframework.transaction.annotation.Transactional
  public PrescriptionDto continuePrescription(String previousPrescriptionId) {
    final QPrescription qPrescription = QPrescription.prescription;
    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);
    var prescriptionFromDb = query.from(qPrescription)
      .where(qPrescription.id.eq(previousPrescriptionId))
      .fetchFirst();
    if (Objects.isNull(prescriptionFromDb)) {
      throw new UserInformException("Prescription not found!");
    }
    Prescription prescriptionForSave = copyProp(prescriptionFromDb, Prescription.class);
    prescriptionForSave.setId(null);
    prescriptionForSave.setPrescriptionNcId(generateNcId("P"));
    prescriptionForSave.setPrescriptionDate(LocalDateTime.now());
    prescriptionForSave.setPrescribedById(currentEmployeeProvider.getCurrentEmployee().getId());
    prescriptionForSave.setPrescribedByName(currentEmployeeProvider.getCurrentEmployee().getFullName());
    prescriptionForSave.setPrescriptionVitalList(List.of());
    prescriptionForSave.setPrescriptionChiefComplaintList(List.of());
    prescriptionForSave.setPrescriptionChronicDiseaseList(List.of());
    prescriptionForSave.setPrescriptionDiagnosisList(List.of());
    prescriptionForSave.setPrescriptionAllergyList(List.of());
    prescriptionForSave.setPrescriptionAdviceList(List.of());
    prescriptionForSave.setPrescriptionEye(null);
    prescriptionForSave.setPrescriptionInvestigationList(List.of());
    prescriptionForSave.setPrescriptionPastHistoryList(List.of());
    prescriptionForSave.setPrescriptionProcedureList(List.of());
    prescriptionForSave.setPrescriptionDentalTreatmentPlanList(List.of());
    prescriptionForSave.setPrescriptionDentalFindingList(List.of());
    prescriptionForSave.setPrescriptionTreatmentList(List.of());
    prescriptionForSave.setPrescriptionFileUpload(List.of());
    prescriptionForSave.setPrescriptionTherapyList(List.of());
    prescriptionForSave.setPrescriptionMedicalHistoryList(List.of());
    Prescription prescriptionSaved = prescriptionRepository.save(prescriptionForSave);
    saveComposition(prescriptionSaved, previousPrescriptionId);
    return copyProp(prescriptionSaved, PrescriptionDto.class);
  }

  @org.springframework.transaction.annotation.Transactional
  public void saveComposition(Prescription prescriptionSaved, String previousPrescriptionId) {
    //vital
    final QPrescriptionVital qPrescriptionVital = QPrescriptionVital.prescriptionVital;
    final JPAQuery<PrescriptionVital> queryForVital = new JPAQuery<>(entityManager);
    var prescriptionVitalListFromDb = queryForVital.from(qPrescriptionVital)
      .where(qPrescriptionVital.prescriptionId.eq(previousPrescriptionId))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionVitalListFromDb)) {
      List<PrescriptionVital> prescriptionVitalListForSave = prescriptionVitalListFromDb.stream().map(vital -> {
        PrescriptionVital pv = copyProp(vital, PrescriptionVital.class);
        pv.setId(null);
        pv.setPrescription(new Prescription(prescriptionSaved.getId()));
        pv.setPrescriptionNcId(prescriptionSaved.getPrescriptionNcId());
        return pv;
      }).collect(Collectors.toList());
      prescriptionVitalRepository.saveAll(prescriptionVitalListForSave);
    }

    // chief complaint
    final QPrescriptionChiefComplaint qPrescriptionChiefComplaint = QPrescriptionChiefComplaint.prescriptionChiefComplaint;
    final JPAQuery<PrescriptionChiefComplaint> queryForChiefComplaint = new JPAQuery<>(entityManager);
    var prescriptionChiefComplaintListFromDb = queryForChiefComplaint.from(qPrescriptionChiefComplaint)
      .where(qPrescriptionChiefComplaint.prescriptionId.eq(previousPrescriptionId))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionChiefComplaintListFromDb)) {
      List<PrescriptionChiefComplaint> prescriptionVitalListForSave = prescriptionChiefComplaintListFromDb.stream().map(chief -> {
        PrescriptionChiefComplaint pcc = copyProp(chief, PrescriptionChiefComplaint.class);
        pcc.setId(null);
        pcc.setPrescription(new Prescription(prescriptionSaved.getId()));
        pcc.setPrescriptionNcId(prescriptionSaved.getPrescriptionNcId());
        return pcc;
      }).collect(Collectors.toList());
      prescriptionChiefComplaintRepository.saveAll(prescriptionVitalListForSave);
    }

    // chronic Disease
    final QPrescriptionChronicDisease qPrescriptionChronicDisease = QPrescriptionChronicDisease.prescriptionChronicDisease;
    final JPAQuery<PrescriptionChronicDisease> queryForChronicDisease = new JPAQuery<>(entityManager);
    var prescriptionChronicDiseaseListFromDb = queryForChronicDisease.from(qPrescriptionChronicDisease)
      .where(qPrescriptionChronicDisease.prescriptionId.eq(previousPrescriptionId))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionChronicDiseaseListFromDb)) {
      List<PrescriptionChronicDisease> prescriptionChronicDiseaseListForSave = prescriptionChronicDiseaseListFromDb.stream().map(chronic -> {
        PrescriptionChronicDisease pcd = copyProp(chronic, PrescriptionChronicDisease.class);
        pcd.setId(null);
        pcd.setPrescription(new Prescription(prescriptionSaved.getId()));
        pcd.setPrescriptionNcId(prescriptionSaved.getPrescriptionNcId());
        return pcd;
      }).collect(Collectors.toList());
      prescriptionChronicDiseaseRepository.saveAll(prescriptionChronicDiseaseListForSave);
    }

    // Diagnosis
    final QPrescriptionDiagnosis qPrescriptionDiagnosis = QPrescriptionDiagnosis.prescriptionDiagnosis;
    final JPAQuery<PrescriptionDiagnosis> queryForDiagnosis = new JPAQuery<>(entityManager);
    var prescriptionDiagnosisListFromDb = queryForDiagnosis.from(qPrescriptionDiagnosis)
      .where(qPrescriptionDiagnosis.prescriptionId.eq(previousPrescriptionId))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionDiagnosisListFromDb)) {
      List<PrescriptionDiagnosis> prescriptionDiagnosisListForSave = prescriptionDiagnosisListFromDb.stream().map(diagnosis -> {
        PrescriptionDiagnosis pd = copyProp(diagnosis, PrescriptionDiagnosis.class);
        pd.setId(null);
        pd.setPrescription(new Prescription(prescriptionSaved.getId()));
        pd.setPrescriptionNcId(prescriptionSaved.getPrescriptionNcId());
        return pd;
      }).collect(Collectors.toList());
      prescriptionDiagnosisRepository.saveAll(prescriptionDiagnosisListForSave);
    }

    // Allergy
    final QPrescriptionAllergy qPrescriptionAllergy = QPrescriptionAllergy.prescriptionAllergy;
    final JPAQuery<PrescriptionAllergy> queryForAllergy = new JPAQuery<>(entityManager);
    var prescriptionAllergyListFromDb = queryForAllergy.from(qPrescriptionAllergy)
      .where(qPrescriptionAllergy.prescriptionId.eq(previousPrescriptionId))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionAllergyListFromDb)) {
      List<PrescriptionAllergy> prescriptionAllergyListForSave = prescriptionAllergyListFromDb.stream().map(allergy -> {
        PrescriptionAllergy pa = copyProp(allergy, PrescriptionAllergy.class);
        pa.setId(null);
        pa.setPrescription(new Prescription(prescriptionSaved.getId()));
        pa.setPrescriptionNcId(prescriptionSaved.getPrescriptionNcId());
        return pa;
      }).collect(Collectors.toList());
      prescriptionAllergyRepository.saveAll(prescriptionAllergyListForSave);
    }

    // Advice
    final QPrescriptionAdvice qPrescriptionAdvice = QPrescriptionAdvice.prescriptionAdvice;
    final JPAQuery<PrescriptionAdvice> queryForAdvice = new JPAQuery<>(entityManager);
    var prescriptionAdviceListFromDb = queryForAdvice.from(qPrescriptionAdvice)
      .where(qPrescriptionAdvice.prescriptionId.eq(previousPrescriptionId))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionAdviceListFromDb)) {
      List<PrescriptionAdvice> prescriptionAdviceListForSave = prescriptionAdviceListFromDb.stream().map(advice -> {
        PrescriptionAdvice pa = copyProp(advice, PrescriptionAdvice.class);
        pa.setId(null);
        pa.setPrescription(new Prescription(prescriptionSaved.getId()));
        pa.setPrescriptionNcId(prescriptionSaved.getPrescriptionNcId());
        return pa;
      }).collect(Collectors.toList());
      prescriptionAdviceRepository.saveAll(prescriptionAdviceListForSave);
    }

    // Eye
    final QPrescriptionEye qPrescriptionEye = QPrescriptionEye.prescriptionEye;
    final JPAQuery<PrescriptionEye> queryForEye = new JPAQuery<>(entityManager);
    var prescriptionEyeListFromDb = queryForEye.from(qPrescriptionEye)
      .where(qPrescriptionEye.prescriptionId.eq(previousPrescriptionId))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionEyeListFromDb)) {
      List<PrescriptionEye> prescriptionEyeListForSave = prescriptionEyeListFromDb.stream().map(eye -> {
        PrescriptionEye pe = copyProp(eye, PrescriptionEye.class);
        pe.setId(null);
        pe.setPrescription(new Prescription(prescriptionSaved.getId()));
        pe.setPrescriptionNcId(prescriptionSaved.getPrescriptionNcId());
        return pe;
      }).collect(Collectors.toList());
      prescriptionEyeRepository.saveAll(prescriptionEyeListForSave);
    }

    // Investigation
    final QPrescriptionInvestigation qPrescriptionInvestigation = QPrescriptionInvestigation.prescriptionInvestigation;
    final JPAQuery<PrescriptionInvestigation> queryForInvestigation = new JPAQuery<>(entityManager);
    var prescriptionInvestigationListFromDb = queryForInvestigation.from(qPrescriptionInvestigation)
      .where(qPrescriptionInvestigation.prescriptionId.eq(previousPrescriptionId))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionInvestigationListFromDb)) {
      List<PrescriptionInvestigation> prescriptionInvestigationListForSave = prescriptionInvestigationListFromDb.stream().map(investigation -> {
        PrescriptionInvestigation pi = copyProp(investigation, PrescriptionInvestigation.class);
        pi.setId(null);
        pi.setPrescription(new Prescription(prescriptionSaved.getId()));
        pi.setPrescriptionNcId(prescriptionSaved.getPrescriptionNcId());
        return pi;
      }).collect(Collectors.toList());
      prescriptionInvestigationRepository.saveAll(prescriptionInvestigationListForSave);
    }

    // Past History
    final QPrescriptionPastHistory qPrescriptionPastHistory = QPrescriptionPastHistory.prescriptionPastHistory;
    final JPAQuery<PrescriptionPastHistory> queryForPastHistory = new JPAQuery<>(entityManager);
    var prescriptionPastHistoryListFromDb = queryForPastHistory.from(qPrescriptionPastHistory)
      .where(qPrescriptionPastHistory.prescriptionId.eq(previousPrescriptionId))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionPastHistoryListFromDb)) {
      List<PrescriptionPastHistory> prescriptionPastHistoryListForSave = prescriptionPastHistoryListFromDb.stream().map(pastHistory -> {
        PrescriptionPastHistory ph = copyProp(pastHistory, PrescriptionPastHistory.class);
        ph.setId(null);
        ph.setPrescription(new Prescription(prescriptionSaved.getId()));
        ph.setPrescriptionNcId(prescriptionSaved.getPrescriptionNcId());
        return ph;
      }).collect(Collectors.toList());
      prescriptionPastHistoryRepository.saveAll(prescriptionPastHistoryListForSave);
    }

    // Procedure
    final QPrescriptionProcedure qPrescriptionProcedure = QPrescriptionProcedure.prescriptionProcedure;
    final JPAQuery<PrescriptionProcedure> queryForProcedure = new JPAQuery<>(entityManager);
    var prescriptionProcedureListFromDb = queryForProcedure.from(qPrescriptionProcedure)
      .where(qPrescriptionProcedure.prescriptionId.eq(previousPrescriptionId))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionProcedureListFromDb)) {
      List<PrescriptionProcedure> prescriptionProcedureListForSave = prescriptionProcedureListFromDb.stream().map(procedure -> {
        PrescriptionProcedure pp = copyProp(procedure, PrescriptionProcedure.class);
        pp.setId(null);
        pp.setPrescription(new Prescription(prescriptionSaved.getId()));
        pp.setPrescriptionNcId(prescriptionSaved.getPrescriptionNcId());
        return pp;
      }).collect(Collectors.toList());
      prescriptionProcedureRepository.saveAll(prescriptionProcedureListForSave);
    }

    // DentalTreatmentPlan
    final QPrescriptionDentalTreatmentPlan qPrescriptionDentalTreatmentPlan = QPrescriptionDentalTreatmentPlan.prescriptionDentalTreatmentPlan;
    final JPAQuery<PrescriptionDentalTreatmentPlan> queryForDentalTreatmentPlan = new JPAQuery<>(entityManager);
    var prescriptionDentalTreatmentPlanListFromDb = queryForDentalTreatmentPlan.from(
        qPrescriptionDentalTreatmentPlan).where(qPrescriptionDentalTreatmentPlan.prescriptionId.eq(previousPrescriptionId))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionDentalTreatmentPlanListFromDb)) {
      List<PrescriptionDentalTreatmentPlan> prescriptionDentalTreatmentPlanListForSave =
        prescriptionDentalTreatmentPlanListFromDb.stream().map(dentalTreatmentPlan -> {
          PrescriptionDentalTreatmentPlan pdtp = copyProp(dentalTreatmentPlan, PrescriptionDentalTreatmentPlan.class);
          pdtp.setId(null);
          pdtp.setPrescription(new Prescription(prescriptionSaved.getId()));
          pdtp.setPrescriptionNcId(prescriptionSaved.getPrescriptionNcId());
          return pdtp;
        }).collect(Collectors.toList());
      prescriptionDentalTreatmentPlanRepository.saveAll(prescriptionDentalTreatmentPlanListForSave);
    }

    // DentalFindingList
    final QPrescriptionDentalFinding qPrescriptionDentalFinding = QPrescriptionDentalFinding.prescriptionDentalFinding;
    final JPAQuery<PrescriptionDentalFinding> queryForDentalFinding = new JPAQuery<>(entityManager);
    List<PrescriptionDentalFinding> prescriptionDentalFindingListFromDb = queryForDentalFinding.from(
        qPrescriptionDentalFinding).where(qPrescriptionDentalFinding.prescriptionId.eq(previousPrescriptionId))
      .fetch();

     List<PrescriptionDentalFinding> prescriptionDentalFindingListSaved = new ArrayList<>();
    if (!CollectionUtils.isEmpty(prescriptionDentalFindingListFromDb)) {
      List<PrescriptionDentalFinding> prescriptionDentalFindingDetailListForSave =
        prescriptionDentalFindingListFromDb.stream().map(dentalFinding -> {
          PrescriptionDentalFinding pdf = copyProp(dentalFinding, PrescriptionDentalFinding.class);
          pdf.setId(null);
          pdf.setPrescription(new Prescription(prescriptionSaved.getId()));
          pdf.setPrescriptionNcId(prescriptionSaved.getPrescriptionNcId());
          return pdf;
        }).collect(Collectors.toList());
      prescriptionDentalFindingListSaved = prescriptionDentalFindingRepository.saveAll(prescriptionDentalFindingDetailListForSave);
    }

    final QPrescriptionDentalFindingDetail qPrescriptionDentalFindingDetail = QPrescriptionDentalFindingDetail.prescriptionDentalFindingDetail;
    final JPAQuery<PrescriptionDentalFindingDetail> queryForPrescriptionDentalFindingDetail = new JPAQuery<>(entityManager);
    List<PrescriptionDentalFindingDetail> prescriptionDentalFindingDetailListFromDb = queryForPrescriptionDentalFindingDetail.from(
        qPrescriptionDentalFindingDetail).where(qPrescriptionDentalFindingDetail.prescriptionDentalFinding.in(prescriptionDentalFindingListFromDb))
      .fetch();

    if (!CollectionUtils.isEmpty(prescriptionDentalFindingDetailListFromDb)) {
      List<PrescriptionDentalFinding> finalPrescriptionDentalFindingListSaved = prescriptionDentalFindingListSaved;
      List<PrescriptionDentalFindingDetail> prescriptionDentalFindingDetailListForSave =
        prescriptionDentalFindingDetailListFromDb.stream().map(dentalFindingDetail -> {
          PrescriptionDentalFindingDetail pdfd = copyProp(dentalFindingDetail, PrescriptionDentalFindingDetail.class);
          pdfd.setId(null);
          for(int i = 0; i < prescriptionDentalFindingListFromDb.size();i++){
            if(Objects.equals(prescriptionDentalFindingListFromDb.get(i).getId(), dentalFindingDetail.getPrescriptionDentalFindingId())){
              pdfd.setPrescriptionDentalFinding(new PrescriptionDentalFinding(finalPrescriptionDentalFindingListSaved.get(i).getId()));
            }
          }
          return pdfd;
        }).collect(Collectors.toList());
       prescriptionDentalFindingDetailRepository.saveAll(prescriptionDentalFindingDetailListForSave);
    }

    // Treatment
    final QPrescriptionTreatment qPrescriptionTreatment = QPrescriptionTreatment.prescriptionTreatment;
    final JPAQuery<PrescriptionTreatment> queryForTreatment = new JPAQuery<>(entityManager);
    var prescriptionTreatmentListFromDb = queryForTreatment.from(qPrescriptionTreatment)
      .where(qPrescriptionTreatment.prescriptionId.eq(previousPrescriptionId))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionTreatmentListFromDb)) {
      List<PrescriptionTreatment> prescriptionTreatmentListForSave = prescriptionTreatmentListFromDb.stream().map(treatment -> {
        PrescriptionTreatment pt = copyProp(treatment, PrescriptionTreatment.class);
        pt.setId(null);
        pt.setPrescription(new Prescription(prescriptionSaved.getId()));
        pt.setPrescriptionNcId(prescriptionSaved.getPrescriptionNcId());
        return pt;
      }).collect(Collectors.toList());
      prescriptionTreatmentRepository.saveAll(prescriptionTreatmentListForSave);
    }

    // FileUpload
    final QPrescriptionFileUpload qPrescriptionFileUpload = QPrescriptionFileUpload.prescriptionFileUpload;
    final JPAQuery<PrescriptionFileUpload> queryForFileUpload = new JPAQuery<>(entityManager);
    var prescriptionFileUploadListFromDb = queryForFileUpload.from(qPrescriptionFileUpload)
      .where(qPrescriptionFileUpload.prescriptionId.eq(previousPrescriptionId))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionFileUploadListFromDb)) {
      List<PrescriptionFileUpload> prescriptionFileUploadListForSave = prescriptionFileUploadListFromDb.stream().map(file -> {
        PrescriptionFileUpload pfu = copyProp(file, PrescriptionFileUpload.class);
        pfu.setId(null);
        pfu.setPrescription(new Prescription(prescriptionSaved.getId()));
        pfu.setPrescriptionNcId(prescriptionSaved.getPrescriptionNcId());
        return pfu;
      }).collect(Collectors.toList());
      prescriptionFileUploadRepository.saveAll(prescriptionFileUploadListForSave);
    }

    // Therapy
    final QPrescriptionTherapy qPrescriptionTherapy = QPrescriptionTherapy.prescriptionTherapy;
    final JPAQuery<PrescriptionTherapy> queryForTherapy = new JPAQuery<>(entityManager);
    var prescriptionTherapyListFromDb = queryForTherapy.from(qPrescriptionTherapy)
      .where(qPrescriptionTherapy.prescriptionId.eq(previousPrescriptionId))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionTherapyListFromDb)) {
      List<PrescriptionTherapy> prescriptionTherapyListForSave = prescriptionTherapyListFromDb.stream().map(therapy -> {
        PrescriptionTherapy pt = copyProp(therapy, PrescriptionTherapy.class);
        pt.setId(null);
        pt.setPrescription(new Prescription(prescriptionSaved.getId()));
        pt.setPrescriptionNcId(prescriptionSaved.getPrescriptionNcId());
        return pt;
      }).collect(Collectors.toList());
      prescriptionTherapyRepository.saveAll(prescriptionTherapyListForSave);
    }
    // MedicalHistory
    final QPrescriptionMedicalHistory qPrescriptionMedicalHistory = QPrescriptionMedicalHistory.prescriptionMedicalHistory;
    final JPAQuery<PrescriptionMedicalHistory> queryForMedicalHistory = new JPAQuery<>(entityManager);
    var prescriptionMedicalHistoryListFromDb = queryForMedicalHistory.from(qPrescriptionMedicalHistory)
      .where(qPrescriptionMedicalHistory.prescriptionId.eq(previousPrescriptionId))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionMedicalHistoryListFromDb)) {
      List<PrescriptionMedicalHistory> prescriptionMedicalHistoryListForSave = prescriptionMedicalHistoryListFromDb.stream().map(medicalHistory -> {
        PrescriptionMedicalHistory pmh = copyProp(medicalHistory, PrescriptionMedicalHistory.class);
        pmh.setId(null);
        pmh.setPrescription(new Prescription(prescriptionSaved.getId()));
        pmh.setPrescriptionNcId(prescriptionSaved.getPrescriptionNcId());
        return pmh;
      }).collect(Collectors.toList());
      prescriptionMedicalHistoryRepository.saveAll(prescriptionMedicalHistoryListForSave);
    }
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

  private String getLastNcId(String prescriptionValue, String prefix) {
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

}
