package co.egen.somch.opd.service;

import co.egen.somch.common.utill.StringUtil;
import co.egen.somch.opd.controller.request_dto.PrescriptionMedicationRequestDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionSearchDto;
import co.egen.somch.opd.dto.PrescriptionDoseDto;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.dto.PrescriptionMedicationDoseDto;
import co.egen.somch.opd.dto.PrescriptionMedicationDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.repository.*;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.enums.PrescriptionSortKey;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.common.Utils.getPageable;
import static co.egen.somch.opd.service.predicate.PrescriptionPredicateService.getPrescriptionPredicate;
import static co.egen.somch.opd.service.transform.PrescriptionTransform.*;

@Service
@AllArgsConstructor
public class PrescriptionService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final PrescriptionRepository prescriptionRepository;
  private final PrescriptionAdviceRepository prescriptionAdviceRepository;
  private final PrescriptionAllergyRepository prescriptionAllergyRepository;
  private final PrescriptionChiefComplaintRepository prescriptionChiefComplaintRepository;
  private final PrescriptionChronicDiseaseRepository prescriptionChronicDiseaseRepository;
  private final PrescriptionDiagnosisRepository prescriptionDiagnosisRepository;
  private final PrescriptionDoseRepository prescriptionDoseRepository;
  private final PrescriptionInvestigationRepository prescriptionInvestigationRepository;
  private final PrescriptionMedicationRepository prescriptionMedicationRepository;
  private final PrescriptionMedicationDoseRepository prescriptionMedicationDoseRepository;
  private final PrescriptionPastHistoryRepository prescriptionPastHistoryRepository;
  private final PrescriptionProcedureRepository prescriptionProcedureRepository;
  private final PrescriptionVitalRepository prescriptionVitalRepository;

  @Transactional
  public PrescriptionDto savePrescription(PrescriptionDto prescriptionDto) {
    Prescription prescription = createPrescription(prescriptionDto);
    createPrescriptionChildren(prescription, prescriptionDto);
    return preparePrescriptionDto(prescription);
  }

  @Transactional
  public PrescriptionDto updatePrescriptionById(String id, PrescriptionDto prescriptionDto) {
    Prescription prescription = entityValidationService.validatePrescription(id);
    mapPrescription(prescription, prescriptionDto);
    return mapPrescriptionDto(prescriptionRepository.save(prescription));
  }

  @Transactional
  public void disablePrescription(String id) {
    Prescription prescription = entityValidationService.validatePrescription(id);
    if (Objects.nonNull(prescription)) {
      prescription.setEnabled(false);
      prescriptionRepository.save(prescription);
    }
  }

  public PrescriptionDto getPrescriptionById(String id) {
    entityValidationService.validatePrescription(id);

    final QPrescription qPrescription = QPrescription.prescription;
    final QAppointment ap = new QAppointment("ap");
    final QPrescription co = new QPrescription("co");
    final QPrescription rf = new QPrescription("rf");
    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);

    var prescription = query.from(qPrescription)
        .leftJoin(qPrescription.appointment, ap)
        .leftJoin(qPrescription.prescriptionContinue, co)
        .leftJoin(qPrescription.referredPrescription, rf)
        .where(qPrescription.enabled.eq(true)
            .and(qPrescription.id.eq(id)))
        .fetchFirst();

//    retrievePrescriptionChildren(id, qPrescription, prescription);

    return preparePrescriptionDto(prescription);
  }

  public Page<PrescriptionDto> searchPrescriptionPage(PrescriptionSearchDto searchDto) {
    Predicate predicate = getPrescriptionPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PrescriptionSortKey.sortKeyMap);

    final QPrescription qPrescription = QPrescription.prescription;
    final QAppointment ap = new QAppointment("ap");
    final QPrescription co = new QPrescription("co");
    final QPrescription rf = new QPrescription("rf");
    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(Prescription.class));
    var prescriptionList = querydsl.applySorting(pageable.getSort(), query)
        .from(qPrescription)
        .leftJoin(qPrescription.appointment, ap)
        .leftJoin(qPrescription.prescriptionContinue, co)
        .leftJoin(qPrescription.referredPrescription, rf)
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();

//    for (Prescription prescription : prescriptionList) {
//      retrievePrescriptionChildren(prescription.getId(), qPrescription, prescription);
//    }

    List<PrescriptionDto> resultList = prescriptionList.stream()
        .map(prescription -> preparePrescriptionDto(prescription))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<PrescriptionDto> searchPrescriptionList(PrescriptionSearchDto searchDto) {
    Predicate predicate = getPrescriptionPredicate(searchDto);

    final QPrescription qPrescription = QPrescription.prescription;
    final QAppointment ap = new QAppointment("ap");
    final QPrescription co = new QPrescription("co");
    final QPrescription rf = new QPrescription("rf");
    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);

    var prescriptionList = query.from(qPrescription)
        .leftJoin(qPrescription.appointment, ap)
        .leftJoin(qPrescription.prescriptionContinue, co)
        .leftJoin(qPrescription.referredPrescription, rf)
        .where(predicate)
        .fetch();

//    for (Prescription prescription : prescriptionList) {
//      retrievePrescriptionChildren(prescription.getId(), qPrescription, prescription);
//    }

    List<PrescriptionDto> resultList = prescriptionList.stream()
        .map(prescription -> preparePrescriptionDto(prescription))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  private String generatePrescriptionNcId() {
    //todo: need to implement with distributed lock
    synchronized (this) {
      LocalDate localDate = LocalDate.now();
      String year = localDate.format(DateTimeFormatter.ofPattern("yy"));
      String month = localDate.format(DateTimeFormatter.ofPattern("MM"));
      String prescriptionValue = "P" + "01" + year + month;
      var prescriptionDb = getFirstPrescriptionByPrescriptionNcId(prescriptionValue);
      String prescriptionIdAuto;
      if (null != prescriptionDb) {
        prescriptionIdAuto = prescriptionValue + StringUtil.joinerStringLastPartIncrement(prescriptionDb.getPrescriptionNcId(), 7, 1);
      } else {
        prescriptionIdAuto = prescriptionValue + StringUtil.intToZeroAddedString(1, 7);
      }
      return prescriptionIdAuto;
    }

  }

  private Prescription getFirstPrescriptionByPrescriptionNcId(String prescriptionValue) {
    synchronized (this) {
      final QPrescription prescription = QPrescription.prescription;
      final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);
      return query.from(prescription)
          .where(prescription.prescriptionNcId.like("%" + prescriptionValue + "%"))
          .orderBy(prescription.prescriptionNcId.desc())
          .fetchFirst();
    }
  }

  private Prescription createPrescription(PrescriptionDto prescriptionDto) {
    prescriptionDto.setPrescriptionNcId(generatePrescriptionNcId());
    Prescription prescription = mapPrescription(prescriptionDto);
    return prescriptionRepository.save(prescription);
  }

  private void createPrescriptionChildren(Prescription prescription, PrescriptionDto prescriptionDto) {
    if (Objects.nonNull(prescriptionDto.getPrescriptionAdviceDtoList())) {
      prescription.setPrescriptionAdviceList(prescriptionAdviceRepository.saveAll(mapPrescriptionAdvices(prescription, prescriptionDto)));
    }
    if (Objects.nonNull(prescriptionDto.getPrescriptionVitalDtoList())) {
      prescription.setPrescriptionVitalList(prescriptionVitalRepository.saveAll(mapPrescriptionVitals(prescription, prescriptionDto)));
    }
    if (Objects.nonNull(prescriptionDto.getPrescriptionAllergyDtoList())) {
      prescription.setPrescriptionAllergyList(prescriptionAllergyRepository.saveAll(mapPrescriptionAllergys(prescription, prescriptionDto)));
    }
    if (Objects.nonNull(prescriptionDto.getPrescriptionChiefComplaintDtoList())) {
      prescription.setPrescriptionChiefComplaintList(prescriptionChiefComplaintRepository.saveAll(mapPrescriptionChiefComplaints(prescription, prescriptionDto)));
    }
    if (Objects.nonNull(prescriptionDto.getPrescriptionChronicDiseaseDtoList())) {
      prescription.setPrescriptionChronicDiseaseList(prescriptionChronicDiseaseRepository.saveAll(mapPrescriptionChronicDiseases(prescription, prescriptionDto)));
    }
    if (Objects.nonNull(prescriptionDto.getPrescriptionDiagnosisDtoList())) {
      prescription.setPrescriptionDiagnosisList(prescriptionDiagnosisRepository.saveAll(mapPrescriptionDiagnosis(prescription, prescriptionDto)));
    }
    if (Objects.nonNull(prescriptionDto.getPrescriptionInvestigationDtoList())) {
      prescription.setPrescriptionInvestigationList(prescriptionInvestigationRepository.saveAll(mapPrescriptionInvestigations(prescription, prescriptionDto)));
    }
    if (Objects.nonNull(prescriptionDto.getPrescriptionPastHistoryDtoList())) {
      prescription.setPrescriptionPastHistoryList(prescriptionPastHistoryRepository.saveAll(mapPrescriptionPastHistories(prescription, prescriptionDto)));
    }
    if (Objects.nonNull(prescriptionDto.getPrescriptionProcedureDtoList())) {
      prescription.setPrescriptionProcedureList(prescriptionProcedureRepository.saveAll(mapPrescriptionProcedures(prescription, prescriptionDto)));
    }
    if (Objects.nonNull(prescriptionDto.getPrescriptionMedicationRequestDtoList())) {
      savePrescriptionMedicationAndSetIntoDto(prescription, prescriptionDto);
    }
  }

  private void savePrescriptionMedicationAndSetIntoDto(Prescription prescription, PrescriptionDto prescriptionDto) {
    List<PrescriptionMedicationRequestDto> prescriptionMedicationRequestDtoList = new ArrayList<>();
    for (PrescriptionMedicationRequestDto requestDto : prescriptionDto.getPrescriptionMedicationRequestDtoList()) {
      prescriptionMedicationRequestDtoList.add(savePrescriptionMedication(prescription, prescriptionDto, requestDto));
    }
    prescriptionDto.setPrescriptionMedicationRequestDtoList(prescriptionMedicationRequestDtoList);
  }

  private PrescriptionMedicationRequestDto savePrescriptionMedication(Prescription prescription, PrescriptionDto prescriptionDto, PrescriptionMedicationRequestDto prescriptionMedicationRequestDto) {
    List<PrescriptionMedicationDto> favoriteMedicationDtoList = prescriptionMedicationRequestDto.getPrescriptionMedicationDtoList();
    List<PrescriptionDoseDto> favoriteDoseDtoList = prescriptionMedicationRequestDto.getPrescriptionDoseDtoList();
    if (favoriteMedicationDtoList.size() == 1 && favoriteDoseDtoList.size() == 1) {
      return prepareResponsePrescriptionMedicationRequestDto(prescription, prescriptionDto, favoriteMedicationDtoList, favoriteDoseDtoList);
    } else if (favoriteMedicationDtoList.size() > 1 && favoriteDoseDtoList.size() == 1) {
      return preparePrescriptionMedicationRequestDtoWithMultipleMedication(prescription, prescriptionDto, favoriteMedicationDtoList, favoriteDoseDtoList);
    } else if (favoriteMedicationDtoList.size() == 1 && favoriteDoseDtoList.size() > 1) {
      return preparePrescriptionMedicationRequestDtoWithMultipleDose(prescription, prescriptionDto, favoriteMedicationDtoList, favoriteDoseDtoList);
    }
    return PrescriptionMedicationRequestDto.builder().build();
  }

  private PrescriptionMedicationRequestDto preparePrescriptionMedicationRequestDtoWithMultipleMedication(Prescription prescription, PrescriptionDto prescriptionDto, List<PrescriptionMedicationDto> prescriptionMedicationDtoList, List<PrescriptionDoseDto> prescriptionDoseDtoList) {
    PrescriptionDoseDto prescriptionDoseDto = prescriptionDoseDtoList.get(0);
    PrescriptionDose prescriptionDose = prescriptionDoseRepository.save(mapPrescriptionDose(prescription, prescriptionDto, prescriptionDoseDto));
    List<PrescriptionMedication> prescriptionMedicationList = prescriptionMedicationRepository.saveAll(prescriptionMedicationDtoList.stream()
        .map(favoriteMedicationDto -> mapPrescriptionMedication(prescription, prescriptionDto, favoriteMedicationDto)).collect(Collectors.toList()));
    List<PrescriptionMedicationDose> prescriptionMedicationDoseList = prescriptionMedicationList.stream().map(favoriteMedication -> mapPrescriptionMedicationDose(favoriteMedication, prescriptionDose)).collect(Collectors.toList());
    List<PrescriptionMedicationDoseDto> prescriptionMedicationDoseDtoList = mapPrescriptionMedicationDoseDtos(prescriptionMedicationDoseRepository.saveAll(prescriptionMedicationDoseList));
    prescriptionDoseDto.setId(prescriptionDose.getId());
    prescriptionDoseDto.setCreatedDate(prescriptionDose.getCreatedDate());
    prescriptionDoseDto.setLastModifiedDate(prescriptionDose.getLastModifiedDate());
    List<PrescriptionMedicationDto> savedPrescriptionMedicationDtoList = prescriptionMedicationList.stream().map(favoriteMedication -> {
      PrescriptionMedicationDto dto = mapPrescriptionMedicationDto(prescription, prescriptionDto, favoriteMedication);
      dto.setPrescriptionMedicationDoseDtoList(prescriptionMedicationDoseDtoList);
      return dto;
    }).collect(Collectors.toList());
    return PrescriptionMedicationRequestDto.builder()
        .prescriptionMedicationDtoList(savedPrescriptionMedicationDtoList)
        .prescriptionDoseDtoList(prescriptionDoseDtoList)
        .build();
  }

  private PrescriptionMedicationRequestDto preparePrescriptionMedicationRequestDtoWithMultipleDose(Prescription prescription, PrescriptionDto prescriptionDto, List<PrescriptionMedicationDto> prescriptionMedicationDtoList, List<PrescriptionDoseDto> prescriptionDoseDtoList) {
    PrescriptionMedicationDto prescriptionMedicationDto = prescriptionMedicationDtoList.get(0);
    PrescriptionMedication prescriptionMedication = prescriptionMedicationRepository.save(mapPrescriptionMedication(prescription, prescriptionDto, prescriptionMedicationDto));
    List<PrescriptionDose> prescriptionDoseList = prescriptionDoseRepository.saveAll(
        prescriptionDoseDtoList.stream().map(doseDto -> mapPrescriptionDose(prescription, prescriptionDto, doseDto)).collect(Collectors.toList()));
    List<PrescriptionMedicationDose> prescriptionMedicationDoseList = prescriptionDoseList.stream().map(favoriteDose -> mapPrescriptionMedicationDose(prescriptionMedication, favoriteDose)).collect(Collectors.toList());
    List<PrescriptionDoseDto> savedPrescriptionDoseDtoList = prescriptionDoseList.stream().map(favoriteDose -> mapPrescriptionDoseDto(prescription, prescriptionDto, favoriteDose)).collect(Collectors.toList());
    List<PrescriptionMedicationDoseDto> prescriptionMedicationDoseDtoList = mapPrescriptionMedicationDoseDtos(prescriptionMedicationDoseRepository.saveAll(prescriptionMedicationDoseList));
    prescriptionMedicationDto.setId(prescriptionMedication.getId());
    prescriptionMedicationDto.setCreatedDate(prescriptionMedication.getCreatedDate());
    prescriptionMedicationDto.setLastModifiedDate(prescriptionMedication.getLastModifiedDate());
    prescriptionMedicationDto.setPrescriptionMedicationDoseDtoList(prescriptionMedicationDoseDtoList);
    return PrescriptionMedicationRequestDto.builder()
        .prescriptionMedicationDtoList(prescriptionMedicationDtoList)
        .prescriptionDoseDtoList(savedPrescriptionDoseDtoList)
        .build();
  }

  private PrescriptionMedicationRequestDto prepareResponsePrescriptionMedicationRequestDto(Prescription prescription, PrescriptionDto prescriptionDto, List<PrescriptionMedicationDto> prescriptionMedicationDtoList, List<PrescriptionDoseDto> prescriptionDoseDtoList) {
    PrescriptionDoseDto prescriptionDoseDto = prescriptionDoseDtoList.get(0);
    PrescriptionMedicationDto prescriptionMedicationDto = prescriptionMedicationDtoList.get(0);
    PrescriptionDose prescriptionDose = prescriptionDoseRepository.save(mapPrescriptionDose(prescription, prescriptionDto, prescriptionDoseDto));
    PrescriptionMedication prescriptionMedication = prescriptionMedicationRepository.save(mapPrescriptionMedication(prescription, prescriptionDto, prescriptionMedicationDto));
    PrescriptionMedicationDose prescriptionMedicationDose = prescriptionMedicationDoseRepository.save(mapPrescriptionMedicationDose(prescriptionMedication, prescriptionDose));
    prescriptionDoseDto.setId(prescriptionDose.getId());
    prescriptionDoseDto.setCreatedDate(prescriptionDose.getCreatedDate());
    prescriptionDoseDto.setLastModifiedDate(prescriptionDose.getLastModifiedDate());
    List<PrescriptionMedicationDoseDto> prescriptionMedicationDoseDtoList = new ArrayList<>();
    PrescriptionMedicationDoseDto prescriptionMedicationDoseDto = mapPrescriptionMedicationDoseDto(prescriptionMedicationDose);
    prescriptionMedicationDoseDtoList.add(prescriptionMedicationDoseDto);
    prescriptionMedicationDto.setId(prescriptionMedication.getId());
    prescriptionMedicationDto.setCreatedDate(prescriptionMedication.getCreatedDate());
    prescriptionMedicationDto.setLastModifiedDate(prescriptionMedication.getLastModifiedDate());
    prescriptionMedicationDto.setPrescriptionMedicationDoseDtoList(prescriptionMedicationDoseDtoList);
    return PrescriptionMedicationRequestDto.builder()
        .prescriptionMedicationDtoList(prescriptionMedicationDtoList)
        .prescriptionDoseDtoList(prescriptionDoseDtoList)
        .build();
  }

  private PrescriptionDto preparePrescriptionDto(Prescription prescription) {
    PrescriptionDto responseDto = mapPrescriptionDto(prescription);
    PrescriptionDto parentDto = mapPrescriptionDto(prescription);
    if (Objects.nonNull(prescription.getPrescriptionAdviceList())) {
      responseDto.setPrescriptionAdviceDtoList(mapPrescriptionAdviceDtos(prescription, parentDto));
    }
    if (Objects.nonNull(prescription.getPrescriptionVitalList())) {
      responseDto.setPrescriptionVitalDtoList(mapPrescriptionVitalDtos(prescription, parentDto));
    }
    if (Objects.nonNull(prescription.getPrescriptionAllergyList())) {
      responseDto.setPrescriptionAllergyDtoList(mapPrescriptionAllergyDtos(prescription, parentDto));
    }
    if (Objects.nonNull(prescription.getPrescriptionChiefComplaintList())) {
      responseDto.setPrescriptionChiefComplaintDtoList(mapPrescriptionChiefComplaintDtos(prescription, parentDto));
    }
    if (Objects.nonNull(prescription.getPrescriptionChronicDiseaseList())) {
      responseDto.setPrescriptionChronicDiseaseDtoList(mapPrescriptionChronicDiseaseDtos(prescription, parentDto));
    }
    if (Objects.nonNull(prescription.getPrescriptionDiagnosisList())) {
      responseDto.setPrescriptionDiagnosisDtoList(mapPrescriptionDiagnosisDtos(prescription, parentDto));
    }
    if (Objects.nonNull(prescription.getPrescriptionInvestigationList())) {
      responseDto.setPrescriptionInvestigationDtoList(mapPrescriptionInvestigationDtos(prescription, parentDto));
    }
    if (Objects.nonNull(prescription.getPrescriptionPastHistoryList())) {
      responseDto.setPrescriptionPastHistoryDtoList(mapPrescriptionPastHistoryDtos(prescription, parentDto));
    }
    if (Objects.nonNull(prescription.getPrescriptionProcedureList())) {
      responseDto.setPrescriptionProcedureDtoList(mapPrescriptionProcedureDtos(prescription, parentDto));
    }
    return responseDto;
  }

  private void retrievePrescriptionChildren(String id, QPrescription qPrescription, Prescription prescription) {
    retrievePrescriptionAdvice(id, qPrescription, prescription);
    retrievePrescriptionVital(id, qPrescription, prescription);
    retrievePrescriptionAllergy(id, qPrescription, prescription);
    retrievePrescriptionChiefComplaint(id, qPrescription, prescription);
    retrievePrescriptionChronicDisease(id, qPrescription, prescription);
    retrievePrescriptionDiagnosis(id, qPrescription, prescription);
    retrievePrescriptionDose(id, qPrescription, prescription);
    retrievePrescriptionInvestigation(id, qPrescription, prescription);
    retrievePrescriptionMedication(id, qPrescription, prescription);
    retrievePrescriptionPastHistory(id, qPrescription, prescription);
    retrievePrescriptionProcedure(id, qPrescription, prescription);
  }

  private void retrievePrescriptionProcedure(String id, QPrescription p, Prescription prescription) {
    final QPrescriptionProcedure ppro = QPrescriptionProcedure.prescriptionProcedure;
    final JPAQuery<PrescriptionProcedure> procedureQuery = new JPAQuery<>(entityManager);
    var prescriptionProcedureList = procedureQuery.from(ppro)
        .leftJoin(ppro.prescription, p)
        .where(ppro.enabled.eq(true)
            .and(ppro.prescriptionId.eq(id)))
        .fetch();
    prescription.setPrescriptionProcedureList(prescriptionProcedureList);
  }

  private void retrievePrescriptionPastHistory(String id, QPrescription p, Prescription prescription) {
    final QPrescriptionPastHistory phis = QPrescriptionPastHistory.prescriptionPastHistory;
    final JPAQuery<PrescriptionPastHistory> pastHistoryQuery = new JPAQuery<>(entityManager);
    var prescriptionPastHistoryList = pastHistoryQuery.from(phis)
        .leftJoin(phis.prescription, p)
        .where(phis.enabled.eq(true)
            .and(phis.prescriptionId.eq(id)))
        .fetch();
    prescription.setPrescriptionPastHistoryList(prescriptionPastHistoryList);
  }

  private void retrievePrescriptionMedication(String id, QPrescription p, Prescription prescription) {
    final QPrescriptionMedication pmed = QPrescriptionMedication.prescriptionMedication;
    final JPAQuery<PrescriptionMedication> medicationQuery = new JPAQuery<>(entityManager);
    var prescriptionMedicationList = medicationQuery.from(pmed)
        .leftJoin(pmed.prescription, p)
        .where(pmed.enabled.eq(true)
            .and(pmed.prescriptionId.eq(id)))
        .fetch();
    prescription.setPrescriptionMedicationList(prescriptionMedicationList);
  }

  private void retrievePrescriptionInvestigation(String id, QPrescription p, Prescription prescription) {
    final QPrescriptionInvestigation pinv = QPrescriptionInvestigation.prescriptionInvestigation;
    final JPAQuery<PrescriptionInvestigation> investigationQuery = new JPAQuery<>(entityManager);
    var prescriptionInvestigationList = investigationQuery.from(pinv)
        .leftJoin(pinv.prescription, p)
        .where(pinv.enabled.eq(true)
            .and(pinv.prescriptionId.eq(id)))
        .fetch();
    prescription.setPrescriptionInvestigationList(prescriptionInvestigationList);
  }

  private void retrievePrescriptionDose(String id, QPrescription p, Prescription prescription) {
    final QPrescriptionDose pdose = QPrescriptionDose.prescriptionDose;
    final JPAQuery<PrescriptionDose> doseQuery = new JPAQuery<>(entityManager);
    var prescriptionDoseList = doseQuery.from(pdose)
        .leftJoin(pdose.prescription, p)
        .where(pdose.enabled.eq(true)
            .and(pdose.prescriptionId.eq(id)))
        .fetch();
    prescription.setPrescriptionDoseList(prescriptionDoseList);
  }

  private void retrievePrescriptionDiagnosis(String id, QPrescription p, Prescription prescription) {
    final QPrescriptionDiagnosis pdia = QPrescriptionDiagnosis.prescriptionDiagnosis;
    final JPAQuery<PrescriptionDiagnosis> diagnosisQuery = new JPAQuery<>(entityManager);
    var prescriptionDiagnosisList = diagnosisQuery.from(pdia)
        .leftJoin(pdia.prescription, p)
        .where(pdia.enabled.eq(true)
            .and(pdia.prescriptionId.eq(id)))
        .fetch();
    prescription.setPrescriptionDiagnosisList(prescriptionDiagnosisList);
  }

  private void retrievePrescriptionChronicDisease(String id, QPrescription p, Prescription prescription) {
    final QPrescriptionChronicDisease pchr = QPrescriptionChronicDisease.prescriptionChronicDisease;
    final JPAQuery<PrescriptionChronicDisease> chronicQuery = new JPAQuery<>(entityManager);
    var prescriptionChronicDiseaseList = chronicQuery.from(pchr)
        .leftJoin(pchr.prescription, p)
        .where(pchr.enabled.eq(true)
            .and(pchr.prescriptionId.eq(id)))
        .fetch();
    prescription.setPrescriptionChronicDiseaseList(prescriptionChronicDiseaseList);
  }

  private void retrievePrescriptionChiefComplaint(String id, QPrescription p, Prescription prescription) {
    final QPrescriptionChiefComplaint pcom = QPrescriptionChiefComplaint.prescriptionChiefComplaint;
    final JPAQuery<PrescriptionChiefComplaint> complaintQuery = new JPAQuery<>(entityManager);
    var prescriptionChiefComplaintList = complaintQuery.from(pcom)
        .leftJoin(pcom.prescription, p)
        .where(pcom.enabled.eq(true)
            .and(pcom.prescriptionId.eq(id)))
        .fetch();
    prescription.setPrescriptionChiefComplaintList(prescriptionChiefComplaintList);
  }

  private void retrievePrescriptionAllergy(String id, QPrescription p, Prescription prescription) {
    final QPrescriptionAllergy pal = QPrescriptionAllergy.prescriptionAllergy;
    final JPAQuery<PrescriptionAllergy> allergyQuery = new JPAQuery<>(entityManager);
    var prescriptionAllergyList = allergyQuery.from(pal)
        .leftJoin(pal.prescription, p)
        .where(pal.enabled.eq(true)
            .and(pal.prescriptionId.eq(id)))
        .fetch();
    prescription.setPrescriptionAllergyList(prescriptionAllergyList);
  }

  private void retrievePrescriptionVital(String id, QPrescription p, Prescription prescription) {
    final QPrescriptionVital pv = QPrescriptionVital.prescriptionVital;
    final JPAQuery<PrescriptionVital> vitalQuery = new JPAQuery<>(entityManager);
    var prescriptionVitalList = vitalQuery.from(pv)
        .leftJoin(pv.prescription, p)
        .where(pv.enabled.eq(true)
            .and(pv.prescriptionId.eq(id)))
        .fetch();
    prescription.setPrescriptionVitalList(prescriptionVitalList);
  }

  private void retrievePrescriptionAdvice(String id, QPrescription p, Prescription prescription) {
    final QPrescriptionAdvice pad = QPrescriptionAdvice.prescriptionAdvice;
    final JPAQuery<PrescriptionAdvice> adviceQuery = new JPAQuery<>(entityManager);
    var prescriptionAdviceList = adviceQuery.from(pad)
        .leftJoin(pad.prescription, p)
        .where(pad.enabled.eq(true)
            .and(pad.prescriptionId.eq(id)))
        .fetch();
    prescription.setPrescriptionAdviceList(prescriptionAdviceList);
  }
}
