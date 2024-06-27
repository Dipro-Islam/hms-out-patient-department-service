package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.*;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.common.utill.TransformUtil;
import co.egen.somch.opd.controller.request_dto.PrescriptionTemplateSearchDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.entity.QPrescriptionTemplate;
import co.egen.somch.opd.entity.QPrescriptionTemplateAdvice;
import co.egen.somch.opd.entity.QPrescriptionTemplateChiefComplaint;
import co.egen.somch.opd.entity.QPrescriptionTemplateDiagnosis;
import co.egen.somch.opd.entity.QPrescriptionTemplateInvestigation;
import co.egen.somch.opd.entity.QPrescriptionTemplatePastHistory;
import co.egen.somch.opd.entity.QPrescriptionTemplateProcedure;
import co.egen.somch.opd.entity.QPrescriptionTemplateTreatment;
import co.egen.somch.opd.repository.*;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.enums.PrescriptionTemplateSortKey;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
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
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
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
  private final PrescriptionTemplateDentalFindingRepository prescriptionTemplateDentalFindingRepository;
  private final PrescriptionTemplateDentalFindingDetailRepository prescriptionTemplateDentalFindingDetailRepository;
  private final PrescriptionTemplateDiagnosisService prescriptionTemplateDiagnosisService;
  private final PrescriptionTemplateAdviceService prescriptionTemplateAdviceService;
  private final PrescriptionTemplateAllergyService prescriptionTemplateAllergyService;
  private final PrescriptionTemplateChronicDiseaseService prescriptionTemplateChronicDiseaseService;
  private final PrescriptionTemplateMedicalHistoryService prescriptionTemplateMedicalHistoryService;
  private final PrescriptionTemplateChiefComplaintService prescriptionTemplateChiefComplaintService;

  private final PrescriptionTemplateInvestigationService prescriptionTemplateInvestigationService;
  private final PrescriptionTemplatePastHistoryService prescriptionTemplatePastHistoryService;
  private final PrescriptionTemplateProcedureService prescriptionTemplateProcedureService;
  private final PrescriptionTemplateTreatmentService prescriptionTemplateTreatmentService;
  private final PrescriptionTemplateTherapyService prescriptionTemplateTherapyService;
  private final PrescriptionTemplateDentalFindingService prescriptionTemplateDentalFindingService;
  private final PrescriptionTemplateDentalTreatmentPlanService prescriptionTemplateDentalTreatmentPlanService;

  private final CurrentEmployeeProvider currentEmployeeProvider;

  @org.springframework.transaction.annotation.Transactional
  public PrescriptionTemplateDto savePrescriptionTemplate(PrescriptionTemplateDto prescriptionTemplateDto) {
    prescriptionTemplateDto.setPrescribedById(currentEmployeeProvider.getCurrentEmployee().getId());
    prescriptionTemplateDto.setPrescribedByName(currentEmployeeProvider.getCurrentEmployee().getFullName());
    PrescriptionTemplate prescriptionTemplate = prescriptionTemplateRepository.save(mapPrescriptionTemplate(prescriptionTemplateDto));
    createPrescriptionTemplateChildren(prescriptionTemplate, prescriptionTemplateDto);
    return mapPrescriptionTemplateDto(prescriptionTemplate);
  }

  @org.springframework.transaction.annotation.Transactional
  public PrescriptionTemplateDto updatePrescriptionTemplateById(String id, PrescriptionTemplateDto prescriptionTemplateDto) {
    PrescriptionTemplate prescriptionTemplate = entityValidationService.validatePrescriptionTemplate(id);
    mapPrescriptionTemplate(prescriptionTemplate, prescriptionTemplateDto);
    prescriptionTemplate = prescriptionTemplateRepository.save(prescriptionTemplate);
    updatePrescriptionTemplateChildren(prescriptionTemplate, prescriptionTemplateDto);
    return mapPrescriptionTemplateDto(prescriptionTemplate);
  }

  @org.springframework.transaction.annotation.Transactional
  public void disablePrescriptionTemplate(String id) {
    PrescriptionTemplate prescriptionTemplate = entityValidationService.validatePrescriptionTemplate(id);
    if (Objects.nonNull(prescriptionTemplate)) {
      disablePrescriptionTemplate(prescriptionTemplate);
      disablePrescriptionTemplateDiagnosisList(prescriptionTemplate);
      disablePrescriptionTemplateAdviceList(prescriptionTemplate);
      disablePrescriptionTemplateChiefComplaintList(prescriptionTemplate);
      disablePrescriptionTemplateProcedureList(prescriptionTemplate);
      disablePrescriptionTemplatePastHistoryList(prescriptionTemplate);
      disablePrescriptionTemplateInvestigationList(prescriptionTemplate);
      disablePrescriptionTemplateTreatmentList(prescriptionTemplate);
      disablePrescriptionTemplateMedicalHistoryList(prescriptionTemplate);
      disablePrescriptionTemplateTherapyList(prescriptionTemplate);
    }
  }

  public PrescriptionTemplateDto getPrescriptionTemplateById(String id) {
    PrescriptionTemplate prescriptionTemplate = entityValidationService.validatePrescriptionTemplate(id);
    if (Objects.nonNull(prescriptionTemplate) && prescriptionTemplate.getEnabled()) {
      return mapPrescriptionTemplateDto(prescriptionTemplate);
    }
    throw new NotFoundException("Invalid request data.");
  }

  public Page<PrescriptionTemplateDto> searchPrescriptionTemplatePage(PrescriptionTemplateSearchDto searchDto) {
    searchDto.setPrescribedById(currentEmployeeProvider.getCurrentEmployee().getId());
    searchDto.setPrescribedByName(currentEmployeeProvider.getCurrentEmployee().getFullName());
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
    searchDto.setPrescribedById(currentEmployeeProvider.getCurrentEmployee().getId());
    searchDto.setPrescribedByName(currentEmployeeProvider.getCurrentEmployee().getFullName());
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
      throw new UserInformException("no template id");
    }
    PrescriptionTemplate prescriptionTemplate = entityValidationService.validatePrescriptionTemplate(searchDto.getId());
    if (Objects.nonNull(prescriptionTemplate) && prescriptionTemplate.getEnabled()) {
      return prepareResponsePrescriptionTemplateDto(prescriptionTemplate.getId(), prescriptionTemplate);
    }
    throw new UserInformException("Invalid request data.");
  }

  public PrescriptionTemplateDto prepareResponsePrescriptionTemplateDto(String prescriptionTemplateId, PrescriptionTemplate prescriptionTemplate) {
    PrescriptionTemplateDto prescriptionTemplateDto = mapPrescriptionTemplateDto(prescriptionTemplate);
    prescriptionTemplateDto.setPrescriptionTemplateDiagnosisDtoList(prescriptionTemplateDiagnosisService.prescriptionTemplateDiagnosisDtoListByPrescriptionTemplateId(prescriptionTemplateId));
    prescriptionTemplateDto.setPrescriptionTemplateAdviceDtoList(prescriptionTemplateAdviceService.prescriptionTemplateAdviceDtoListByPrescriptionTemplateId(prescriptionTemplateId));
    prescriptionTemplateDto.setPrescriptionTemplateChiefComplaintDtoList(prescriptionTemplateChiefComplaintService.prescriptionTemplateChiefComplaintDtoListByPrescriptionId(prescriptionTemplateId));
    prescriptionTemplateDto.setPrescriptionTemplateProcedureDtoList(prescriptionTemplateProcedureService.prescriptionTemplateProcedureDtoListByPrescriptionTemplateId(prescriptionTemplateId));
    prescriptionTemplateDto.setPrescriptionTemplatePastHistoryDtoList(prescriptionTemplatePastHistoryService.prescriptionTemplatePastHistoryDtoListByPrescriptionTemplateId(prescriptionTemplateId));
    prescriptionTemplateDto.setPrescriptionTemplateInvestigationDtoList(prescriptionTemplateInvestigationService.prescriptionTemplateInvestigationDtoListByPrescriptionTemplateId(prescriptionTemplateId));
    prescriptionTemplateDto.setPrescriptionTemplateChronicDiseaseDtoList(prescriptionTemplateChronicDiseaseService.prescriptionTemplateChronicDiseaseDtoListByPrescriptionId(prescriptionTemplateId));
    prescriptionTemplateDto.setPrescriptionTemplateAllergyDtoList(prescriptionTemplateAllergyService.prescriptionTemplateAllergyDtoListByPrescriptionId(prescriptionTemplateId));
    prescriptionTemplateDto.setPrescriptionTemplateTreatmentDtoList(prescriptionTemplateTreatmentService.prescriptionTemplateTreatmentDtoListByPrescriptionTemplateId(prescriptionTemplateId));
    prescriptionTemplateDto.setPrescriptionTemplateMedicalHistoryDtoList(prescriptionTemplateMedicalHistoryService.prescriptionTemplateMedicalHistoryDtoListByPrescriptionId(prescriptionTemplateId));
    prescriptionTemplateDto.setPrescriptionTemplateTherapyDtoList(prescriptionTemplateTherapyService.prescriptionTemplateTherapyDtoListByPrescriptionTemplateId(prescriptionTemplateId));
    prescriptionTemplateDto.setPrescriptionTemplateDentalTreatmentPlanDtoList(prescriptionTemplateDentalTreatmentPlanService.prescriptionTemplateDentalTreatmentPlanDtoListByPrescriptionTemplateId(prescriptionTemplateId));
    prescriptionTemplateDto.setPrescriptionTemplateDentalFindingDtoList(prescriptionTemplateDentalFindingService.prescriptionTemplateDentalFindingDtoListByPrescriptionId(prescriptionTemplateId));
    return prescriptionTemplateDto;
  }

  @org.springframework.transaction.annotation.Transactional
  public void createPrescriptionTemplateChildren(PrescriptionTemplate prescriptionTemplate, PrescriptionTemplateDto prescriptionTemplateDto) {
    prescriptionTemplateAdviceService.savePrescriptionTemplateAdvice(prescriptionTemplate, prescriptionTemplateDto.getPrescriptionTemplateAdviceDtoList());
    prescriptionTemplateDiagnosisService.savePrescriptionTemplateDiagnosis(prescriptionTemplate, prescriptionTemplateDto.getPrescriptionTemplateDiagnosisDtoList());
    prescriptionTemplateChiefComplaintService.savePrescriptionTemplateChiefComplaint(prescriptionTemplate, prescriptionTemplateDto.getPrescriptionTemplateChiefComplaintDtoList());
    prescriptionTemplatePastHistoryService.savePrescriptionTemplatePastHistory(prescriptionTemplate, prescriptionTemplateDto.getPrescriptionTemplatePastHistoryDtoList());
    prescriptionTemplateInvestigationService.savePrescriptionTemplateInvestigation(prescriptionTemplate, prescriptionTemplateDto.getPrescriptionTemplateInvestigationDtoList());
    prescriptionTemplateProcedureService.savePrescriptionTemplateProcedure(prescriptionTemplate, prescriptionTemplateDto.getPrescriptionTemplateProcedureDtoList());
    prescriptionTemplateAllergyService.savePrescriptionTemplateAllergy(prescriptionTemplate, prescriptionTemplateDto.getPrescriptionTemplateAllergyDtoList());
    prescriptionTemplateChronicDiseaseService.savePrescriptionTemplateChronicDisease(prescriptionTemplate, prescriptionTemplateDto.getPrescriptionTemplateChronicDiseaseDtoList());
    prescriptionTemplateMedicalHistoryService.savePrescriptionTemplateMedicalHistory(prescriptionTemplate, prescriptionTemplateDto.getPrescriptionTemplateMedicalHistoryDtoList());

    if (!CollectionUtils.isEmpty(prescriptionTemplateDto.getPrescriptionTemplateTreatmentDtoList())) {
      prescriptionTemplateTreatmentService.savePrescriptionTemplateTreatment(prescriptionTemplate, prescriptionTemplateDto.getPrescriptionTemplateTreatmentDtoList());
    }
    if (!CollectionUtils.isEmpty(prescriptionTemplateDto.getPrescriptionTemplateTherapyDtoList())) {
      prescriptionTemplateTherapyService.savePrescriptionTemplateTherapy(prescriptionTemplate, prescriptionTemplateDto.getPrescriptionTemplateTherapyDtoList());
    }
    if (!CollectionUtils.isEmpty(prescriptionTemplateDto.getPrescriptionTemplateDentalTreatmentPlanDtoList())) {
      List<PrescriptionTemplateDentalTreatmentPlan> prescriptionTemplateDentalTreatmentPlanList = toPrescriptionTemplateDentalTreatmentPlanList(prescriptionTemplate,prescriptionTemplateDto.getPrescriptionTemplateDentalTreatmentPlanDtoList());
      prescriptionTemplateDentalTreatmentPlanService.savePrescriptionTemplateDentalTreatmentPlan(prescriptionTemplateDentalTreatmentPlanList);
    }
    if (!CollectionUtils.isEmpty(prescriptionTemplateDto.getPrescriptionTemplateDentalFindingDtoList())) {
      List<PrescriptionTemplateDentalFinding> prescriptionTemplateDentalFindingList = toPrescriptionTemplateDentalFindingList(prescriptionTemplate, prescriptionTemplateDto.getPrescriptionTemplateDentalFindingDtoList());
      List<PrescriptionTemplateDentalFinding> prescriptionTemplateDentalFindingListSaved = prescriptionTemplateDentalFindingRepository.saveAll(prescriptionTemplateDentalFindingList);
      List<PrescriptionTemplateDentalFinding> prescriptionTemplateDentalFindingListSavedWithDetail = toPrescriptionTemplateDentalFindingListWithDetail(
        prescriptionTemplateDentalFindingListSaved, prescriptionTemplateDto.getPrescriptionTemplateDentalFindingDtoList());
      this.prescriptionTemplateDentalFindingDetailRepository.saveAll(prescriptionTemplateDentalFindingListSavedWithDetail.stream()
          .filter(e -> !CollectionUtils.isEmpty(e.getPrescriptionTemplateDentalFindingDetailList()))
          .map(e -> e.getPrescriptionTemplateDentalFindingDetailList())
          .flatMap(List::stream)
          .collect(Collectors.toList()));
    }
  }

  @org.springframework.transaction.annotation.Transactional
  public void updatePrescriptionTemplateChildren(PrescriptionTemplate prescriptionTemplate, PrescriptionTemplateDto prescriptionTemplateDto) {
    prescriptionTemplateAdviceService.updatePrescriptionTemplateAdvice(prescriptionTemplate, prescriptionTemplateDto.getPrescriptionTemplateAdviceDtoList());
    prescriptionTemplateDiagnosisService.updatePrescriptionTemplateDiagnosis(prescriptionTemplate, prescriptionTemplateDto.getPrescriptionTemplateDiagnosisDtoList());
    prescriptionTemplateChiefComplaintService.updatePrescriptionTemplateChiefComplaint(prescriptionTemplate, prescriptionTemplateDto.getPrescriptionTemplateChiefComplaintDtoList());
    prescriptionTemplatePastHistoryService.updatePrescriptionTemplatePastHistory(prescriptionTemplate, prescriptionTemplateDto.getPrescriptionTemplatePastHistoryDtoList());
    prescriptionTemplateInvestigationService.updatePrescriptionTemplateInvestigation(prescriptionTemplate, prescriptionTemplateDto.getPrescriptionTemplateInvestigationDtoList());
    prescriptionTemplateProcedureService.updatePrescriptionTemplateProcedure(prescriptionTemplate, prescriptionTemplateDto.getPrescriptionTemplateProcedureDtoList());
    prescriptionTemplateAllergyService.updatePrescriptionTemplateAllergy(prescriptionTemplate, prescriptionTemplateDto.getPrescriptionTemplateAllergyDtoList());
    prescriptionTemplateChronicDiseaseService.updatePrescriptionTemplateChronicDisease(prescriptionTemplate, prescriptionTemplateDto.getPrescriptionTemplateChronicDiseaseDtoList());
    prescriptionTemplateMedicalHistoryService.updatePrescriptionTemplateMedicalHistory(prescriptionTemplate, prescriptionTemplateDto.getPrescriptionTemplateMedicalHistoryDtoList());

    //todo work on this
    if (!CollectionUtils.isEmpty(prescriptionTemplateDto.getPrescriptionTemplateTreatmentDtoList())) {
      prescriptionTemplateTreatmentService.savePrescriptionTemplateTreatment(prescriptionTemplate,
        prescriptionTemplateDto.getPrescriptionTemplateTreatmentDtoList());
    }
  }

  @org.springframework.transaction.annotation.Transactional
  public void disablePrescriptionTemplateTreatmentList(PrescriptionTemplate prescriptionTemplate) {
    final QPrescriptionTemplateTreatment qPrescriptionTemplateTreatment = QPrescriptionTemplateTreatment.prescriptionTemplateTreatment;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(qPrescriptionTemplateTreatment)
      .set(qPrescriptionTemplateTreatment.enabled, false)
      .set(qPrescriptionTemplateTreatment.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(qPrescriptionTemplateTreatment.lastModifiedDate, LocalDateTime.now())
      .where(qPrescriptionTemplateTreatment.prescriptionTemplateId.eq(prescriptionTemplate.getId()))
      .execute();
  }

  @org.springframework.transaction.annotation.Transactional
  public void disablePrescriptionTemplateInvestigationList(PrescriptionTemplate prescriptionTemplate) {
    final QPrescriptionTemplateInvestigation pinv = QPrescriptionTemplateInvestigation.prescriptionTemplateInvestigation;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pinv)
      .set(pinv.enabled, false)
      .set(pinv.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(pinv.lastModifiedDate, LocalDateTime.now())
      .where(pinv.prescriptionTemplateId.eq(prescriptionTemplate.getId()))
      .execute();
  }

  @org.springframework.transaction.annotation.Transactional
  public void disablePrescriptionTemplatePastHistoryList(PrescriptionTemplate prescriptionTemplate) {
    final QPrescriptionTemplatePastHistory phis = QPrescriptionTemplatePastHistory.prescriptionTemplatePastHistory;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(phis)
      .set(phis.enabled, false)
      .set(phis.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(phis.lastModifiedDate, LocalDateTime.now())
      .where(phis.prescriptionTemplateId.eq(prescriptionTemplate.getId()))
      .execute();
  }
  @org.springframework.transaction.annotation.Transactional
  public void disablePrescriptionTemplateMedicalHistoryList(PrescriptionTemplate prescriptionTemplate) {
    final QPrescriptionTemplateMedicalHistory pmhis = QPrescriptionTemplateMedicalHistory.prescriptionTemplateMedicalHistory;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pmhis)
      .set(pmhis.enabled, false)
      .set(pmhis.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(pmhis.lastModifiedDate, LocalDateTime.now())
      .where(pmhis.prescriptionTemplateId.eq(prescriptionTemplate.getId()))
      .execute();
  }

  @org.springframework.transaction.annotation.Transactional
  public void disablePrescriptionTemplateTherapyList(PrescriptionTemplate prescriptionTemplate) {
    final QPrescriptionTemplateTherapy pTherapy = QPrescriptionTemplateTherapy.prescriptionTemplateTherapy;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pTherapy)
      .set(pTherapy.enabled, false)
      .set(pTherapy.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(pTherapy.lastModifiedDate, LocalDateTime.now())
      .where(pTherapy.prescriptionTemplateId.eq(prescriptionTemplate.getId()))
      .execute();
  }


  @org.springframework.transaction.annotation.Transactional
  public void disablePrescriptionTemplateProcedureList(PrescriptionTemplate prescriptionTemplate) {
    final QPrescriptionTemplateProcedure ppro = QPrescriptionTemplateProcedure.prescriptionTemplateProcedure;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(ppro)
      .set(ppro.enabled, false)
      .set(ppro.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(ppro.lastModifiedDate, LocalDateTime.now())
      .where(ppro.prescriptionTemplateId.eq(prescriptionTemplate.getId()))
      .execute();
  }

  @org.springframework.transaction.annotation.Transactional
  public void disablePrescriptionTemplateChiefComplaintList(PrescriptionTemplate prescriptionTemplate) {
    final QPrescriptionTemplateChiefComplaint pcom = QPrescriptionTemplateChiefComplaint.prescriptionTemplateChiefComplaint;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pcom)
      .set(pcom.enabled, false)
      .set(pcom.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(pcom.lastModifiedDate, LocalDateTime.now())
      .where(pcom.prescriptionTemplateId.eq(prescriptionTemplate.getId()))
      .execute();
  }

  @org.springframework.transaction.annotation.Transactional
  public void disablePrescriptionTemplateAdviceList(PrescriptionTemplate prescriptionTemplate) {
    final QPrescriptionTemplateAdvice pad = QPrescriptionTemplateAdvice.prescriptionTemplateAdvice;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pad)
      .set(pad.enabled, false)
      .set(pad.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(pad.lastModifiedDate, LocalDateTime.now())
      .where(pad.prescriptionTemplateId.eq(prescriptionTemplate.getId()))
      .execute();
  }

  @org.springframework.transaction.annotation.Transactional
  public void disablePrescriptionTemplateDiagnosisList(PrescriptionTemplate prescriptionTemplate) {
    final QPrescriptionTemplateDiagnosis pdia = QPrescriptionTemplateDiagnosis.prescriptionTemplateDiagnosis;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(pdia)
      .set(pdia.enabled, false)
      .set(pdia.lastModifiedBy, currentEmployeeProvider.getCurrentEmployee().getId())
      .set(pdia.lastModifiedDate, LocalDateTime.now())
      .where(pdia.prescriptionTemplateId.eq(prescriptionTemplate.getId()))
      .execute();
  }

  @org.springframework.transaction.annotation.Transactional
  public void disablePrescriptionTemplate(PrescriptionTemplate prescriptionTemplate) {
    prescriptionTemplate.setEnabled(false);
    prescriptionTemplateRepository.save(prescriptionTemplate);
  }

  @org.springframework.transaction.annotation.Transactional
  public boolean deleteTemplate(String prescriptionTemplateId) {
    Optional<PrescriptionTemplate> prescriptionTemplateOptional = prescriptionTemplateRepository.findById(prescriptionTemplateId);
    if (prescriptionTemplateOptional.isEmpty()) {
      throw new UserInformException("Prescription Template not found");
    }
    PrescriptionTemplate prescriptionTemplate = prescriptionTemplateOptional.get();
    prescriptionTemplate.setEnabled(Boolean.FALSE);
    prescriptionTemplateRepository.save(prescriptionTemplate);
    return true;
  }

  List<PrescriptionTemplateDentalTreatmentPlan> toPrescriptionTemplateDentalTreatmentPlanList(
    PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateDentalTreatmentPlanDto> prescriptionTemplateDentalTreatmentPlanDtoList) {
    return prescriptionTemplateDentalTreatmentPlanDtoList.stream().map(pdtpd -> {
      PrescriptionTemplateDentalTreatmentPlan prescriptionTemplateDentalTreatmentPlan = TransformUtil.copyProp(pdtpd, PrescriptionTemplateDentalTreatmentPlan.class);
      prescriptionTemplateDentalTreatmentPlan.setPrescriptionTemplate(new PrescriptionTemplate(prescriptionTemplate.getId()));
      prescriptionTemplateDentalTreatmentPlan.setPrescriptionTemplateId(prescriptionTemplate.getId());
      return prescriptionTemplateDentalTreatmentPlan;
    }).collect(Collectors.toList());
  }

  List<PrescriptionTemplateDentalFinding> toPrescriptionTemplateDentalFindingList(PrescriptionTemplate prescriptionTemplate,
                                                                  List<PrescriptionTemplateDentalFindingDto> prescriptionTemplateDentalFindingDtoList) {
    return prescriptionTemplateDentalFindingDtoList.stream().map(pdfd -> {
      PrescriptionTemplateDentalFinding prescriptionTemplateDentalFinding = TransformUtil.copyProp(pdfd, PrescriptionTemplateDentalFinding.class);
      prescriptionTemplateDentalFinding.setPrescriptionTemplate(new PrescriptionTemplate(prescriptionTemplate.getId()));
      prescriptionTemplateDentalFinding.setPrescriptionTemplateId(prescriptionTemplate.getId());
      prescriptionTemplateDentalFinding.setIdTemp(pdfd.getId());
      return prescriptionTemplateDentalFinding;
    }).collect(Collectors.toList());
  }

  List<PrescriptionTemplateDentalFinding> toPrescriptionTemplateDentalFindingListWithDetail(List<PrescriptionTemplateDentalFinding> prescriptionTemplateDentalFindingListSaved,
                                                                            List<PrescriptionTemplateDentalFindingDto> prescriptionTemplateDentalFindingDtoList) {
    return prescriptionTemplateDentalFindingListSaved.stream().map(pdfSaved -> {
      return prescriptionTemplateDentalFindingDtoList.stream()
        .filter(pdfDtoWithDetail -> Objects.equals(pdfDtoWithDetail.getId(), pdfSaved.getIdTemp()))
        .map(pdfDtoWithDetail -> {
          if(!CollectionUtils.isEmpty(pdfDtoWithDetail.getPrescriptionTemplateDentalFindingDetailDtoList())) {
            List<PrescriptionTemplateDentalFindingDetail> pdfd2 = pdfDtoWithDetail.getPrescriptionTemplateDentalFindingDetailDtoList().stream().map(e3 -> {
              PrescriptionTemplateDentalFindingDetail t = TransformUtil.copyProp(e3, PrescriptionTemplateDentalFindingDetail.class);
              t.setPrescriptionTemplateDentalFinding(new PrescriptionTemplateDentalFinding(pdfSaved.getId()));
              t.setPrescriptionTemplateDentalFindingId(pdfSaved.getId());
              return t;
            }).collect(Collectors.toList());
            pdfSaved.setPrescriptionTemplateDentalFindingDetailList(pdfd2);
          }
          return pdfSaved;
        }).findFirst().orElse(null);
    }).collect(Collectors.toList());
  }


}
