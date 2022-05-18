package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.TemplateSetupDetailSearchDto;
import co.egen.somch.opd.dto.TemplateSetupDetailDto;
import co.egen.somch.opd.entity.QTemplateSetup;
import co.egen.somch.opd.entity.QTemplateSetupDetail;
import co.egen.somch.opd.entity.TemplateSetupDetail;
import co.egen.somch.opd.service.enums.TemplateSetupDetailSortKey;
import co.egen.somch.opd.repository.TemplateSetupDetailRepository;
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
import static co.egen.somch.opd.service.predicate.TemplateSetupDetailPredicateService.getTemplateSetupDetailPredicate;
import static co.egen.somch.opd.service.transform.TemplateSetupDetailTransform.prepareTemplateSetupDetail;
import static co.egen.somch.opd.service.transform.TemplateSetupDetailTransform.prepareTemplateSetupDetailDto;

@Service
@Transactional
@AllArgsConstructor
public class TemplateSetupDetailService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final TemplateSetupDetailRepository templateSetupDetailRepository;

  public TemplateSetupDetailDto saveTemplateSetupDetail(TemplateSetupDetailDto templateSetupDetailDto) {
    TemplateSetupDetail templateSetupDetail = prepareTemplateSetupDetail(TemplateSetupDetail.builder(), templateSetupDetailDto);
    templateSetupDetail = templateSetupDetailRepository.save(templateSetupDetail);
    return prepareTemplateSetupDetailDto(templateSetupDetail, TemplateSetupDetailDto.builder());
  }

  public TemplateSetupDetailDto updateTemplateSetupDetailById(String id, TemplateSetupDetailDto templateSetupDetailDto) {
    TemplateSetupDetail templateSetupDetail = entityValidationService.validateTemplateSetupDetail(id);
    var ref = new Object() {
      TemplateSetupDetail updatedTemplateSetupDetail;
    };
    if (Objects.nonNull(templateSetupDetail)) {
      templateSetupDetail.setDuration(templateSetupDetailDto.getDuration());
      templateSetupDetail.setFollowUpDate(templateSetupDetailDto.getFollowUpDate());
      templateSetupDetail.setHeadId(templateSetupDetailDto.getHeadId());
      templateSetupDetail.setInReportSerial(templateSetupDetailDto.getInReportSerial());
      templateSetupDetail.setPrescriptionData(templateSetupDetailDto.getPrescriptionData());
      templateSetupDetail.setPrescriptionDataType(templateSetupDetailDto.getPrescriptionDataType());
      templateSetupDetail.setTemplateSetupId(templateSetupDetailDto.getTemplateSetupId());
      templateSetupDetail.setFinding(templateSetupDetailDto.getFinding());
      templateSetupDetail.setQuantity(templateSetupDetailDto.getQuantity());
      templateSetupDetail.setEnabled(true);
      ref.updatedTemplateSetupDetail = templateSetupDetailRepository.save(templateSetupDetail);
    }
    return prepareTemplateSetupDetailDto(ref.updatedTemplateSetupDetail, TemplateSetupDetailDto.builder());
  }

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
    final QTemplateSetup ts = QTemplateSetup.templateSetup;
    final JPAQuery<TemplateSetupDetail> query = new JPAQuery<>(entityManager);

    var templateSetupDetail = query.from(tsd)
        .leftJoin(tsd.templateSetup, ts)
        .where(tsd.enabled.eq(true)
            .and(tsd.id.eq(id)))
        .fetchFirst();

    return prepareTemplateSetupDetailDto(templateSetupDetail, TemplateSetupDetailDto.builder());
  }

  public Page<TemplateSetupDetailDto> searchTemplateSetupDetailPage(TemplateSetupDetailSearchDto searchDto) {
    Predicate predicate = getTemplateSetupDetailPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, TemplateSetupDetailSortKey.sortKeyMap);

    final QTemplateSetupDetail tsd = QTemplateSetupDetail.templateSetupDetail;
    final QTemplateSetup ts = QTemplateSetup.templateSetup;
    final JPAQuery<TemplateSetupDetail> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(TemplateSetupDetail.class));
    var templateSetupDetailList = querydsl.applySorting(pageable.getSort(), query)
        .from(tsd)
        .leftJoin(tsd.templateSetup, ts)
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();

    List<TemplateSetupDetailDto> resultList = templateSetupDetailList.stream()
        .map(templateSetupDetail -> prepareTemplateSetupDetailDto(templateSetupDetail, TemplateSetupDetailDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<TemplateSetupDetailDto> searchTemplateSetupDetailList(TemplateSetupDetailSearchDto searchDto) {
    Predicate predicate = getTemplateSetupDetailPredicate(searchDto);

    final QTemplateSetupDetail tsd = QTemplateSetupDetail.templateSetupDetail;
    final QTemplateSetup ts = QTemplateSetup.templateSetup;
    final JPAQuery<TemplateSetupDetail> query = new JPAQuery<>(entityManager);

    var templateSetupDetailList = query.from(tsd)
        .leftJoin(tsd.templateSetup, ts)
        .where(predicate)
        .fetch();

    List<TemplateSetupDetailDto> resultList = templateSetupDetailList.stream()
        .map(templateSetupDetail -> prepareTemplateSetupDetailDto(templateSetupDetail, TemplateSetupDetailDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
