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
import co.egen.somch.opd.proxy.clinical_service.support.ClinicalSupport;
import co.egen.somch.opd.proxy.pharmacy_service.support.PharmacySupport;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.repository.PrescriptionRepository;
import co.egen.somch.opd.repository.PrescriptionVitalRepository;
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
  private final CurrentEmployeeProvider currentEmployeeProvider;


  private Function<String, InputStream> function = this.getClass()::getResourceAsStream;

  @Transactional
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
    saveVitalComposition(prescriptionSaved, previousPrescriptionId);
    return copyProp(prescriptionSaved, PrescriptionDto.class);
  }


  private void saveVitalComposition(Prescription prescriptionSaved, String previousPrescriptionId) {
    final QPrescriptionVital qPrescriptionVital = QPrescriptionVital.prescriptionVital;
    final JPAQuery<PrescriptionVital> queryForVital = new JPAQuery<>(entityManager);
    var prescriptionVitalListFromDb = queryForVital.from(qPrescriptionVital)
      .where(qPrescriptionVital.prescriptionId.eq(previousPrescriptionId))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionVitalListFromDb)) {
      List<PrescriptionVital> prescriptionVitalListForSave = prescriptionVitalListFromDb.stream().map(vital -> {
        PrescriptionVital pv = copyProp(vital,PrescriptionVital.class);
        pv.setId(null);
        pv.setPrescription(new Prescription(prescriptionSaved.getId()));
        pv.setPrescriptionNcId(prescriptionSaved.getPrescriptionNcId());
        return pv;
      }).collect(Collectors.toList());
      prescriptionVitalRepository.saveAll(prescriptionVitalListForSave);

    }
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
