package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.enums.opd_service.AppointmentStatus;
import co.egen.somch.common.enums.opd_service.PrescriptionStatus;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.service.CurrentEmployeeProvider;
import co.egen.somch.common.utill.StringUtil;
import co.egen.somch.opd.controller.request_dto.PrescriptionMedicationSearchDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionSearchDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.proxy.pharmacy_service.dto.MedicineDeliveryDTO;
import co.egen.somch.opd.proxy.pharmacy_service.dto.MedicineDeliveryDetailDTO;
import co.egen.somch.opd.proxy.pharmacy_service.enums.DeliveryStatusEnum;
import co.egen.somch.opd.proxy.pharmacy_service.support.PharmacySupport;
import co.egen.somch.opd.repository.PrescriptionRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.enums.PrescriptionSortKey;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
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
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.opd.service.predicate.PrescriptionPredicateService.getOnePrescriptionPredicate;
import static co.egen.somch.opd.service.predicate.PrescriptionPredicateService.getPrescriptionPredicate;
import static co.egen.somch.opd.service.transform.PrescriptionTransform.*;

@Service
@AllArgsConstructor
public class PrescriptionService {
  private static final String YY = "yy";
  private static final String MM = "MM";
  //todo HOSPITAL_ID will get from env
  public static final String HOSPITAL_ID = "01";
  public static final String PRESCRIPTION_PREFIX = "P";
  public static final String POLICE_CASE_PREFIX = "PC";
  private final AppointmentService appointmentService;
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final PrescriptionRepository prescriptionRepository;
  private final PrescriptionAdviceService prescriptionAdviceService;
  private final PrescriptionVitalService prescriptionVitalService;
  private final PrescriptionAllergyService prescriptionAllergyService;
  private final PrescriptionChiefComplaintService prescriptionChiefComplaintService;
  private final PrescriptionChronicDiseaseService prescriptionChronicDiseaseService;
  private final PrescriptionDiagnosisService prescriptionDiagnosisService;
  private final PrescriptionInvestigationService prescriptionInvestigationService;
  private final PrescriptionPastHistoryService prescriptionPastHistoryService;
  private final PrescriptionProcedureService prescriptionProcedureService;
  private final PrescriptionMedicationService prescriptionMedicationService;
  private final PrescriptionEyeService prescriptionEyeService;
  private final PrescriptionDentalClinicalFindingService prescriptionDentalClinicalFindingService;
  private final PrescriptionDentalTreatmentPlanService prescriptionDentalTreatmentPlanService;
  private final CurrentEmployeeProvider currentEmployeeProvider;

  private final PharmacySupport pharmacySupport;

  @Transactional
  public PrescriptionDto savePrescription(PrescriptionDto prescriptionDto) {
    Prescription prescription = createPrescription(prescriptionDto);
    createPrescriptionChildren(prescription, prescriptionDto);

    appointmentService.updateAppointmentStatus(prescriptionDto.getAppointmentId(), AppointmentStatus.Prescribed);
    this.callMedicineDeliverySave(prescription);  //todo: need to refactor as event with kafka or need to use spring @Async

    return mapPrescriptionDto(prescription);
  }


  public void callMedicineDeliverySave(Prescription prescription) {
    System.out.println("callMedicineDeliverySave calling.......");
    var treatmentList = prescriptionMedicationService.searchPrescriptionMedicationList(
            PrescriptionMedicationSearchDto.builder().prescriptionId(prescription.getId()).build()
    );

    var medicineDeliveryDetailList = treatmentList
            .stream()
            .map(treatment -> {
              return treatment.getPrescriptionMedicationDtoList()
                      .stream()
                      .map(prescriptionMedicationDto -> {
                        return MedicineDeliveryDetailDTO.builder()
                                .medicationType(treatment.getMedicationType())
                                .prescriptionMedicationId(prescriptionMedicationDto.getId())
                                .inventoryItemId(prescriptionMedicationDto.getMedicineId())
                                .inventoryItemName(prescriptionMedicationDto.getMedicineName())
                                .genericId(prescriptionMedicationDto.getGenericId())
                                .genericName(prescriptionMedicationDto.getGenericName())
                                .totalMedicineQuantity(prescriptionMedicationDto.getTotalMedicineQuantity())
                                .medicationSequence(prescriptionMedicationDto.getMedicationSequence())
                                .medicationReferenceId(prescriptionMedicationDto.getReferenceId())
                                .deliveryStatus(DeliveryStatusEnum.PENDING)
                                .build();
                      })
                      .collect(Collectors.toList());
            }).flatMap(List::stream)
            .collect(Collectors.toList());


    var medicineDeliveryDTO = MedicineDeliveryDTO.builder()
            .prescriptionId(prescription.getId())
            .prescriptionNcId(prescription.getPrescriptionNcId())
            .patientId(prescription.getPatientId())
            .patientNcId(prescription.getPatientRegId())
            .patientName(prescription.getPatientName())
            .deliveryStatus(DeliveryStatusEnum.PENDING)
            .medicineDeliveryDetailDTOList(medicineDeliveryDetailList)
            .build();

    pharmacySupport.saveMedicineDelivery(medicineDeliveryDTO);
  }

  @Transactional
  public PrescriptionDto updatePrescriptionById(String id, PrescriptionDto prescriptionDto) {
    Prescription prescription = entityValidationService.validatePrescription(id);
    mapPrescription(prescription, prescriptionDto);
    prescription.setPrescriptionStatus(PrescriptionStatus.Edit);
    prescription = prescriptionRepository.save(prescription);
    updatePrescriptionChildren(prescription, prescriptionDto);
    return mapPrescriptionDto(prescription);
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
      disablePrescriptionMedicationDoseList(prescription);
      disablePrescriptionEye(prescription);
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

  public Page<PrescriptionDto> searchPrescriptionEyePage(PrescriptionSearchDto searchDto) {
    Predicate predicate = getPrescriptionPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PrescriptionSortKey.sortKeyMap);

    final QPrescription qPrescription = QPrescription.prescription;
    final QAppointment ap = new QAppointment("ap");
    final QTicket t = new QTicket("t");
    final QPrescription co = new QPrescription("co");
    final QPrescription rf = new QPrescription("rf");
    final QPrescriptionEye pe = new QPrescriptionEye("pe");
    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(Prescription.class));

    var prescriptionList = querydsl.applySorting(pageable.getSort(), query)
            .from(qPrescription)
            .leftJoin(qPrescription.appointment, ap).fetchJoin()
            .leftJoin(ap.ticket, t).fetchJoin()
            //.leftJoin(qPrescription.prescriptionContinue, co).fetchJoin()
            //.leftJoin(qPrescription.referredPrescription, rf).fetchJoin()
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
    final QPrescription co = new QPrescription("co");
    final QPrescription rf = new QPrescription("rf");
    final QPrescriptionEye pe = new QPrescriptionEye("pe");
    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);

    var prescriptionList = query.from(qPrescription)
            .leftJoin(qPrescription.appointment, ap).fetchJoin()
            .leftJoin(ap.ticket, t).fetchJoin()
//        .leftJoin(qPrescription.prescriptionContinue, co).fetchJoin()
//        .leftJoin(qPrescription.referredPrescription, rf).fetchJoin()
            .leftJoin(qPrescription.prescriptionEye, pe).fetchJoin()
            .where(predicate)
            .where(pe.id.isNotNull())
            .fetch();

    List<PrescriptionDto> resultList = prescriptionList.stream()
            .map(prescription -> mapPrescriptionWithEyeDto(prescription))
            .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  public Page<PrescriptionDto> searchPrescriptionDentalPage(PrescriptionSearchDto searchDto) {
    Predicate predicate = getPrescriptionPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PrescriptionSortKey.sortKeyMap);

    final QPrescription qPrescription = QPrescription.prescription;
    final QAppointment ap = new QAppointment("ap");
    final QTicket t = new QTicket("t");
    final QPrescription co = new QPrescription("co");
    final QPrescription rf = new QPrescription("rf");
    final QPrescriptionDentalClinicalFinding pdcf = new QPrescriptionDentalClinicalFinding("pdcf");
    final QPrescriptionDentalTreatmentPlan pdtp = new QPrescriptionDentalTreatmentPlan("pdtp");
    final JPAQuery<Prescription> queryFinding = new JPAQuery<>(entityManager);
    final JPAQuery<Prescription> queryTreatment = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(Prescription.class));

    var prescriptionDentalClinicalFindingList = querydsl.applySorting(pageable.getSort(), queryFinding)
            .from(qPrescription)
            .leftJoin(qPrescription.appointment, ap).fetchJoin()
            .leftJoin(ap.ticket, t).fetchJoin()
            //.leftJoin(qPrescription.prescriptionContinue, co).fetchJoin()
            //.leftJoin(qPrescription.referredPrescription, rf).fetchJoin()
            .leftJoin(qPrescription.prescriptionDentalClinicalFindingList, pdcf).fetchJoin()
            .where(predicate)
            .where(pdcf.id.isNotNull())
            .limit(pageable.getPageSize())
            .offset(pageable.getOffset())
            .fetch();

    List<String> ids = prescriptionDentalClinicalFindingList.stream().map(prescription -> prescription.getId()).collect(Collectors.toList());

    var prescriptionDentalTreatmentPlanList = querydsl.applySorting(pageable.getSort(), queryTreatment)
            .from(qPrescription)
            .leftJoin(qPrescription.appointment, ap).fetchJoin()
            .leftJoin(ap.ticket, t).fetchJoin()
            //.leftJoin(qPrescription.prescriptionContinue, co).fetchJoin()
            //.leftJoin(qPrescription.referredPrescription, rf).fetchJoin()
            .leftJoin(qPrescription.prescriptionDentalTreatmentPlanList, pdtp).fetchJoin()
            .where(pdtp.id.isNotNull())
            .where(predicate)
//            .where(qPrescription.id.in(ids))
            .fetch();

//    prescriptionDentalTreatmentPlanList.stream().

    List<PrescriptionDto> resultList = prescriptionDentalClinicalFindingList.stream()
            .map(prescription -> mapPrescriptionWithDentalDto(prescription))
            .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, queryFinding.fetchCount());
  }

  public Page<PrescriptionDto> searchPrescriptionDentalList(PrescriptionSearchDto searchDto) {
    Predicate predicate = getPrescriptionPredicate(searchDto);

    final QPrescription qPrescription = QPrescription.prescription;
    final QAppointment ap = new QAppointment("ap");
    final QTicket t = new QTicket("t");
    final QPrescription co = new QPrescription("co");
    final QPrescription rf = new QPrescription("rf");
    final QPrescriptionDentalClinicalFinding pdcf = new QPrescriptionDentalClinicalFinding("pdcf");
    final QPrescriptionDentalTreatmentPlan pdtp = new QPrescriptionDentalTreatmentPlan("pdtp");
    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);

    var prescriptionWithDentalClinicalFindingList = query.from(qPrescription)
            .leftJoin(qPrescription.appointment, ap).fetchJoin()
            .leftJoin(ap.ticket, t).fetchJoin()
//        .leftJoin(qPrescription.prescriptionContinue, co).fetchJoin()
//        .leftJoin(qPrescription.referredPrescription, rf).fetchJoin()
            .leftJoin(qPrescription.prescriptionDentalClinicalFindingList, pdcf).fetchJoin()
            .where(predicate)
            .where(pdcf.id.isNotNull())
            .fetch();

    var prescriptionWithDentalTreatmentPlanList = query.from(qPrescription)
            .leftJoin(qPrescription.appointment, ap).fetchJoin()
            .leftJoin(ap.ticket, t).fetchJoin()
//        .leftJoin(qPrescription.prescriptionContinue, co).fetchJoin()
//        .leftJoin(qPrescription.referredPrescription, rf).fetchJoin()
            .leftJoin(qPrescription.prescriptionDentalTreatmentPlanList, pdtp).fetchJoin()
            .where(predicate)
            .where(pdcf.id.isNotNull())
            .fetch();

    List<PrescriptionDto> resultList = prescriptionWithDentalClinicalFindingList.stream()
            .map(prescription -> mapPrescriptionWithDentalDto(prescription))
            .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

//  public Page<PrescriptionDto> searchPrescriptionDentalTreatmentPlanPage(PrescriptionSearchDto searchDto) {
//    Predicate predicate = getPrescriptionPredicate(searchDto);
//    Pageable pageable = getPageable(searchDto, PrescriptionSortKey.sortKeyMap);
//
//    final QPrescription qPrescription = QPrescription.prescription;
//    final QAppointment ap = new QAppointment("ap");
//    final QTicket t = new QTicket("t");
//    final QPrescription co = new QPrescription("co");
//    final QPrescription rf = new QPrescription("rf");
//    final QPrescriptionDentalTreatmentPlan pdtp = new QPrescriptionDentalTreatmentPlan("pdtp");
//    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);
//    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(Prescription.class));
//
//    var prescriptionList = querydsl.applySorting(pageable.getSort(), query)
//            .from(qPrescription)
//            .leftJoin(qPrescription.appointment, ap).fetchJoin()
//            .leftJoin(ap.ticket, t).fetchJoin()
//            //.leftJoin(qPrescription.prescriptionContinue, co).fetchJoin()
//            //.leftJoin(qPrescription.referredPrescription, rf).fetchJoin()
//            .leftJoin(qPrescription.prescriptionDentalTreatmentPlanList, pdtp).fetchJoin()
//            .where(predicate)
//            .where(pdtp.id.isNotNull())
//            .limit(pageable.getPageSize())
//            .offset(pageable.getOffset())
//            .fetch();
//
//    List<PrescriptionDto> resultList = prescriptionList.stream()
//            .map(prescription -> mapPrescriptionWithDentalTreatmentPlanDto(prescription))
//            .collect(Collectors.toList());
//
//    return new PageImpl<>(resultList, pageable, query.fetchCount());
//  }
//
//  public Page<PrescriptionDto> searchPrescriptionDentalTreatmentPlanList(PrescriptionSearchDto searchDto) {
//    Predicate predicate = getPrescriptionPredicate(searchDto);
//
//    final QPrescription qPrescription = QPrescription.prescription;
//    final QAppointment ap = new QAppointment("ap");
//    final QTicket t = new QTicket("t");
//    final QPrescription co = new QPrescription("co");
//    final QPrescription rf = new QPrescription("rf");
//    final QPrescriptionDentalTreatmentPlan pdtp = new QPrescriptionDentalTreatmentPlan("pdtp");
//    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);
//
//    var prescriptionList = query.from(qPrescription)
//            .leftJoin(qPrescription.appointment, ap).fetchJoin()
//            .leftJoin(ap.ticket, t).fetchJoin()
////        .leftJoin(qPrescription.prescriptionContinue, co).fetchJoin()
////        .leftJoin(qPrescription.referredPrescription, rf).fetchJoin()
//            .leftJoin(qPrescription.prescriptionDentalTreatmentPlanList, pdtp).fetchJoin()
//            .where(predicate)
//            .where(pdtp.id.isNotNull())
//            .fetch();
//
//    List<PrescriptionDto> resultList = prescriptionList.stream()
//            .map(prescription -> mapPrescriptionWithDentalTreatmentPlanDto(prescription))
//            .collect(Collectors.toList());
//
//    return new PageImpl<>(resultList);
//  }

  private String generateNcId(String prefix) {
    //todo: need to implement with distributed lock
    synchronized (this) {
      LocalDate localDate = LocalDate.now();
      String year = localDate.format(DateTimeFormatter.ofPattern(YY));
      String month = localDate.format(DateTimeFormatter.ofPattern(MM));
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
      } else if (POLICE_CASE_PREFIX.equals(prefix)) {
        Prescription data = query.from(prescription)
                .where(prescription.policeCaseNcId.like("%" + prescriptionValue + "%"))
                .orderBy(prescription.policeCaseNcId.desc())
                .fetchFirst();
        if (Objects.nonNull(data)) {
          return data.getPoliceCaseNcId();
        }
      }
      return StringUtils.EMPTY;
    }
  }

  private Prescription createPrescription(PrescriptionDto prescriptionDto) {
    //todo need to update currentEmployeeProvider
    prescriptionDto.setPrescriptionNcId(generateNcId(PRESCRIPTION_PREFIX));
    prescriptionDto.setPrescriptionDate(LocalDateTime.now());
    prescriptionDto.setPrescriptionStatus(PrescriptionStatus.New);
    prescriptionDto.setPrescribedById(currentEmployeeProvider.getCurrentEmployee().getUserId());
    prescriptionDto.setPrescribedByName("Dr. Shaiful Islam"); // todo: currentEmployeeProvider.getCurrentEmployee().getUsername() need the value from security
    prescriptionDto.setAppointmentId(prescriptionDto.getAppointmentDto().getId());
    if (prescriptionDto.getIsPoliceCase()) {
      prescriptionDto.setPoliceCaseNcId(generateNcId(POLICE_CASE_PREFIX));
    }
    Prescription prescription = mapPrescription(prescriptionDto);
    return prescriptionRepository.save(prescription);
  }

  private void createPrescriptionChildren(Prescription prescription, PrescriptionDto prescriptionDto) {
    prescriptionVitalService.savePrescriptionVital(prescription, prescriptionDto.getPrescriptionVitalDtoList());
    prescriptionChiefComplaintService.savePrescriptionChiefComplaint(prescription, prescriptionDto.getPrescriptionChiefComplaintDtoList());
    prescriptionPastHistoryService.savePrescriptionPastHistory(prescription, prescriptionDto.getPrescriptionPastHistoryDtoList());
    prescriptionAdviceService.savePrescriptionAdvice(prescription, prescriptionDto.getPrescriptionAdviceDtoList());
    prescriptionAllergyService.savePrescriptionAllergy(prescription, prescriptionDto.getPrescriptionAllergyDtoList());
    prescriptionDiagnosisService.savePrescriptionDiagnosis(prescription, prescriptionDto.getPrescriptionDiagnosisDtoList());
    prescriptionChronicDiseaseService.savePrescriptionChronicDisease(prescription, prescriptionDto.getPrescriptionChronicDiseaseDtoList());
    prescriptionInvestigationService.savePrescriptionInvestigation(prescription, prescriptionDto.getPrescriptionInvestigationDtoList());
    prescriptionProcedureService.savePrescriptionProcedure(prescription, prescriptionDto.getPrescriptionProcedureDtoList());
    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionMedicationRequestResponseDtoList())) {
      prescriptionMedicationService.savePrescriptionMedication(prescription, prescriptionDto.getPrescriptionMedicationRequestResponseDtoList());
    }
    if (Objects.nonNull(prescriptionDto.getPrescriptionEyeDto())) {
      prescriptionEyeService.savePrescriptionEye(prescription, prescriptionDto.getPrescriptionEyeDto());
    }
    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionDentalClinicalFindingDtoList())) {
      prescriptionDentalClinicalFindingService.savePrescriptionDentalClinicalFinding(prescription, prescriptionDto.getPrescriptionDentalClinicalFindingDtoList());
    }
    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionDentalTreatmentPlanDtoList())) {
      prescriptionDentalTreatmentPlanService.savePrescriptionDentalTreatmentPlan(prescription, prescriptionDto.getPrescriptionDentalTreatmentPlanDtoList());
    }
  }

  private void updatePrescriptionChildren(Prescription prescription, PrescriptionDto prescriptionDto) {
    prescriptionAdviceService.updatePrescriptionAdviceByPrescriptionId(prescription, prescriptionDto.getPrescriptionAdviceDtoList());
    prescriptionVitalService.updatePrescriptionVitalByPrescriptionId(prescription, prescriptionDto.getPrescriptionVitalDtoList());
    prescriptionChiefComplaintService.updatePrescriptionChiefComplaintByPrescriptionId(prescription, prescriptionDto.getPrescriptionChiefComplaintDtoList());
    prescriptionPastHistoryService.updatePrescriptionPastHistoryByPrescriptionId(prescription, prescriptionDto.getPrescriptionPastHistoryDtoList());
    prescriptionAllergyService.updatePrescriptionAllergyByPrescriptionId(prescription, prescriptionDto.getPrescriptionAllergyDtoList());
    prescriptionDiagnosisService.updatePrescriptionDiagnosisByPrescriptionId(prescription, prescriptionDto.getPrescriptionDiagnosisDtoList());
    prescriptionChronicDiseaseService.updatePrescriptionChronicDiseaseByPrescriptionId(prescription, prescriptionDto.getPrescriptionChronicDiseaseDtoList());
    prescriptionInvestigationService.updatePrescriptionInvestigationByPrescriptionId(prescription, prescriptionDto.getPrescriptionInvestigationDtoList());
    prescriptionProcedureService.updatePrescriptionProcedureByPrescriptionId(prescription, prescriptionDto.getPrescriptionProcedureDtoList());
    //todo need to work
    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionMedicationRequestResponseDtoList())) {
      prescriptionMedicationService.savePrescriptionMedication(prescription, prescriptionDto.getPrescriptionMedicationRequestResponseDtoList());
    }
    if (Objects.nonNull(prescriptionDto.getPrescriptionEyeDto())) {
      prescriptionEyeService.updatePrescriptionEye(prescription, prescriptionDto.getPrescriptionEyeDto());
    }
    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionDentalClinicalFindingDtoList())) {
      prescriptionDentalClinicalFindingService.updatePrescriptionDentalClinicalFinding(prescription, prescriptionDto.getPrescriptionDentalClinicalFindingDtoList());
    }
    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionDentalTreatmentPlanDtoList())) {
      prescriptionDentalTreatmentPlanService.updatePrescriptionDentalTreatmentPlan(prescription, prescriptionDto.getPrescriptionDentalTreatmentPlanDtoList());
    }
  }

  private PrescriptionDto prepareResponsePrescriptionDto(String prescriptionId, Prescription prescription) {
    PrescriptionDto prescriptionDto = mapPrescriptionDto(prescription);
    prescriptionDto.setPrescriptionAdviceDtoList(prescriptionAdviceService.prescriptionAdviceDtoListByPrescriptionId(prescriptionId));
    prescriptionDto.setPrescriptionVitalDtoList(prescriptionVitalService.prescriptionVitalDtoListByPrescriptionId(prescriptionId));
    prescriptionDto.setPrescriptionAllergyDtoList(prescriptionAllergyService.prescriptionAllergyDtoListByPrescriptionId(prescriptionId));
    prescriptionDto.setPrescriptionChiefComplaintDtoList(prescriptionChiefComplaintService.prescriptionChiefComplaintDtoListByPrescriptionId(prescriptionId));
    prescriptionDto.setPrescriptionChronicDiseaseDtoList(prescriptionChronicDiseaseService.prescriptionChronicDiseaseDtoListByPrescriptionId(prescriptionId));
    prescriptionDto.setPrescriptionDiagnosisDtoList(prescriptionDiagnosisService.prescriptionDiagnosisDtoListByPrescriptionId(prescriptionId));
    prescriptionDto.setPrescriptionInvestigationDtoList(prescriptionInvestigationService.prescriptionInvestigationDtoListByPrescriptionId(prescriptionId));
    prescriptionDto.setPrescriptionPastHistoryDtoList(prescriptionPastHistoryService.prescriptionPastHistoryDtoListByPrescriptionId(prescriptionId));
    prescriptionDto.setPrescriptionProcedureDtoList(prescriptionProcedureService.prescriptionProcedureDtoListByPrescriptionId(prescriptionId));
    prescriptionDto.setPrescriptionMedicationRequestResponseDtoList(prescriptionMedicationService.prescriptionMedicationDoseDtoByPrescriptionId(prescriptionId));
    if (Objects.nonNull(prescription.getPrescriptionEye())) {
      prescriptionDto.setPrescriptionEyeDto(prescriptionEyeService.getPrescriptionEyeById(prescriptionId));
    }
    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionDentalClinicalFindingDtoList())) {
      prescriptionDto.setPrescriptionDentalClinicalFindingDtoList(prescriptionDentalClinicalFindingService.prescriptionDentalClinicalFindingDtoListByPrescriptionId(prescriptionId));
    }
    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionDentalTreatmentPlanDtoList())) {
      prescriptionDto.setPrescriptionDentalTreatmentPlanDtoList(prescriptionDentalTreatmentPlanService.prescriptionDentalTreatmentPlanDtoListByPrescriptionId(prescriptionId));
    }
    return prescriptionDto;
  }

  private void disablePrescriptionChronicDiseaseList(Prescription prescription) {
    final QPrescriptionChronicDisease pinv = QPrescriptionChronicDisease.prescriptionChronicDisease;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pinv)
            .set(pinv.enabled, false)
            .set(pinv.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getUserId())
            .set(pinv.lastModifiedDate, LocalDateTime.now())
            .where(pinv.prescriptionId.eq(prescription.getId()))
            .execute();
  }

  private void disablePrescriptionAllergyList(Prescription prescription) {
    final QPrescriptionAllergy pinv = QPrescriptionAllergy.prescriptionAllergy;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pinv)
            .set(pinv.enabled, false)
            .set(pinv.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getUserId())
            .set(pinv.lastModifiedDate, LocalDateTime.now())
            .where(pinv.prescriptionId.eq(prescription.getId()))
            .execute();
  }

  private void disablePrescriptionVitalList(Prescription prescription) {
    final QPrescriptionVital pinv = QPrescriptionVital.prescriptionVital;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pinv)
            .set(pinv.enabled, false)
            .set(pinv.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getUserId())
            .set(pinv.lastModifiedDate, LocalDateTime.now())
            .where(pinv.prescriptionId.eq(prescription.getId()))
            .execute();
  }

  private void disablePrescriptionMedicationDoseList(Prescription prescription) {
    final QPrescriptionMedication m = QPrescriptionMedication.prescriptionMedication;
    final QPrescriptionMedicationDose md = QPrescriptionMedicationDose.prescriptionMedicationDose;
    final QPrescriptionDose d = QPrescriptionDose.prescriptionDose;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(m)
            .set(m.enabled, false)
            .set(m.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getUserId())
            .set(m.lastModifiedDate, LocalDateTime.now())
            .where(m.prescriptionId.eq(prescription.getId()))
            .execute();

    jpaQueryFactory.update(md)
            .set(md.enabled, false)
            .set(md.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getUserId())
            .set(md.lastModifiedDate, LocalDateTime.now())
            .where(md.prescriptionId.eq(prescription.getId()))
            .execute();

    jpaQueryFactory.update(d)
            .set(d.enabled, false)
            .set(d.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getUserId())
            .set(d.lastModifiedDate, LocalDateTime.now())
            .where(d.prescriptionId.eq(prescription.getId()))
            .execute();
  }

  private void disablePrescriptionInvestigationList(Prescription prescription) {
    final QPrescriptionInvestigation pinv = QPrescriptionInvestigation.prescriptionInvestigation;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pinv)
            .set(pinv.enabled, false)
            .set(pinv.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getUserId())
            .set(pinv.lastModifiedDate, LocalDateTime.now())
            .where(pinv.prescriptionId.eq(prescription.getId()))
            .execute();
  }

  private void disablePrescriptionPastHistoryList(Prescription prescription) {
    final QPrescriptionPastHistory phis = QPrescriptionPastHistory.prescriptionPastHistory;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(phis)
            .set(phis.enabled, false)
            .set(phis.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getUserId())
            .set(phis.lastModifiedDate, LocalDateTime.now())
            .where(phis.prescriptionId.eq(prescription.getId()))
            .execute();
  }

  private void disablePrescriptionEye(Prescription prescription) {
    final QPrescriptionEye pe = QPrescriptionEye.prescriptionEye;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pe)
            .set(pe.enabled, false)
            .set(pe.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getUserId())
            .set(pe.lastModifiedDate, LocalDateTime.now())
            .where(pe.prescriptionId.eq(prescription.getId()))
            .execute();
  }

  private void disablePrescriptionProcedureList(Prescription prescription) {
    final QPrescriptionProcedure ppro = QPrescriptionProcedure.prescriptionProcedure;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(ppro)
            .set(ppro.enabled, false)
            .set(ppro.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getUserId())
            .set(ppro.lastModifiedDate, LocalDateTime.now())
            .where(ppro.prescriptionId.eq(prescription.getId()))
            .execute();
  }

  private void disablePrescriptionChiefComplaintList(Prescription prescription) {
    final QPrescriptionChiefComplaint pcom = QPrescriptionChiefComplaint.prescriptionChiefComplaint;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pcom)
            .set(pcom.enabled, false)
            .set(pcom.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getUserId())
            .set(pcom.lastModifiedDate, LocalDateTime.now())
            .where(pcom.prescriptionId.eq(prescription.getId()))
            .execute();
  }

  private void disablePrescriptionAdviceList(Prescription prescription) {
    final QPrescriptionAdvice pad = QPrescriptionAdvice.prescriptionAdvice;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pad)
            .set(pad.enabled, false)
            .set(pad.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getUserId())
            .set(pad.lastModifiedDate, LocalDateTime.now())
            .where(pad.prescriptionId.eq(prescription.getId()))
            .execute();
  }

  private void disablePrescriptionDiagnosisList(Prescription prescription) {
    final QPrescriptionDiagnosis pdia = QPrescriptionDiagnosis.prescriptionDiagnosis;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pdia)
            .set(pdia.enabled, false)
            .set(pdia.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getUserId())
            .set(pdia.lastModifiedDate, LocalDateTime.now())
            .where(pdia.prescriptionId.eq(prescription.getId()))
            .execute();
  }

  private void disablePrescription(Prescription prescription) {
    prescription.setEnabled(false);
    prescriptionRepository.save(prescription);
  }
}
