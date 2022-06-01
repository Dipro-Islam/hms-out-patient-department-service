package co.egen.somch.opd.service;

import co.egen.somch.common.utill.StringUtil;
import co.egen.somch.opd.controller.request_dto.PrescriptionSearchDto;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.QAppointment;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.repository.PrescriptionRepository;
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

  @Transactional
  public PrescriptionDto savePrescription(PrescriptionDto prescriptionDto) {
    prescriptionDto.setPrescriptionNcId(generatePrescriptionNcId());
    Prescription prescription = preparePrescription(Prescription.builder(), prescriptionDto);
    prescription = prescriptionRepository.save(prescription);
    return preparePrescriptionDto(prescription);
  }

  @Transactional
  public PrescriptionDto updatePrescriptionById(String id, PrescriptionDto prescriptionDto) {
    Prescription prescription = entityValidationService.validatePrescription(id);
    preparePrescription(prescription, prescriptionDto);
    return PrescriptionTransform.preparePrescriptionDto(prescriptionRepository.save(prescription), PrescriptionDto.builder());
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

    return PrescriptionTransform.preparePrescriptionDto(prescription, PrescriptionDto.builder());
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
        .map(prescription -> PrescriptionTransform.preparePrescriptionDto(prescription, PrescriptionDto.builder()))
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
        .map(prescription -> PrescriptionTransform.preparePrescriptionDto(prescription, PrescriptionDto.builder()))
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

  private PrescriptionDto preparePrescriptionDto(Prescription prescription) {
    PrescriptionDto responseDto = PrescriptionTransform.preparePrescriptionDto(prescription, PrescriptionDto.builder());
    PrescriptionDto parentDto = PrescriptionTransform.preparePrescriptionDto(prescription, PrescriptionDto.builder());
    responseDto.setPrescriptionAdviceList(preparePrescriptionAdviceDtos(prescription, parentDto));
    responseDto.setPrescriptionVitalList(preparePrescriptionVitalDtos(prescription, parentDto));
    responseDto.setPrescriptionAllergyList(preparePrescriptionAllergyDtos(prescription, parentDto));
    responseDto.setPrescriptionChiefComplaintList(preparePrescriptionChiefComplaintDtos(prescription, parentDto));
    responseDto.setPrescriptionChronicDiseaseList(preparePrescriptionChronicDiseaseDtos(prescription, parentDto));
    responseDto.setPrescriptionDiagnosisList(preparePrescriptionDiagnosisDtos(prescription, parentDto));
    responseDto.setPrescriptionDoseList(preparePrescriptionDoseDtos(prescription, parentDto));
    responseDto.setPrescriptionInvestigationList(preparePrescriptionInvestigationDtos(prescription, parentDto));
    responseDto.setPrescriptionMedicationList(preparePrescriptionMedicationDtos(prescription, parentDto));
    responseDto.setPrescriptionPastHistoryList(preparePrescriptionPastHistoryDtos(prescription, parentDto));
    responseDto.setPrescriptionProcedureList(preparePrescriptionProcedureDtos(prescription, parentDto));
    return responseDto;
  }
}
