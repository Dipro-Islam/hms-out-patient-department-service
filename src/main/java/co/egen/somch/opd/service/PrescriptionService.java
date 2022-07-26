package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionDoseDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.dto.opd_service.PrescriptionMedicationDto;
import co.egen.somch.common.dto.opd_service.PrescriptionMedicationRequestResponseDto;
import co.egen.somch.common.enums.opd_service.AppointmentStatus;
import co.egen.somch.common.enums.opd_service.PrescriptionStatus;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.service.CurrentEmployeeProvider;
import co.egen.somch.common.utill.StringUtil;
import co.egen.somch.opd.controller.request_dto.PrescriptionSearchDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.repository.*;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.enums.PrescriptionSortKey;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.opd.service.predicate.PrescriptionPredicateService.getOnePrescriptionPredicate;
import static co.egen.somch.opd.service.predicate.PrescriptionPredicateService.getPrescriptionPredicate;
import static co.egen.somch.opd.service.transform.PrescriptionAdviceTransform.mapPrescriptionAdviceList;
import static co.egen.somch.opd.service.transform.PrescriptionAllergyTransform.mapPrescriptionAllergyList;
import static co.egen.somch.opd.service.transform.PrescriptionChiefComplaintTransform.mapPrescriptionChiefComplaintList;
import static co.egen.somch.opd.service.transform.PrescriptionChronicDiseaseTransform.mapPrescriptionChronicDiseaseList;
import static co.egen.somch.opd.service.transform.PrescriptionDiagnosisTransform.mapPrescriptionDiagnosisList;
import static co.egen.somch.opd.service.transform.PrescriptionDoseTransform.mapPrescriptionDose;
import static co.egen.somch.opd.service.transform.PrescriptionDoseTransform.mapPrescriptionDoseDto;
import static co.egen.somch.opd.service.transform.PrescriptionInvestigationTransform.mapPrescriptionInvestigationList;
import static co.egen.somch.opd.service.transform.PrescriptionMedicationDoseTransform.mapPrescriptionMedicationDose;
import static co.egen.somch.opd.service.transform.PrescriptionMedicationTransform.mapPrescriptionMedication;
import static co.egen.somch.opd.service.transform.PrescriptionMedicationTransform.mapPrescriptionMedicationDto;
import static co.egen.somch.opd.service.transform.PrescriptionPastHistoryTransform.mapPrescriptionPastHistoryList;
import static co.egen.somch.opd.service.transform.PrescriptionProcedureTransform.mapPrescriptionProcedureList;
import static co.egen.somch.opd.service.transform.PrescriptionTransform.mapPrescription;
import static co.egen.somch.opd.service.transform.PrescriptionTransform.mapPrescriptionDto;
import static co.egen.somch.opd.service.transform.PrescriptionVitalTransform.mapPrescriptionVitalList;

@Service
@AllArgsConstructor
public class PrescriptionService {
  private final AppointmentService appointmentService;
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
  private final PrescriptionAdviceService prescriptionAdviceService;
  private final PrescriptionVitalService prescriptionVitalService;
  private final PrescriptionAllergyService prescriptionAllergyService;
  private final PrescriptionChiefComplaintService prescriptionChiefComplaintService;
  private final PrescriptionChronicDiseaseService prescriptionChronicDiseaseService;
  private final PrescriptionDiagnosisService prescriptionDiagnosisService;
  private final PrescriptionInvestigationService prescriptionInvestigationService;
  private final PrescriptionPastHistoryService prescriptionPastHistoryService;
  private final PrescriptionProcedureService prescriptionProcedureService;
  private final PrescriptionMedicationDoseService prescriptionMedicationDoseService;
  private final CurrentEmployeeProvider currentEmployeeProvider;

  @Transactional
  public PrescriptionDto savePrescription(PrescriptionDto prescriptionDto) {
    Prescription prescription = createPrescription(prescriptionDto);
    createPrescriptionChildren(prescription, prescriptionDto);

    appointmentService.updateAppointmentStatus(prescriptionDto.getAppointmentDto().getId(), AppointmentStatus.Prescribed);
    return mapPrescriptionDto(prescription);
  }

  @Transactional
  public PrescriptionDto updatePrescriptionById(String id, PrescriptionDto prescriptionDto) {
    Prescription prescription = entityValidationService.validatePrescription(id);
    mapPrescription(prescription, prescriptionDto);
    prescription = prescriptionRepository.save(prescription);
    createPrescriptionChildren(prescription, prescriptionDto);
    return mapPrescriptionDto(prescription);
  }

  @Transactional
  public void disablePrescription(String id) {
    Prescription prescription = entityValidationService.validatePrescription(id);
    if (Objects.nonNull(prescription)) {
      prescription.setEnabled(false);
    }
  }

  public PrescriptionDto getPrescriptionById(String id) {
    //entityValidationService.validatePrescription(id);

    final QPrescription qPrescription = QPrescription.prescription;
    final QAppointment ap = new QAppointment("ap");
    final QTicket t = new QTicket("t");
    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);

    var prescription = query.from(qPrescription)
        .leftJoin(qPrescription.appointment, ap).fetchJoin()
        .leftJoin(ap.ticket, t).fetchJoin()
        //.leftJoin(qPrescription.prescriptionContinue, co).fetchJoin()
        //.leftJoin(qPrescription.referredPrescription, rf).fetchJoin()
        .where(qPrescription.enabled.eq(true)
            .and(qPrescription.id.eq(id))
        )
        .fetchFirst();

    return prepareResponsePrescriptionDto(id, prescription);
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
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(Prescription.class));

    var prescriptionList = querydsl.applySorting(pageable.getSort(), query)
        .from(qPrescription)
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
//        .leftJoin(qPrescription.prescriptionContinue, co).fetchJoin()
//        .leftJoin(qPrescription.referredPrescription, rf).fetchJoin()
        .where(predicate)
        .fetch();

    List<PrescriptionDto> resultList = prescriptionList.stream()
        .map(prescription -> mapPrescriptionDto(prescription))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  public PrescriptionDto getOnePrescription(PrescriptionSearchDto searchDto) {
    if (StringUtils.isEmpty(searchDto.getPrescriptionId())
        && StringUtils.isEmpty(searchDto.getPrescriptionNcId())) {
      throw new NotFoundException("Invalid request data.");
    }
    Predicate predicate = getOnePrescriptionPredicate(searchDto);

    final QPrescription qPrescription = QPrescription.prescription;
    final QAppointment ap = new QAppointment("ap");
    final QTicket t = new QTicket("t");
    final QPrescription co = new QPrescription("co");
    final QPrescription rf = new QPrescription("rf");
    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);

    var prescription = query.from(qPrescription)
        .leftJoin(qPrescription.appointment, ap).fetchJoin()
        .leftJoin(ap.ticket, t).fetchJoin()
//        .leftJoin(qPrescription.prescriptionContinue, co).fetchJoin()
//        .leftJoin(qPrescription.referredPrescription, rf).fetchJoin()
        .where(predicate)
        .orderBy(qPrescription.prescriptionDate.desc())
        .fetchFirst();

    return prepareResponsePrescriptionDto(prescription.getId(), prescription);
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
    //todo need to update currentEmployeeProvider
    prescriptionDto.setPrescriptionNcId(generatePrescriptionNcId());
    prescriptionDto.setPrescriptionDate(LocalDateTime.now());
    prescriptionDto.setPrescriptionStatus(PrescriptionStatus.New);
    prescriptionDto.setPrescribedById(currentEmployeeProvider.getCurrentEmployee().getUserId());
    prescriptionDto.setPrescribedByName("Dr. Shaiful Islam"); // todo: currentEmployeeProvider.getCurrentEmployee().getUsername() need the value from security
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
    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionMedicationRequestResponseDtoList())) {
      List<PrescriptionMedicationRequestResponseDto> prescriptionMedicationRequestDtoList = prescriptionDto.getPrescriptionMedicationRequestResponseDtoList();
      for (PrescriptionMedicationRequestResponseDto prescriptionMedicationRequestDto : prescriptionMedicationRequestDtoList) {
        List<PrescriptionMedicationDto> prescriptionMedicationDtoList = prescriptionMedicationRequestDto.getPrescriptionMedicationDtoList();
        for (PrescriptionMedicationDto prescriptionMedicationDto : prescriptionMedicationDtoList) {
          prescriptionMedicationDto.setPrescribedById(currentEmployeeProvider.getCurrentEmployee().getUserId());
        }
        List<PrescriptionDoseDto> prescriptionDoseDtoList = prescriptionMedicationRequestDto.getPrescriptionDoseDtoList();
        if (prescriptionMedicationDtoList.size() == 1 && prescriptionDoseDtoList.size() == 1) {
          preparePrescriptionMedicationRequestResponseDtoWithSingleMedicationAndDose(prescription, prescriptionMedicationDtoList, prescriptionDoseDtoList);
        } else if (prescriptionMedicationDtoList.size() > 1 && prescriptionDoseDtoList.size() == 1) {
          preparePrescriptionMedicationRequestResponseDtoWithMultipleMedication(prescription, prescriptionMedicationDtoList, prescriptionDoseDtoList);
        } else if (prescriptionMedicationDtoList.size() == 1 && prescriptionDoseDtoList.size() > 1) {
          preparePrescriptionMedicationRequestResponseDtoWithMultipleDose(prescription, prescriptionMedicationDtoList, prescriptionDoseDtoList);
        }
      }
    }
  }

  private PrescriptionMedicationRequestResponseDto preparePrescriptionMedicationRequestResponseDtoWithMultipleMedication(Prescription prescription, List<PrescriptionMedicationDto> prescriptionMedicationDtoList, List<PrescriptionDoseDto> prescriptionDoseDtoList) {
    String referenceId = UUID.randomUUID().toString();
    PrescriptionDoseDto prescriptionDoseDto = prescriptionDoseDtoList.get(0);
    prescriptionDoseDto.setReferenceId(referenceId);
    PrescriptionDose prescriptionDose = prescriptionDoseRepository.save(mapPrescriptionDose(prescription, prescriptionDoseDto));
    prescriptionDoseDto.setId(prescriptionDose.getId());
    prescriptionDoseDto.setCreatedDate(prescriptionDose.getCreatedDate());
    prescriptionDoseDto.setLastModifiedDate(prescriptionDose.getLastModifiedDate());

    for (PrescriptionMedicationDto prescriptionMedicationDto : prescriptionMedicationDtoList) {
      prescriptionMedicationDto.setReferenceId(referenceId);
    }

    List<PrescriptionMedication> prescriptionMedicationList = prescriptionMedicationRepository.saveAll(prescriptionMedicationDtoList.stream()
        .map(prescriptionMedicationDto -> mapPrescriptionMedication(prescription, prescriptionMedicationDto)).collect(Collectors.toList()));
    List<PrescriptionMedicationDto> savedFavoriteMedicationDtoList = prescriptionMedicationList.stream()
        .map(prescriptionMedication -> mapPrescriptionMedicationDto(prescriptionMedication)).collect(Collectors.toList());

    List<PrescriptionMedicationDose> prescriptionMedicationDoseList = prescriptionMedicationList.stream()
        .map(favoriteMedication -> mapPrescriptionMedicationDose(favoriteMedication, prescriptionDose)).collect(Collectors.toList());
    prescriptionMedicationDoseRepository.saveAll(prescriptionMedicationDoseList);

    return PrescriptionMedicationRequestResponseDto.builder()
        .prescriptionMedicationDtoList(savedFavoriteMedicationDtoList)
        .prescriptionDoseDtoList(prescriptionDoseDtoList)
        .build();
  }

  private PrescriptionMedicationRequestResponseDto preparePrescriptionMedicationRequestResponseDtoWithMultipleDose(Prescription prescription, List<PrescriptionMedicationDto> prescriptionMedicationDtoList, List<PrescriptionDoseDto> prescriptionDoseDtoList) {
    String referenceId = UUID.randomUUID().toString();
    PrescriptionMedicationDto prescriptionMedicationDto = prescriptionMedicationDtoList.get(0);
    prescriptionMedicationDto.setReferenceId(referenceId);
    PrescriptionMedication prescriptionMedication = prescriptionMedicationRepository.save(mapPrescriptionMedication(prescription, prescriptionMedicationDto));
    prescriptionMedicationDto.setId(prescriptionMedication.getId());
    prescriptionMedicationDto.setCreatedDate(prescriptionMedication.getCreatedDate());
    prescriptionMedicationDto.setLastModifiedDate(prescriptionMedication.getLastModifiedDate());

    for (PrescriptionDoseDto prescriptionDoseDto : prescriptionDoseDtoList) {
      prescriptionDoseDto.setReferenceId(referenceId);
    }
    List<PrescriptionDose> prescriptionDoseList = prescriptionDoseRepository.saveAll(prescriptionDoseDtoList.stream()
        .map(doseDto -> mapPrescriptionDose(prescription, doseDto)).collect(Collectors.toList()));
    List<PrescriptionDoseDto> savedPrescriptionDoseDtoList = prescriptionDoseList.stream()
        .map(favoriteDose -> mapPrescriptionDoseDto(favoriteDose)).collect(Collectors.toList());

    List<PrescriptionMedicationDose> prescriptionMedicationDoseList = prescriptionDoseList.stream()
        .map(favoriteDose -> mapPrescriptionMedicationDose(prescriptionMedication, favoriteDose)).collect(Collectors.toList());
    prescriptionMedicationDoseRepository.saveAll(prescriptionMedicationDoseList);

    return PrescriptionMedicationRequestResponseDto.builder()
        .prescriptionMedicationDtoList(prescriptionMedicationDtoList)
        .prescriptionDoseDtoList(savedPrescriptionDoseDtoList)
        .build();
  }

  private PrescriptionMedicationRequestResponseDto preparePrescriptionMedicationRequestResponseDtoWithSingleMedicationAndDose(Prescription prescription, List<PrescriptionMedicationDto> prescriptionMedicationDtoList, List<PrescriptionDoseDto> prescriptionDoseDtoList) {
    String referenceId = UUID.randomUUID().toString();
    PrescriptionDoseDto prescriptionDoseDto = prescriptionDoseDtoList.get(0);
    prescriptionDoseDto.setReferenceId(referenceId);
    PrescriptionDose prescriptionDose = prescriptionDoseRepository.save(mapPrescriptionDose(prescription, prescriptionDoseDto));
    prescriptionDoseDto.setId(prescriptionDose.getId());
    prescriptionDoseDto.setCreatedDate(prescriptionDose.getCreatedDate());
    prescriptionDoseDto.setLastModifiedDate(prescriptionDose.getLastModifiedDate());

    PrescriptionMedicationDto prescriptionMedicationDto = prescriptionMedicationDtoList.get(0);
    prescriptionMedicationDto.setReferenceId(referenceId);
    PrescriptionMedication prescriptionMedication = prescriptionMedicationRepository.save(mapPrescriptionMedication(prescription, prescriptionMedicationDto));
    prescriptionMedicationDto.setId(prescriptionMedication.getId());
    prescriptionMedicationDto.setCreatedDate(prescriptionMedication.getCreatedDate());
    prescriptionMedicationDto.setLastModifiedDate(prescriptionMedication.getLastModifiedDate());

    prescriptionMedicationDoseRepository.save(mapPrescriptionMedicationDose(prescriptionMedication, prescriptionDose));

    return PrescriptionMedicationRequestResponseDto.builder()
        .prescriptionMedicationDtoList(prescriptionMedicationDtoList)
        .prescriptionDoseDtoList(prescriptionDoseDtoList)
        .build();
  }

  private PrescriptionDto prepareResponsePrescriptionDto(String prescriptionId, Prescription prescription) {
    PrescriptionDto prescriptionDto = mapPrescriptionDto(prescription);
    prescriptionDto.setPrescriptionAdviceDtoList(prescriptionAdviceService.prescriptionAdviceDtoListByPrescriptionId(prescriptionId, prescriptionDto));
    prescriptionDto.setPrescriptionVitalDtoList(prescriptionVitalService.prescriptionVitalDtoListByPrescriptionId(prescriptionId, prescriptionDto));
    prescriptionDto.setPrescriptionAllergyDtoList(prescriptionAllergyService.prescriptionAllergyDtoListByPrescriptionId(prescriptionId, prescriptionDto));
    prescriptionDto.setPrescriptionChiefComplaintDtoList(prescriptionChiefComplaintService.prescriptionChiefComplaintDtoListByPrescriptionId(prescriptionId, prescriptionDto));
    prescriptionDto.setPrescriptionChronicDiseaseDtoList(prescriptionChronicDiseaseService.prescriptionChronicDiseaseDtoListByPrescriptionId(prescriptionId, prescriptionDto));
    prescriptionDto.setPrescriptionDiagnosisDtoList(prescriptionDiagnosisService.prescriptionDiagnosisDtoListByPrescriptionId(prescriptionId, prescriptionDto));
    prescriptionDto.setPrescriptionInvestigationDtoList(prescriptionInvestigationService.prescriptionInvestigationDtoListByPrescriptionId(prescriptionId, prescriptionDto));
    prescriptionDto.setPrescriptionPastHistoryDtoList(prescriptionPastHistoryService.prescriptionPastHistoryDtoListByPrescriptionId(prescriptionId, prescriptionDto));
    prescriptionDto.setPrescriptionProcedureDtoList(prescriptionProcedureService.prescriptionProcedureDtoListByPrescriptionId(prescriptionId, prescriptionDto));
    prescriptionDto.setPrescriptionMedicationDoseDtoList(prescriptionMedicationDoseService.prescriptionMedicationDoseDtoListByPrescriptionId(prescriptionId, prescriptionDto));
    return prescriptionDto;
  }
}
