package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.TemplateSetupSearchDto;
import co.egen.somch.opd.dto.TemplateSetupDto;
import co.egen.somch.opd.entity.QTemplateSetup;
import co.egen.somch.opd.entity.TemplateSetup;
import co.egen.somch.opd.service.enums.TemplateSetupSortKey;
import co.egen.somch.opd.repository.TemplateSetupRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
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

import static co.egen.somch.opd.service.common.Utils.getPageable;
import static co.egen.somch.opd.service.predicate.TemplateSetupPredicateService.getTemplateSetupPredicate;
import static co.egen.somch.opd.service.transform.TemplateSetupTransform.prepareTemplateSetup;
import static co.egen.somch.opd.service.transform.TemplateSetupTransform.prepareTemplateSetupDto;

@Service
@Transactional
@AllArgsConstructor
public class TemplateSetupService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final TemplateSetupRepository templateSetupRepository;

  public TemplateSetupDto saveTemplateSetup(TemplateSetupDto templateSetupDto) {
    TemplateSetup templateSetup = prepareTemplateSetup(TemplateSetup.builder(), templateSetupDto);
    templateSetup = templateSetupRepository.save(templateSetup);
    return prepareTemplateSetupDto(templateSetup, TemplateSetupDto.builder());
  }

  public TemplateSetupDto updateTemplateSetupById(String id, TemplateSetupDto templateSetupDto) {
    TemplateSetup templateSetup = entityValidationService.validateTemplateSetup(id);
    var ref = new Object() {
      TemplateSetup updatedTemplateSetup;
    };
    if (Objects.nonNull(templateSetup)) {
      templateSetup.setTemplateLink(templateSetupDto.getTemplateLink());
      templateSetup.setName(templateSetupDto.getName());
      templateSetup.setTemplateType(templateSetupDto.getTemplateType());
      templateSetup.setDepartmentId(templateSetupDto.getDepartmentId());
      templateSetup.setDoctorRoomLogId(templateSetupDto.getDoctorRoomLogId());
      templateSetup.setIpdIndicator(templateSetupDto.getIpdIndicator());
      templateSetup.setDentalTreatment(templateSetupDto.getDentalTreatment());
      templateSetup.setDischargeIndicator(templateSetupDto.getDischargeIndicator());
      templateSetup.setOtNoteIndicator(templateSetupDto.getOtNoteIndicator());
      templateSetup.setDischargeNote(templateSetupDto.getDischargeNote());
      templateSetup.setPreOtNote(templateSetupDto.getPreOtNote());
      templateSetup.setPostOtNote(templateSetupDto.getPostOtNote());
      templateSetup.setGlobalIndicator(templateSetupDto.getGlobalIndicator());
      templateSetup.setEnabled(true);
      ref.updatedTemplateSetup = templateSetupRepository.save(templateSetup);
    }
    return prepareTemplateSetupDto(ref.updatedTemplateSetup, TemplateSetupDto.builder());
  }

  public void disableTemplateSetup(String id) {
    TemplateSetup templateSetup = entityValidationService.validateTemplateSetup(id);
    if (Objects.nonNull(templateSetup)) {
      templateSetup.setEnabled(false);
      templateSetupRepository.save(templateSetup);
    }
  }

  public TemplateSetupDto getTemplateSetupById(String id) {
    entityValidationService.validateTemplateSetup(id);

    final QTemplateSetup ts = QTemplateSetup.templateSetup;
    final JPAQuery<TemplateSetup> query = new JPAQuery<>(entityManager);

    var templateSetup = query.from(ts)
        .where(ts.enabled.eq(true)
            .and(ts.id.eq(id)))
        .fetchFirst();

    return prepareTemplateSetupDto(templateSetup, TemplateSetupDto.builder());
  }

  public Page<TemplateSetupDto> searchTemplateSetupPage(TemplateSetupSearchDto searchDto) {
    Predicate predicate = getTemplateSetupPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, TemplateSetupSortKey.sortKeyMap);

    final QTemplateSetup ts = QTemplateSetup.templateSetup;
    final JPAQuery<TemplateSetup> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(TemplateSetup.class));
    var templateSetupList = querydsl.applySorting(pageable.getSort(), query)
        .from(ts)
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();

    List<TemplateSetupDto> resultList = templateSetupList.stream()
        .map(templateSetup -> prepareTemplateSetupDto(templateSetup, TemplateSetupDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<TemplateSetupDto> searchTemplateSetupList(TemplateSetupSearchDto searchDto) {
    Predicate predicate = getTemplateSetupPredicate(searchDto);

    final QTemplateSetup ts = QTemplateSetup.templateSetup;
    final JPAQuery<TemplateSetup> query = new JPAQuery<>(entityManager);

    var templateSetupList = query.from(ts)
        .where(predicate)
        .fetch();

    List<TemplateSetupDto> resultList = templateSetupList.stream()
        .map(templateSetup -> prepareTemplateSetupDto(templateSetup, TemplateSetupDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
