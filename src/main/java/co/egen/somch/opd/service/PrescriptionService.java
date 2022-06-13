package co.egen.somch.opd.service;

import co.egen.somch.common.utill.StringUtil;
import co.egen.somch.opd.controller.request_dto.PrescriptionSearchDto;
import co.egen.somch.opd.dto.*;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.enums.PrescriptionStatus;
import co.egen.somch.opd.repository.*;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.enums.PrescriptionSortKey;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.common.Utils.getPageable;
import static co.egen.somch.opd.service.predicate.PrescriptionPredicateService.getPrescriptionPredicate;
import static co.egen.somch.opd.service.transform.PrescriptionAdviceTransform.mapPrescriptionAdviceDtoList;
import static co.egen.somch.opd.service.transform.PrescriptionAdviceTransform.mapPrescriptionAdviceList;
import static co.egen.somch.opd.service.transform.PrescriptionAllergyTransform.mapPrescriptionAllergyDtoList;
import static co.egen.somch.opd.service.transform.PrescriptionAllergyTransform.mapPrescriptionAllergyList;
import static co.egen.somch.opd.service.transform.PrescriptionChiefComplaintTransform.mapPrescriptionChiefComplaintDtoList;
import static co.egen.somch.opd.service.transform.PrescriptionChiefComplaintTransform.mapPrescriptionChiefComplaintList;
import static co.egen.somch.opd.service.transform.PrescriptionChronicDiseaseTransform.mapPrescriptionChronicDiseaseDtoList;
import static co.egen.somch.opd.service.transform.PrescriptionChronicDiseaseTransform.mapPrescriptionChronicDiseaseList;
import static co.egen.somch.opd.service.transform.PrescriptionDiagnosisTransform.mapPrescriptionDiagnosisDtoList;
import static co.egen.somch.opd.service.transform.PrescriptionDiagnosisTransform.mapPrescriptionDiagnosisList;
import static co.egen.somch.opd.service.transform.PrescriptionDoseTransform.mapPrescriptionDose;
import static co.egen.somch.opd.service.transform.PrescriptionInvestigationTransform.mapPrescriptionInvestigationDtoList;
import static co.egen.somch.opd.service.transform.PrescriptionInvestigationTransform.mapPrescriptionInvestigationList;
import static co.egen.somch.opd.service.transform.PrescriptionMedicationDoseTransform.mapPrescriptionMedicationDose;
import static co.egen.somch.opd.service.transform.PrescriptionMedicationDoseTransform.mapPrescriptionMedicationDoseDtoList;
import static co.egen.somch.opd.service.transform.PrescriptionMedicationTransform.mapPrescriptionMedication;
import static co.egen.somch.opd.service.transform.PrescriptionPastHistoryTransform.mapPrescriptionPastHistoryDtoList;
import static co.egen.somch.opd.service.transform.PrescriptionPastHistoryTransform.mapPrescriptionPastHistoryList;
import static co.egen.somch.opd.service.transform.PrescriptionProcedureTransform.mapPrescriptionProcedureDtoList;
import static co.egen.somch.opd.service.transform.PrescriptionProcedureTransform.mapPrescriptionProcedureList;
import static co.egen.somch.opd.service.transform.PrescriptionTransform.mapPrescription;
import static co.egen.somch.opd.service.transform.PrescriptionTransform.mapPrescriptionDto;
import static co.egen.somch.opd.service.transform.PrescriptionVitalTransform.mapPrescriptionVitalDtoList;
import static co.egen.somch.opd.service.transform.PrescriptionVitalTransform.mapPrescriptionVitalList;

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
    return mapPrescriptionDto(prescription);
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
    }
  }

  public PrescriptionDto getPrescriptionById(String id) {
    entityValidationService.validatePrescription(id);

    final QPrescription qPrescription = QPrescription.prescription;
    final QAppointment ap = new QAppointment("ap");
    final QTicket t = new QTicket("t");
    final QPrescription co = new QPrescription("co");
    final QPrescription rf = new QPrescription("rf");
    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);

    var prescription = query.from(qPrescription)
        .leftJoin(qPrescription.appointment, ap).fetchJoin()
        .leftJoin(ap.ticket, t).fetchJoin()
        //.leftJoin(qPrescription.prescriptionContinue, co).fetchJoin()
        //.leftJoin(qPrescription.referredPrescription, rf).fetchJoin()
        .where(qPrescription.enabled.eq(true)
            .and(qPrescription.id.eq(id)))
        .fetchFirst();

    return prepareResponsePrescriptionDto(id, qPrescription, prescription);
  }

  public Page<PrescriptionDto> searchPrescriptionPage(PrescriptionSearchDto searchDto) {
    Predicate predicate = getPrescriptionPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PrescriptionSortKey.sortKeyMap);

    final QPrescription qPrescription = QPrescription.prescription;
    final QAppointment ap = new QAppointment("ap");
    final QTicket t = new QTicket("t");
    final QPrescription co = new QPrescription("co");
    final QPrescription rf = new QPrescription("rf");
    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);

    var prescriptionList = query.from(qPrescription)
        .leftJoin(qPrescription.appointment, ap).fetchJoin()
        .leftJoin(ap.ticket, t).fetchJoin()
        //.leftJoin(qPrescription.prescriptionContinue, co).fetchJoin()
        //.leftJoin(qPrescription.referredPrescription, rf).fetchJoin()
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();

    List<PrescriptionDto> resultList = prescriptionList.stream()
        .map(prescription -> mapPrescriptionDto(prescription))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<PrescriptionDto> searchPrescriptionList(PrescriptionSearchDto searchDto) {
    Predicate predicate = getPrescriptionPredicate(searchDto);

    final QPrescription qPrescription = QPrescription.prescription;
    final QAppointment ap = new QAppointment("ap");
    final QTicket t = new QTicket("t");
    final QPrescription co = new QPrescription("co");
    final QPrescription rf = new QPrescription("rf");
    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);

    var prescriptionList = query.from(qPrescription)
        .leftJoin(qPrescription.appointment, ap).fetchJoin()
        .leftJoin(ap.ticket, t).fetchJoin()
        .leftJoin(qPrescription.prescriptionContinue, co).fetchJoin()
        .leftJoin(qPrescription.referredPrescription, rf).fetchJoin()
        .where(predicate)
        .fetch();

    List<PrescriptionDto> resultList = prescriptionList.stream()
        .map(prescription -> mapPrescriptionDto(prescription))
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
    prescriptionDto.setPrescriptionDate(LocalDateTime.now());
    prescriptionDto.setPrescriptionStatus(PrescriptionStatus.New);
    Prescription prescription = mapPrescription(prescriptionDto);
    return prescriptionRepository.save(prescription);
  }

  private void createPrescriptionChildren(Prescription prescription, PrescriptionDto prescriptionDto) {
    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionVitalDtoList())) {
      prescriptionVitalRepository.saveAll(mapPrescriptionVitalList(prescription, prescriptionDto));
    }
    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionChiefComplaintDtoList())) {
      prescriptionChiefComplaintRepository.saveAll(mapPrescriptionChiefComplaintList(prescription, prescriptionDto));
    }
    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionPastHistoryDtoList())) {
      prescriptionPastHistoryRepository.saveAll(mapPrescriptionPastHistoryList(prescription, prescriptionDto));
    }
    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionDiagnosisDtoList())) {
      prescriptionDiagnosisRepository.saveAll(mapPrescriptionDiagnosisList(prescription, prescriptionDto));
    }
    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionChronicDiseaseDtoList())) {
      prescriptionChronicDiseaseRepository.saveAll(mapPrescriptionChronicDiseaseList(prescription, prescriptionDto));
    }
    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionAllergyDtoList())) {
      prescriptionAllergyRepository.saveAll(mapPrescriptionAllergyList(prescription, prescriptionDto));
    }
    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionInvestigationDtoList())) {
      prescriptionInvestigationRepository.saveAll(mapPrescriptionInvestigationList(prescription, prescriptionDto));
    }
    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionAdviceDtoList())) {
      prescriptionAdviceRepository.saveAll(mapPrescriptionAdviceList(prescription, prescriptionDto));
    }
    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionProcedureDtoList())) {
      prescriptionProcedureRepository.saveAll(mapPrescriptionProcedureList(prescription, prescriptionDto));
    }
    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionMedicationDoseDtoList())) {
      savePrescriptionMedication(prescription, prescriptionDto);
    }
  }

  private void savePrescriptionMedication(Prescription prescription, PrescriptionDto prescriptionDto) {
    for (PrescriptionMedicationDoseDto  prescriptionMedicationDoseDto : prescriptionDto.getPrescriptionMedicationDoseDtoList()) {
      var prescriptionMedication = mapPrescriptionMedication(prescription, prescriptionMedicationDoseDto.getPrescriptionMedicationDto());
      var savedPrescriptionMedication = prescriptionMedicationRepository.save(prescriptionMedication);
      var prescriptionDose = mapPrescriptionDose(prescription, prescriptionMedicationDoseDto.getPrescriptionDoseDto());
      var savedPrescriptionDose = prescriptionDoseRepository.save(prescriptionDose);
      var prescriptionMedicationDose = mapPrescriptionMedicationDose(savedPrescriptionMedication, savedPrescriptionDose);
      prescriptionMedicationDoseRepository.save(prescriptionMedicationDose);
    }
  }

/*  private void preparePrescriptionMedicationRequestDtoWithMultipleMedication(Prescription prescription, PrescriptionDto prescriptionDto, List<PrescriptionMedicationDto> prescriptionMedicationDtoList, List<PrescriptionDoseDto> prescriptionDoseDtoList) {
    PrescriptionDoseDto prescriptionDoseDto = prescriptionDoseDtoList.get(0);
    PrescriptionDose prescriptionDose = prescriptionDoseRepository.save(mapPrescriptionDose(prescription, prescriptionDto, prescriptionDoseDto));
    List<PrescriptionMedication> prescriptionMedicationList = prescriptionMedicationRepository.saveAll(prescriptionMedicationDtoList.stream()
        .map(favoriteMedicationDto -> mapPrescriptionMedication(prescription, prescriptionDto, favoriteMedicationDto)).collect(Collectors.toList()));
    List<PrescriptionMedicationDose> prescriptionMedicationDoseList = prescriptionMedicationList.stream().map(favoriteMedication -> mapPrescriptionMedicationDose(favoriteMedication, prescriptionDose)).collect(Collectors.toList());
    prescriptionMedicationDoseRepository.saveAll(prescriptionMedicationDoseList);
  }

  private void preparePrescriptionMedicationRequestDtoWithMultipleDose(Prescription prescription, PrescriptionDto prescriptionDto, List<PrescriptionMedicationDto> prescriptionMedicationDtoList, List<PrescriptionDoseDto> prescriptionDoseDtoList) {
    PrescriptionMedicationDto prescriptionMedicationDto = prescriptionMedicationDtoList.get(0);
    PrescriptionMedication prescriptionMedication = prescriptionMedicationRepository.save(mapPrescriptionMedication(prescription, prescriptionDto, prescriptionMedicationDto));
    List<PrescriptionDose> prescriptionDoseList = prescriptionDoseRepository.saveAll(
        prescriptionDoseDtoList.stream().map(doseDto -> mapPrescriptionDose(prescription, prescriptionDto, doseDto)).collect(Collectors.toList()));
    List<PrescriptionMedicationDose> prescriptionMedicationDoseList = prescriptionDoseList.stream().map(favoriteDose -> mapPrescriptionMedicationDose(prescriptionMedication, favoriteDose)).collect(Collectors.toList());
    prescriptionMedicationDoseRepository.saveAll(prescriptionMedicationDoseList);
  }

  private void prepareResponsePrescriptionMedicationRequestDto(Prescription prescription, PrescriptionDto prescriptionDto, List<PrescriptionMedicationDto> prescriptionMedicationDtoList, List<PrescriptionDoseDto> prescriptionDoseDtoList) {
    PrescriptionDoseDto prescriptionDoseDto = prescriptionDoseDtoList.get(0);
    PrescriptionMedicationDto prescriptionMedicationDto = prescriptionMedicationDtoList.get(0);
    PrescriptionDose prescriptionDose = prescriptionDoseRepository.save(mapPrescriptionDose(prescription, prescriptionDto, prescriptionDoseDto));
    PrescriptionMedication prescriptionMedication = prescriptionMedicationRepository.save(mapPrescriptionMedication(prescription, prescriptionDto, prescriptionMedicationDto));
    prescriptionMedicationDoseRepository.save(mapPrescriptionMedicationDose(prescriptionMedication, prescriptionDose));
  }*/

  private PrescriptionDto prepareResponsePrescriptionDto(String id, QPrescription qPrescription, Prescription prescription) {
    PrescriptionDto responseDto = mapPrescriptionDto(prescription);
    PrescriptionDto parentDto = mapPrescriptionDto(prescription);
    responseDto.setPrescriptionAdviceDtoList(retrievePrescriptionAdviceDtoList(id, qPrescription, parentDto));
    responseDto.setPrescriptionVitalDtoList(retrievePrescriptionVitalDtoList(id, qPrescription, parentDto));
    responseDto.setPrescriptionAllergyDtoList(retrievePrescriptionAllergyDtoList(id, qPrescription, parentDto));
    responseDto.setPrescriptionChiefComplaintDtoList(retrievePrescriptionChiefComplaintDtoList(id, qPrescription, parentDto));
    responseDto.setPrescriptionChronicDiseaseDtoList(retrievePrescriptionChronicDiseaseDtoList(id, qPrescription, parentDto));
    responseDto.setPrescriptionDiagnosisDtoList(retrievePrescriptionDiagnosisDtoList(id, qPrescription, parentDto));
    responseDto.setPrescriptionInvestigationDtoList(retrievePrescriptionInvestigationDtoList(id, qPrescription, parentDto));
    responseDto.setPrescriptionPastHistoryDtoList(retrievePrescriptionPastHistoryDtoList(id, qPrescription, parentDto));
    responseDto.setPrescriptionProcedureDtoList(retrievePrescriptionProcedureDtoList(id, qPrescription, parentDto));
    responseDto.setPrescriptionMedicationDoseDtoList(retrievePrescriptionMedicationDoseDtoList(id, qPrescription, parentDto));
    return responseDto;
  }

  private List<PrescriptionMedicationDoseDto> retrievePrescriptionMedicationDoseDtoList(String id, QPrescription p, PrescriptionDto prescriptionDto) {
    final QPrescriptionMedicationDose md = QPrescriptionMedicationDose.prescriptionMedicationDose;
    final QPrescriptionMedication m = QPrescriptionMedication.prescriptionMedication;
    final QPrescriptionDose d = QPrescriptionDose.prescriptionDose;
    final JPAQuery<PrescriptionMedicationDose> query = new JPAQuery<>(entityManager);

    var prescriptionMedicationDoseList = query.from(md)
        .leftJoin(md.prescriptionMedication, m).fetchJoin()
        .leftJoin(m.prescription, p).fetchJoin()
        .leftJoin(p.prescriptionDoseList, d).fetchJoin()
        .where(p.enabled.eq(true)
            .and(m.enabled.eq(true))
            .and(d.enabled.eq(true))
            .and(p.id.eq(id)))
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionMedicationDoseList)) {
      return mapPrescriptionMedicationDoseDtoList(prescriptionMedicationDoseList, prescriptionDto);
    }
    return Collections.EMPTY_LIST;
  }

  private List<PrescriptionProcedureDto> retrievePrescriptionProcedureDtoList(String id, QPrescription p, PrescriptionDto prescriptionDto) {
    final QPrescriptionProcedure ppro = QPrescriptionProcedure.prescriptionProcedure;
    final JPAQuery<PrescriptionProcedure> procedureQuery = new JPAQuery<>(entityManager);
    var prescriptionProcedureList = procedureQuery.from(ppro)
        .leftJoin(ppro.prescription, p)
        .where(ppro.enabled.eq(true)
            .and(ppro.prescriptionId.eq(id)))
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionProcedureList)) {
      return mapPrescriptionProcedureDtoList(prescriptionProcedureList, prescriptionDto);
    }
    return Collections.EMPTY_LIST;
  }

  private List<PrescriptionPastHistoryDto> retrievePrescriptionPastHistoryDtoList(String id, QPrescription p, PrescriptionDto prescriptionDto) {
    final QPrescriptionPastHistory phis = QPrescriptionPastHistory.prescriptionPastHistory;
    final JPAQuery<PrescriptionPastHistory> pastHistoryQuery = new JPAQuery<>(entityManager);
    var prescriptionPastHistoryList = pastHistoryQuery.from(phis)
        .leftJoin(phis.prescription, p)
        .where(phis.enabled.eq(true)
            .and(phis.prescriptionId.eq(id)))
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionPastHistoryList)) {
      return mapPrescriptionPastHistoryDtoList(prescriptionPastHistoryList, prescriptionDto);
    }
    return Collections.EMPTY_LIST;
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

  private List<PrescriptionInvestigationDto> retrievePrescriptionInvestigationDtoList(String id, QPrescription p, PrescriptionDto prescriptionDto) {
    final QPrescriptionInvestigation pinv = QPrescriptionInvestigation.prescriptionInvestigation;
    final JPAQuery<PrescriptionInvestigation> investigationQuery = new JPAQuery<>(entityManager);
    var prescriptionInvestigationList = investigationQuery.from(pinv)
        .leftJoin(pinv.prescription, p)
        .where(pinv.enabled.eq(true)
            .and(pinv.prescriptionId.eq(id)))
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionInvestigationList)) {
      return mapPrescriptionInvestigationDtoList(prescriptionInvestigationList, prescriptionDto);
    }
    return Collections.EMPTY_LIST;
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

  private List<PrescriptionDiagnosisDto> retrievePrescriptionDiagnosisDtoList(String id, QPrescription p, PrescriptionDto prescriptionDto) {
    final QPrescriptionDiagnosis pdia = QPrescriptionDiagnosis.prescriptionDiagnosis;
    final JPAQuery<PrescriptionDiagnosis> diagnosisQuery = new JPAQuery<>(entityManager);
    var prescriptionDiagnosisList = diagnosisQuery.from(pdia)
        .leftJoin(pdia.prescription, p)
        .where(pdia.enabled.eq(true)
            .and(pdia.prescriptionId.eq(id)))
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionDiagnosisList)) {
      return mapPrescriptionDiagnosisDtoList(prescriptionDiagnosisList, prescriptionDto);
    }
    return Collections.EMPTY_LIST;
  }

  private List<PrescriptionChronicDiseaseDto> retrievePrescriptionChronicDiseaseDtoList(String id, QPrescription p, PrescriptionDto prescriptionDto) {
    final QPrescriptionChronicDisease pchr = QPrescriptionChronicDisease.prescriptionChronicDisease;
    final JPAQuery<PrescriptionChronicDisease> chronicQuery = new JPAQuery<>(entityManager);
    var prescriptionChronicDiseaseList = chronicQuery.from(pchr)
        .leftJoin(pchr.prescription, p)
        .where(pchr.enabled.eq(true)
            .and(pchr.prescriptionId.eq(id)))
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionChronicDiseaseList)) {
      return mapPrescriptionChronicDiseaseDtoList(prescriptionChronicDiseaseList, prescriptionDto);
    }
    return Collections.EMPTY_LIST;
  }

  private List<PrescriptionChiefComplaintDto> retrievePrescriptionChiefComplaintDtoList(String id, QPrescription p, PrescriptionDto prescriptionDto) {
    final QPrescriptionChiefComplaint pcom = QPrescriptionChiefComplaint.prescriptionChiefComplaint;
    final JPAQuery<PrescriptionChiefComplaint> complaintQuery = new JPAQuery<>(entityManager);
    var prescriptionChiefComplaintList = complaintQuery.from(pcom)
        .leftJoin(pcom.prescription, p)
        .where(pcom.enabled.eq(true)
            .and(pcom.prescriptionId.eq(id)))
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionChiefComplaintList)) {
      return mapPrescriptionChiefComplaintDtoList(prescriptionChiefComplaintList, prescriptionDto);
    }
    return Collections.EMPTY_LIST;
  }

  private List<PrescriptionAllergyDto> retrievePrescriptionAllergyDtoList(String id, QPrescription p, PrescriptionDto prescriptionDto) {
    final QPrescriptionAllergy pal = QPrescriptionAllergy.prescriptionAllergy;
    final JPAQuery<PrescriptionAllergy> allergyQuery = new JPAQuery<>(entityManager);
    var prescriptionAllergyList = allergyQuery.from(pal)
        .leftJoin(pal.prescription, p)
        .where(pal.enabled.eq(true)
            .and(pal.prescriptionId.eq(id)))
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionAllergyList)) {
      return mapPrescriptionAllergyDtoList(prescriptionAllergyList, prescriptionDto);
    }
    return Collections.EMPTY_LIST;
  }

  private List<PrescriptionVitalDto> retrievePrescriptionVitalDtoList(String id, QPrescription p, PrescriptionDto prescriptionDto) {
    final QPrescriptionVital pv = QPrescriptionVital.prescriptionVital;
    final JPAQuery<PrescriptionVital> vitalQuery = new JPAQuery<>(entityManager);
    var prescriptionVitalList = vitalQuery.from(pv)
        .leftJoin(pv.prescription, p)
        .where(pv.enabled.eq(true)
            .and(pv.prescriptionId.eq(id)))
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionVitalList)) {
      return mapPrescriptionVitalDtoList(prescriptionVitalList, prescriptionDto);
    }
    return Collections.EMPTY_LIST;
  }

  private List<PrescriptionAdviceDto> retrievePrescriptionAdviceDtoList(String id, QPrescription p, PrescriptionDto responseDto) {
    final QPrescriptionAdvice pad = QPrescriptionAdvice.prescriptionAdvice;
    final JPAQuery<PrescriptionAdvice> adviceQuery = new JPAQuery<>(entityManager);
    var prescriptionAdviceList = adviceQuery.from(pad)
        .leftJoin(pad.prescription, p)
        .where(pad.enabled.eq(true)
            .and(pad.prescriptionId.eq(id)))
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionAdviceList)) {
      return mapPrescriptionAdviceDtoList(prescriptionAdviceList, responseDto);
    }
    return Collections.EMPTY_LIST;
  }
}
