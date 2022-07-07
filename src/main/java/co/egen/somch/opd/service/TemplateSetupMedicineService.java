package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.TemplateSetupMedicineSearchDto;
import co.egen.somch.common.dto.opd_service.TemplateSetupMedicineDto;
import co.egen.somch.opd.entity.QPrescriptionTemplate;
import co.egen.somch.opd.entity.QTemplateSetupMedicine;
import co.egen.somch.opd.entity.TemplateSetupMedicine;
import co.egen.somch.opd.repository.TemplateSetupMedicineRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.enums.TemplateSetupMedicineSortKey;
import co.egen.somch.opd.service.transform.TemplateSetupMedicineTransform;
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
import static co.egen.somch.opd.service.predicate.TemplateSetupMedicinePredicateService.getTemplateSetupMedicinePredicate;
import static co.egen.somch.opd.service.transform.TemplateSetupMedicineTransform.mapTemplateSetupMedicine;
import static co.egen.somch.opd.service.transform.TemplateSetupMedicineTransform.mapTemplateSetupMedicineDto;

@Service
@AllArgsConstructor
public class TemplateSetupMedicineService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final TemplateSetupMedicineRepository templateSetupMedicineRepository;

  @Transactional
  public TemplateSetupMedicineDto saveTemplateSetupMedicine(TemplateSetupMedicineDto templateSetupMedicineDto) {
    TemplateSetupMedicine templateSetupMedicine = TemplateSetupMedicineTransform.mapTemplateSetupMedicine(templateSetupMedicineDto);
    templateSetupMedicine = templateSetupMedicineRepository.save(templateSetupMedicine);
    return mapTemplateSetupMedicineDto(templateSetupMedicine);
  }

  @Transactional
  public TemplateSetupMedicineDto updateTemplateSetupMedicineById(String id, TemplateSetupMedicineDto templateSetupMedicineDto) {
    TemplateSetupMedicine templateSetupMedicine = entityValidationService.validateTemplateSetupMedicine(id);
    mapTemplateSetupMedicine(templateSetupMedicine, templateSetupMedicineDto);
    return mapTemplateSetupMedicineDto(templateSetupMedicineRepository.save(templateSetupMedicine));
  }

  @Transactional
  public void disableTemplateSetupMedicine(String id) {
    TemplateSetupMedicine templateSetupMedicine = entityValidationService.validateTemplateSetupMedicine(id);
    if (Objects.nonNull(templateSetupMedicine)) {
      templateSetupMedicine.setEnabled(false);
      templateSetupMedicineRepository.save(templateSetupMedicine);
    }
  }

  public TemplateSetupMedicineDto getTemplateSetupMedicineById(String id) {
    entityValidationService.validateTemplateSetupMedicine(id);

    final QTemplateSetupMedicine tsm = QTemplateSetupMedicine.templateSetupMedicine;
    final QPrescriptionTemplate ts = new QPrescriptionTemplate("ts");
    final JPAQuery<TemplateSetupMedicine> query = new JPAQuery<>(entityManager);

    var templateSetupMedicine = query.from(tsm)
        .leftJoin(tsm.prescriptionTemplate, ts)
        .where(tsm.enabled.eq(true)
            .and(tsm.id.eq(id)))
        .fetchFirst();

    return mapTemplateSetupMedicineDto(templateSetupMedicine);
  }

  public Page<TemplateSetupMedicineDto> searchTemplateSetupMedicinePage(TemplateSetupMedicineSearchDto searchDto) {
    Predicate predicate = getTemplateSetupMedicinePredicate(searchDto);
    Pageable pageable = getPageable(searchDto, TemplateSetupMedicineSortKey.sortKeyMap);

    final QTemplateSetupMedicine tsm = QTemplateSetupMedicine.templateSetupMedicine;
    final QPrescriptionTemplate ts = new QPrescriptionTemplate("ts");
    final JPAQuery<TemplateSetupMedicine> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(TemplateSetupMedicine.class));
    var templateSetupMedicineList = querydsl.applySorting(pageable.getSort(), query)
        .from(tsm)
        .leftJoin(tsm.prescriptionTemplate, ts)
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();

    List<TemplateSetupMedicineDto> resultList = templateSetupMedicineList.stream()
        .map(templateSetupMedicine -> mapTemplateSetupMedicineDto(templateSetupMedicine))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<TemplateSetupMedicineDto> searchTemplateSetupMedicineList(TemplateSetupMedicineSearchDto searchDto) {
    Predicate predicate = getTemplateSetupMedicinePredicate(searchDto);

    final QTemplateSetupMedicine tsm = QTemplateSetupMedicine.templateSetupMedicine;
    final QPrescriptionTemplate ts = new QPrescriptionTemplate("ts");
    final JPAQuery<TemplateSetupMedicine> query = new JPAQuery<>(entityManager);

    var templateSetupMedicineList = query.from(tsm)
        .leftJoin(tsm.prescriptionTemplate, ts)
        .where(predicate)
        .fetch();

    List<TemplateSetupMedicineDto> resultList = templateSetupMedicineList.stream()
        .map(templateSetupMedicine -> mapTemplateSetupMedicineDto(templateSetupMedicine))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
