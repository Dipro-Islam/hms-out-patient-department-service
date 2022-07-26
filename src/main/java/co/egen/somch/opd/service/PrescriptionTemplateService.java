package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateDto;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.service.CurrentEmployeeProvider;
import co.egen.somch.opd.controller.request_dto.PrescriptionTemplateSearchDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.QPrescriptionTemplate;
import co.egen.somch.opd.repository.*;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.enums.PrescriptionTemplateSortKey;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.common.utill.PageSortUtil.getSort;
import static co.egen.somch.opd.service.predicate.PrescriptionTemplatePredicateService.getPrescriptionTemplatePredicate;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateAdviceTransform.mapPrescriptionTemplateAdviceList;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateChiefComplaintTransform.mapPrescriptionTemplateChiefComplaintList;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateDiagnosisTransform.mapPrescriptionTemplateDiagnosisList;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateInvestigationTransform.mapPrescriptionTemplateInvestigationList;
import static co.egen.somch.opd.service.transform.PrescriptionTemplatePastHistoryTransform.mapPrescriptionTemplatePastHistoryList;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateProcedureTransform.mapPrescriptionTemplateProcedureList;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateTransform.mapPrescriptionTemplate;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateTransform.mapPrescriptionTemplateDto;


@Service
@AllArgsConstructor
public class PrescriptionTemplateService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final PrescriptionTemplateRepository prescriptionTemplateRepository;
  private final PrescriptionTemplateDiagnosisRepository prescriptionTemplateDiagnosisRepository;
  private final PrescriptionTemplateAdviceRepository prescriptionTemplateAdviceRepository;
  private final PrescriptionTemplateChiefComplaintRepository prescriptionTemplateChiefComplaintRepository;
  private final PrescriptionTemplateDiagnosisService prescriptionTemplateDiagnosisService;
  private final PrescriptionTemplateAdviceService prescriptionTemplateAdviceService;
  private final PrescriptionTemplateChiefComplaintService prescriptionTemplateChiefComplaintService;

  private final PrescriptionTemplateInvestigationService prescriptionTemplateInvestigationService;
  private final PrescriptionTemplatePastHistoryService prescriptionTemplatePastHistoryService;
  private final PrescriptionTemplateProcedureService prescriptionTemplateProcedureService;
  private final PrescriptionTemplateMedicationService prescriptionTemplateMedicationService;

  private final CurrentEmployeeProvider currentEmployeeProvider;
  private final PrescriptionTemplateProcedureRepository prescriptionTemplateProcedureRepository;
  private final PrescriptionTemplatePastHistoryRepository prescriptionTemplatePastHistoryRepository;
  private final PrescriptionTemplateInvestigationRepository prescriptionTemplateInvestigationRepository;

  @Transactional
  public PrescriptionTemplateDto savePrescriptionTemplate(PrescriptionTemplateDto prescriptionTemplateDto) {
    prescriptionTemplateDto.setDoctorId(currentEmployeeProvider.getCurrentEmployee().getUserId());
    PrescriptionTemplate prescriptionTemplate = prescriptionTemplateRepository.save(mapPrescriptionTemplate(prescriptionTemplateDto));
    createPrescriptionTemplateChildren(prescriptionTemplate, prescriptionTemplateDto);
    return mapPrescriptionTemplateDto(prescriptionTemplate);
  }

  @Transactional
  public PrescriptionTemplateDto updatePrescriptionTemplateById(String id, PrescriptionTemplateDto prescriptionTemplateDto) {
    PrescriptionTemplate prescriptionTemplate = entityValidationService.validatePrescriptionTemplate(id);
    mapPrescriptionTemplate(prescriptionTemplate, prescriptionTemplateDto);
    prescriptionTemplate = prescriptionTemplateRepository.save(prescriptionTemplate);
    createPrescriptionTemplateChildren(prescriptionTemplate, prescriptionTemplateDto);
    return mapPrescriptionTemplateDto(prescriptionTemplate);
  }

  @Transactional
  public void disablePrescriptionTemplate(String id) {
    PrescriptionTemplate prescriptionTemplate = entityValidationService.validatePrescriptionTemplate(id);
    if (Objects.nonNull(prescriptionTemplate)) {
      prescriptionTemplate.setEnabled(false);
      prescriptionTemplateRepository.save(prescriptionTemplate);
    }
  }

  public PrescriptionTemplateDto getPrescriptionTemplateById(String id) {
    entityValidationService.validatePrescriptionTemplate(id);

    final QPrescriptionTemplate ts = QPrescriptionTemplate.prescriptionTemplate;
    final JPAQuery<PrescriptionTemplate> query = new JPAQuery<>(entityManager);

    var prescriptionTemplate = query.from(ts)
        .where(ts.enabled.eq(true)
            .and(ts.id.eq(id)))
        .fetchFirst();

    return mapPrescriptionTemplateDto(prescriptionTemplate);
  }

  public Page<PrescriptionTemplateDto> searchPrescriptionTemplatePage(PrescriptionTemplateSearchDto searchDto) {
    searchDto.setDoctorId(currentEmployeeProvider.getCurrentEmployee().getUserId());
    Predicate predicate = getPrescriptionTemplatePredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PrescriptionTemplateSortKey.sortKeyMap);

    final QPrescriptionTemplate ts = QPrescriptionTemplate.prescriptionTemplate;
    final JPAQuery<PrescriptionTemplate> query = new JPAQuery<>(entityManager);

    new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionTemplate.class));
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionTemplate.class));
    var prescriptionTemplateList = querydsl.applySorting(pageable.getSort(), query)
        .from(ts)
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();

    List<PrescriptionTemplateDto> resultList = prescriptionTemplateList.stream()
        .map(prescriptionTemplate -> mapPrescriptionTemplateDto(prescriptionTemplate))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, prescriptionTemplateRepository.count(predicate));
  }

  public Page<PrescriptionTemplateDto> searchPrescriptionTemplateList(PrescriptionTemplateSearchDto searchDto) {
    searchDto.setDoctorId(currentEmployeeProvider.getCurrentEmployee().getUserId());
    Predicate predicate = getPrescriptionTemplatePredicate(searchDto);
    Sort sort = getSort(searchDto, PrescriptionTemplateSortKey.sortKeyMap);

    final QPrescriptionTemplate ts = QPrescriptionTemplate.prescriptionTemplate;
    final JPAQuery<PrescriptionTemplate> query = new JPAQuery<>(entityManager);

    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionTemplate.class));
    var prescriptionTemplateList = querydsl.applySorting(sort, query)
        .from(ts)
        .where(predicate)
        .fetch();

    List<PrescriptionTemplateDto> resultList = prescriptionTemplateList.stream()
        .map(prescriptionTemplate -> mapPrescriptionTemplateDto(prescriptionTemplate))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  public PrescriptionTemplateDto getOnePrescriptionTemplate(PrescriptionTemplateSearchDto searchDto) {
    if (StringUtils.isEmpty(searchDto.getId())) {
      throw new NotFoundException("Invalid request data.");
    }
    PrescriptionTemplate prescriptionTemplate = entityValidationService.validatePrescriptionTemplate(searchDto.getId());
    return prepareResponsePrescriptionTemplateDto(prescriptionTemplate.getId(), prescriptionTemplate);
  }

  private PrescriptionTemplateDto prepareResponsePrescriptionTemplateDto(String prescriptionTemplateId, PrescriptionTemplate prescriptionTemplate) {
    PrescriptionTemplateDto prescriptionTemplateDto = mapPrescriptionTemplateDto(prescriptionTemplate);
    prescriptionTemplateDto.setPrescriptionTemplateDiagnosisDtoList(prescriptionTemplateDiagnosisService.prescriptionTemplateDiagnosisDtoListByPrescriptionTemplateId(prescriptionTemplateId));
    prescriptionTemplateDto.setPrescriptionTemplateAdviceDtoList(prescriptionTemplateAdviceService.prescriptionTemplateAdviceDtoListByPrescriptionTemplateId(prescriptionTemplateId));
    prescriptionTemplateDto.setPrescriptionTemplateChiefComplaintDtoList(prescriptionTemplateChiefComplaintService.prescriptionTemplateChiefComplaintDtoListByPrescriptionId(prescriptionTemplateId));
    prescriptionTemplateDto.setPrescriptionTemplateProcedureDtoList(prescriptionTemplateProcedureService.prescriptionTemplateProcedureDtoListByPrescriptionTemplateId(prescriptionTemplateId));
    prescriptionTemplateDto.setPrescriptionTemplatePastHistoryDtoList(prescriptionTemplatePastHistoryService.prescriptionTemplatePastHistoryDtoListByPrescriptionTemplateId(prescriptionTemplateId));
    prescriptionTemplateDto.setPrescriptionTemplateInvestigationDtoList(prescriptionTemplateInvestigationService.prescriptionTemplateInvestigationDtoListByPrescriptionTemplateId(prescriptionTemplateId));
    prescriptionTemplateDto.setPrescriptionTemplateMedicationRequestResponseDtoList(prescriptionTemplateMedicationService.prescriptionTemplateMedicationDtoListByPrescriptionTemplateId(prescriptionTemplateId));
    return prescriptionTemplateDto;
  }

  private void createPrescriptionTemplateChildren(PrescriptionTemplate prescriptionTemplate, PrescriptionTemplateDto prescriptionTemplateDto) {
    if (!CollectionUtils.isEmpty(prescriptionTemplateDto.getPrescriptionTemplateDiagnosisDtoList())) {
      prescriptionTemplateDiagnosisRepository.saveAll(mapPrescriptionTemplateDiagnosisList(prescriptionTemplate, prescriptionTemplateDto));
    }
    if (!CollectionUtils.isEmpty(prescriptionTemplateDto.getPrescriptionTemplateAdviceDtoList())) {
      prescriptionTemplateAdviceRepository.saveAll(mapPrescriptionTemplateAdviceList(prescriptionTemplate, prescriptionTemplateDto));
    }
    if (!CollectionUtils.isEmpty(prescriptionTemplateDto.getPrescriptionTemplateChiefComplaintDtoList())) {
      prescriptionTemplateChiefComplaintRepository.saveAll(mapPrescriptionTemplateChiefComplaintList(prescriptionTemplate, prescriptionTemplateDto));
    }
    if (!CollectionUtils.isEmpty(prescriptionTemplateDto.getPrescriptionTemplatePastHistoryDtoList())) {
      prescriptionTemplatePastHistoryRepository.saveAll(mapPrescriptionTemplatePastHistoryList(prescriptionTemplate, prescriptionTemplateDto));
    }
    if (!CollectionUtils.isEmpty(prescriptionTemplateDto.getPrescriptionTemplateInvestigationDtoList())) {
      prescriptionTemplateInvestigationRepository.saveAll(mapPrescriptionTemplateInvestigationList(prescriptionTemplate, prescriptionTemplateDto));
    }
    if (!CollectionUtils.isEmpty(prescriptionTemplateDto.getPrescriptionTemplateProcedureDtoList())) {
      prescriptionTemplateProcedureRepository.saveAll(mapPrescriptionTemplateProcedureList(prescriptionTemplate, prescriptionTemplateDto));
    }
//    if (!CollectionUtils.isEmpty(prescriptionDto.getPrescriptionMedicationDoseDtoList())) {
//      List<PrescriptionMedicationDoseDto> prescriptionMedicationDoseDtoList = prescriptionDto.getPrescriptionMedicationDoseDtoList();
//      for (PrescriptionMedicationDoseDto prescriptionMedicationDoseDto : prescriptionMedicationDoseDtoList) {
//        MedicationType medicationType = prescriptionMedicationDoseDto.getPrescriptionMedicationDto().getMedicationType();
//        if (MedicationType.SINGLE_MEDICATION_SINGLE_DOSE.equals(medicationType)) {
//          saveMedicationDoseWithSingleMedicationAndDose(prescription, prescriptionMedicationDoseDto);
//        } else if (MedicationType.MULTI_MEDICATION_SINGLE_DOSE.equals(medicationType)) {
//          saveMedicationDoseWithMultipleMedication(prescription, prescriptionMedicationDoseDtoList, prescriptionMedicationDoseDto.getPrescriptionMedicationDto());
//        } else if (MedicationType.SINGLE_MEDICATION_MULTI_DOSE.equals(medicationType)) {
//          saveMedicationDoseWithMultipleDose(prescription, prescriptionMedicationDoseDtoList, prescriptionMedicationDoseDto.getPrescriptionDoseDto());
//        }
//      }
//    }
  }
}
