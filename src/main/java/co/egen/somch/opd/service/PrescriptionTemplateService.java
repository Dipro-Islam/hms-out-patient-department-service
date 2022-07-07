package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionTemplateSearchDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.QPrescriptionTemplate;
import co.egen.somch.opd.repository.PrescriptionTemplateRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.enums.PrescriptionTemplateSortKey;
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
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.opd.service.predicate.PrescriptionTemplatePredicateService.getPrescriptionTemplatePredicate;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateTransform.mapPrescriptionTemplate;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateTransform.mapPrescriptionTemplateDto;

@Service
@AllArgsConstructor
public class PrescriptionTemplateService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final PrescriptionTemplateRepository prescriptionTemplateRepository;

  @Transactional
  public PrescriptionTemplateDto savePrescriptionTemplate(PrescriptionTemplateDto templateSetupDto) {
    PrescriptionTemplate prescriptionTemplate = mapPrescriptionTemplate(templateSetupDto);
    prescriptionTemplate = prescriptionTemplateRepository.save(prescriptionTemplate);
    return mapPrescriptionTemplateDto(prescriptionTemplate);
  }

  @Transactional
  public PrescriptionTemplateDto updatePrescriptionTemplateById(String id, PrescriptionTemplateDto templateSetupDto) {
    PrescriptionTemplate prescriptionTemplate = entityValidationService.validatePrescriptionTemplate(id);
    mapPrescriptionTemplate(prescriptionTemplate, templateSetupDto);
    return mapPrescriptionTemplateDto(prescriptionTemplateRepository.save(prescriptionTemplate));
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
    Predicate predicate = getPrescriptionTemplatePredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PrescriptionTemplateSortKey.sortKeyMap);

    new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionTemplate.class));
    var prescriptionTemplateList = prescriptionTemplateRepository.findAll(predicate, pageable);

    List<PrescriptionTemplateDto> resultList = prescriptionTemplateList.stream()
        .map(prescriptionTemplate -> mapPrescriptionTemplateDto(prescriptionTemplate))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, prescriptionTemplateRepository.count(predicate));
  }

  public Page<PrescriptionTemplateDto> searchPrescriptionTemplateList(PrescriptionTemplateSearchDto searchDto) {
    Predicate predicate = getPrescriptionTemplatePredicate(searchDto);

    final QPrescriptionTemplate ts = QPrescriptionTemplate.prescriptionTemplate;
    final JPAQuery<PrescriptionTemplate> query = new JPAQuery<>(entityManager);

    var prescriptionTemplateList = query.from(ts)
        .where(predicate)
        .fetch();

    List<PrescriptionTemplateDto> resultList = prescriptionTemplateList.stream()
        .map(prescriptionTemplate -> mapPrescriptionTemplateDto(prescriptionTemplate))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
