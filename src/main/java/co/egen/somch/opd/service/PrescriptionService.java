package co.egen.somch.opd.service;

import co.egen.somch.common.utill.StringUtil;
import co.egen.somch.opd.controller.request_dto.PrescriptionSearchDto;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.repository.*;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.enums.PrescriptionSortKey;
import co.egen.somch.opd.service.transform.PrescriptionTransform;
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
    return PrescriptionTransform.mapPrescriptionDto(prescriptionRepository.save(prescription));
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

    final QPrescription p = QPrescription.prescription;
    final QAppointment ap = new QAppointment("ap");
    final QPrescription co = new QPrescription("co");
    final QPrescription rf = new QPrescription("rf");
    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);

    var prescription = query.from(p)
        .leftJoin(p.appointment, ap)
        .leftJoin(p.prescriptionContinue, co)
        .leftJoin(p.referredPrescription, rf)
        .where(p.enabled.eq(true)
            .and(p.id.eq(id)))
        .fetchFirst();

    final QPrescriptionAdvice pad = QPrescriptionAdvice.prescriptionAdvice;
    final JPAQuery<PrescriptionAdvice> adviceQuery = new JPAQuery<>(entityManager);
    var prescriptionAdviceList = adviceQuery.from(pad)
        .leftJoin(pad.prescription, p)
        .where(pad.enabled.eq(true)
            .and(pad.prescriptionId.eq(id)))
        .fetch();
    prescription.setPrescriptionAdviceList(prescriptionAdviceList);

    final QPrescriptionVital pv = QPrescriptionVital.prescriptionVital;
    final JPAQuery<PrescriptionVital> vitalQuery = new JPAQuery<>(entityManager);
    var prescriptionVitalList = vitalQuery.from(pv)
        .leftJoin(pv.prescription, p)
        .where(pv.enabled.eq(true)
            .and(pv.prescriptionId.eq(id)))
        .fetch();
    prescription.setPrescriptionVitalList(prescriptionVitalList);

//    final QPrescriptionAllergy pal = QPrescriptionAllergy.prescriptionAllergy;
//    final JPAQuery<PrescriptionAllergy> allergyQuery = new JPAQuery<>(entityManager);
//    var prescriptionVitalList = allergyQuery.from(pad)
//        .leftJoin(pv.prescription, p)
//        .where(pv.enabled.eq(true)
//            .and(pv.prescriptionId.eq(id)))
//        .fetch();
//    prescription.setPrescriptionVitalList(prescriptionVitalList);

    return preparePrescriptionDto(prescription);
  }

  public Page<PrescriptionDto> searchPrescriptionPage(PrescriptionSearchDto searchDto) {
    Predicate predicate = getPrescriptionPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PrescriptionSortKey.sortKeyMap);

    final QPrescription p = QPrescription.prescription;
    final QAppointment ap = new QAppointment("ap");
    final QPrescription co = new QPrescription("co");
    final QPrescription rf = new QPrescription("rf");
    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(Prescription.class));
    var prescriptionList = querydsl.applySorting(pageable.getSort(), query)
        .from(p)
        .leftJoin(p.appointment, ap)
        .leftJoin(p.prescriptionContinue, co)
        .leftJoin(p.referredPrescription, rf)
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();

    List<PrescriptionDto> resultList = prescriptionList.stream()
        .map(prescription -> preparePrescriptionDto(prescription))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<PrescriptionDto> searchPrescriptionList(PrescriptionSearchDto searchDto) {
    Predicate predicate = getPrescriptionPredicate(searchDto);

    final QPrescription p = QPrescription.prescription;
    final QAppointment ap = new QAppointment("ap");
    final QPrescription co = new QPrescription("co");
    final QPrescription rf = new QPrescription("rf");
    final JPAQuery<Prescription> query = new JPAQuery<>(entityManager);

    var prescriptionList = query.from(p)
        .leftJoin(p.appointment, ap)
        .leftJoin(p.prescriptionContinue, co)
        .leftJoin(p.referredPrescription, rf)
        .where(predicate)
        .fetch();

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

  private Prescription createPrescription(PrescriptionDto prescriptionDto){
    prescriptionDto.setPrescriptionNcId(generatePrescriptionNcId());
    Prescription prescription = mapPrescription(prescriptionDto);
    return prescriptionRepository.save(prescription);
  }

  private void createPrescriptionChildren(Prescription prescription, PrescriptionDto prescriptionDto) {
    prescription.setPrescriptionAdviceList(prescriptionAdviceRepository.saveAll(mapPrescriptionAdvices(prescription, prescriptionDto)));
    prescription.setPrescriptionVitalList(prescriptionVitalRepository.saveAll(mapPrescriptionVitals(prescription, prescriptionDto)));
    prescription.setPrescriptionAllergyList(prescriptionAllergyRepository.saveAll(mapPrescriptionAllergys(prescription, prescriptionDto)));
    prescription.setPrescriptionChiefComplaintList(prescriptionChiefComplaintRepository.saveAll(mapPrescriptionChiefComplaints(prescription, prescriptionDto)));
    prescription.setPrescriptionChronicDiseaseList(prescriptionChronicDiseaseRepository.saveAll(mapPrescriptionChronicDiseases(prescription, prescriptionDto)));
    prescription.setPrescriptionDiagnosisList(prescriptionDiagnosisRepository.saveAll(mapPrescriptionDiagnosis(prescription, prescriptionDto)));
    prescription.setPrescriptionDoseList(prescriptionDoseRepository.saveAll(mapPrescriptionDoses(prescription, prescriptionDto)));
    prescription.setPrescriptionInvestigationList(prescriptionInvestigationRepository.saveAll(mapPrescriptionInvestigations(prescription, prescriptionDto)));
    prescription.setPrescriptionMedicationList(prescriptionMedicationRepository.saveAll(mapPrescriptionMedications(prescription, prescriptionDto)));
    prescription.setPrescriptionPastHistoryList(prescriptionPastHistoryRepository.saveAll(mapPrescriptionPastHistories(prescription, prescriptionDto)));
    prescription.setPrescriptionProcedureList(prescriptionProcedureRepository.saveAll(mapPrescriptionProcedures(prescription, prescriptionDto)));
  }

  private PrescriptionDto preparePrescriptionDto(Prescription prescription) {
    PrescriptionDto responseDto = mapPrescriptionDto(prescription);
    PrescriptionDto parentDto = mapPrescriptionDto(prescription);
    responseDto.setPrescriptionAdviceDtoList(mapPrescriptionAdviceDtos(prescription, parentDto));
    responseDto.setPrescriptionVitalDtoList(mapPrescriptionVitalDtos(prescription, parentDto));
    responseDto.setPrescriptionAllergyDtoList(mapPrescriptionAllergyDtos(prescription, parentDto));
    responseDto.setPrescriptionChiefComplaintDtoList(mapPrescriptionChiefComplaintDtos(prescription, parentDto));
    responseDto.setPrescriptionChronicDiseaseDtoList(mapPrescriptionChronicDiseaseDtos(prescription, parentDto));
    responseDto.setPrescriptionDiagnosisDtoList(mapPrescriptionDiagnosisDtos(prescription, parentDto));
    responseDto.setPrescriptionDoseDtoList(mapPrescriptionDoseDtos(prescription, parentDto));
    responseDto.setPrescriptionInvestigationDtoList(mapPrescriptionInvestigationDtos(prescription, parentDto));
    responseDto.setPrescriptionMedicationDtoList(mapPrescriptionMedicationDtos(prescription, parentDto));
    responseDto.setPrescriptionPastHistoryDtoList(mapPrescriptionPastHistoryDtos(prescription, parentDto));
    responseDto.setPrescriptionProcedureDtoList(mapPrescriptionProcedureDtos(prescription, parentDto));
    return responseDto;
  }
}
