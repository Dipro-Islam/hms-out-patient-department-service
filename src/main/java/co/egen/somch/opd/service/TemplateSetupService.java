package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.TemplateSetupSearchDto;
import co.egen.somch.common.dto.opd_service.TemplateSetupDto;
import co.egen.somch.opd.entity.QTemplateSetup;
import co.egen.somch.opd.entity.TemplateSetup;
import co.egen.somch.opd.service.enums.TemplateSetupSortKey;
import co.egen.somch.opd.repository.TemplateSetupRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.transform.TemplateSetupTransform;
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
import static co.egen.somch.opd.service.predicate.TemplateSetupPredicateService.getTemplateSetupPredicate;
import static co.egen.somch.opd.service.transform.TemplateSetupTransform.mapTemplateSetup;
import static co.egen.somch.opd.service.transform.TemplateSetupTransform.mapTemplateSetupDto;

@Service
@AllArgsConstructor
public class TemplateSetupService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final TemplateSetupRepository templateSetupRepository;

  @Transactional
  public TemplateSetupDto saveTemplateSetup(TemplateSetupDto templateSetupDto) {
    TemplateSetup templateSetup = TemplateSetupTransform.mapTemplateSetup(templateSetupDto);
    templateSetup = templateSetupRepository.save(templateSetup);
    return mapTemplateSetupDto(templateSetup);
  }

  @Transactional
  public TemplateSetupDto updateTemplateSetupById(String id, TemplateSetupDto templateSetupDto) {
    TemplateSetup templateSetup = entityValidationService.validateTemplateSetup(id);
    mapTemplateSetup(templateSetup, templateSetupDto);
    return mapTemplateSetupDto(templateSetupRepository.save(templateSetup));
  }

  @Transactional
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

    return mapTemplateSetupDto(templateSetup);
  }

  public Page<TemplateSetupDto> searchTemplateSetupPage(TemplateSetupSearchDto searchDto) {
    Predicate predicate = getTemplateSetupPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, TemplateSetupSortKey.sortKeyMap);

    new Querydsl(entityManager, (new PathBuilderFactory()).create(TemplateSetup.class));
    var templateSetupList = templateSetupRepository.findAll(predicate, pageable);

    List<TemplateSetupDto> resultList = templateSetupList.stream()
        .map(templateSetup -> mapTemplateSetupDto(templateSetup))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, templateSetupRepository.count(predicate));
  }

  public Page<TemplateSetupDto> searchTemplateSetupList(TemplateSetupSearchDto searchDto) {
    Predicate predicate = getTemplateSetupPredicate(searchDto);

    final QTemplateSetup ts = QTemplateSetup.templateSetup;
    final JPAQuery<TemplateSetup> query = new JPAQuery<>(entityManager);

    var templateSetupList = query.from(ts)
        .where(predicate)
        .fetch();

    List<TemplateSetupDto> resultList = templateSetupList.stream()
        .map(templateSetup -> mapTemplateSetupDto(templateSetup))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
