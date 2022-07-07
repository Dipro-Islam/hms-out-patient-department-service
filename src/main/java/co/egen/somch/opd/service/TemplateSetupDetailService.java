package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.TemplateSetupDetailSearchDto;
import co.egen.somch.common.dto.opd_service.TemplateSetupDetailDto;
import co.egen.somch.opd.entity.QPrescriptionTemplate;
import co.egen.somch.opd.entity.QTemplateSetupDetail;
import co.egen.somch.opd.entity.TemplateSetupDetail;
import co.egen.somch.opd.service.enums.TemplateSetupDetailSortKey;
import co.egen.somch.opd.repository.TemplateSetupDetailRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.transform.TemplateSetupDetailTransform;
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
import static co.egen.somch.opd.service.predicate.TemplateSetupDetailPredicateService.getTemplateSetupDetailPredicate;
import static co.egen.somch.opd.service.transform.TemplateSetupDetailTransform.mapTemplateSetupDetail;
import static co.egen.somch.opd.service.transform.TemplateSetupDetailTransform.mapTemplateSetupDetailDto;

@Service
@AllArgsConstructor
public class TemplateSetupDetailService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final TemplateSetupDetailRepository templateSetupDetailRepository;

  @Transactional
  public TemplateSetupDetailDto saveTemplateSetupDetail(TemplateSetupDetailDto templateSetupDetailDto) {
    TemplateSetupDetail templateSetupDetail = TemplateSetupDetailTransform.mapTemplateSetupDetail(templateSetupDetailDto);
    templateSetupDetail = templateSetupDetailRepository.save(templateSetupDetail);
    return mapTemplateSetupDetailDto(templateSetupDetail);
  }

  @Transactional
  public TemplateSetupDetailDto updateTemplateSetupDetailById(String id, TemplateSetupDetailDto templateSetupDetailDto) {
    TemplateSetupDetail templateSetupDetail = entityValidationService.validateTemplateSetupDetail(id);
    mapTemplateSetupDetail(templateSetupDetail, templateSetupDetailDto);
    return mapTemplateSetupDetailDto(templateSetupDetailRepository.save(templateSetupDetail));
  }

  @Transactional
  public void disableTemplateSetupDetail(String id) {
    TemplateSetupDetail templateSetupDetail = entityValidationService.validateTemplateSetupDetail(id);
    if (Objects.nonNull(templateSetupDetail)) {
      templateSetupDetail.setEnabled(false);
      templateSetupDetailRepository.save(templateSetupDetail);
    }
  }

  public TemplateSetupDetailDto getTemplateSetupDetailById(String id) {
    entityValidationService.validateTemplateSetupDetail(id);

    final QTemplateSetupDetail tsd = QTemplateSetupDetail.templateSetupDetail;
    final QPrescriptionTemplate ts = new QPrescriptionTemplate("ts");
    final JPAQuery<TemplateSetupDetail> query = new JPAQuery<>(entityManager);

    var templateSetupDetail = query.from(tsd)
        .leftJoin(tsd.prescriptionTemplate, ts)
        .where(tsd.enabled.eq(true)
            .and(tsd.id.eq(id)))
        .fetchFirst();

    return mapTemplateSetupDetailDto(templateSetupDetail);
  }

  public Page<TemplateSetupDetailDto> searchTemplateSetupDetailPage(TemplateSetupDetailSearchDto searchDto) {
    Predicate predicate = getTemplateSetupDetailPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, TemplateSetupDetailSortKey.sortKeyMap);

    final QTemplateSetupDetail tsd = QTemplateSetupDetail.templateSetupDetail;
    final QPrescriptionTemplate ts = new QPrescriptionTemplate("ts");
    final JPAQuery<TemplateSetupDetail> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(TemplateSetupDetail.class));
    var templateSetupDetailList = querydsl.applySorting(pageable.getSort(), query)
        .from(tsd)
        .leftJoin(tsd.prescriptionTemplate, ts)
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();

    List<TemplateSetupDetailDto> resultList = templateSetupDetailList.stream()
        .map(templateSetupDetail -> mapTemplateSetupDetailDto(templateSetupDetail))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<TemplateSetupDetailDto> searchTemplateSetupDetailList(TemplateSetupDetailSearchDto searchDto) {
    Predicate predicate = getTemplateSetupDetailPredicate(searchDto);

    final QTemplateSetupDetail tsd = QTemplateSetupDetail.templateSetupDetail;
    final QPrescriptionTemplate ts = new QPrescriptionTemplate("ts");
    final JPAQuery<TemplateSetupDetail> query = new JPAQuery<>(entityManager);

    var templateSetupDetailList = query.from(tsd)
        .leftJoin(tsd.prescriptionTemplate, ts)
        .where(predicate)
        .fetch();

    List<TemplateSetupDetailDto> resultList = templateSetupDetailList.stream()
        .map(templateSetupDetail -> mapTemplateSetupDetailDto(templateSetupDetail))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
