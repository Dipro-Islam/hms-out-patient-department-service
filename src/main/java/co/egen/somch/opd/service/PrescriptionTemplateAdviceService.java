package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionAdviceDto;
import co.egen.somch.common.dto.opd_service.PrescriptionTemplateAdviceDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionAdviceSearchDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.enums.PrescriptionAdviceSortKey;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.opd.service.predicate.PrescriptionAdvicePredicateService.getPrescriptionAdvicePredicate;
import static co.egen.somch.opd.service.transform.PrescriptionAdviceTransform.mapPrescriptionAdviceDto;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateAdviceTransform.mapPrescriptionTemplateAdviceDtoList;

@Service
@AllArgsConstructor
public class PrescriptionTemplateAdviceService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public List<PrescriptionTemplateAdviceDto> prescriptionTemplateAdviceDtoListByPrescriptionTemplateId(String prescriptionTemplateId) {
    final QPrescriptionTemplateAdvice pad = QPrescriptionTemplateAdvice.prescriptionTemplateAdvice;
    final JPAQuery<PrescriptionTemplateAdvice> adviceQuery = new JPAQuery<>(entityManager);
    var prescriptionTemplateAdviceList = adviceQuery.from(pad)
        .where(pad.enabled.eq(true)
            .and(pad.prescriptionTemplateId.eq(prescriptionTemplateId)))
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionTemplateAdviceList)) {
      return mapPrescriptionTemplateAdviceDtoList(prescriptionTemplateAdviceList);
    }
    return Collections.EMPTY_LIST;
  }

  public Page<PrescriptionAdviceDto> searchPrescriptionAdviceList(PrescriptionAdviceSearchDto searchDto) {
    entityValidationService.validatePrescription(searchDto.getPrescriptionId());
    Predicate predicate = getPrescriptionAdvicePredicate(searchDto);

    final QPrescriptionAdvice pad = QPrescriptionAdvice.prescriptionAdvice;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionAdvice> query = new JPAQuery<>(entityManager);
    var prescriptionAdviceList = query.from(pad)
        .leftJoin(pad.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionAdviceDto> resultList = prescriptionAdviceList.stream()
        .map(prescriptionAdvice -> mapPrescriptionAdviceDto(prescriptionAdvice))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  public Page<PrescriptionAdviceDto> searchPrescriptionAdvicePage(PrescriptionAdviceSearchDto searchDto) {
    entityValidationService.validatePrescription(searchDto.getPrescriptionId());
    Predicate predicate = getPrescriptionAdvicePredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PrescriptionAdviceSortKey.sortKeyMap);

    final QPrescriptionAdvice pad = QPrescriptionAdvice.prescriptionAdvice;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionAdvice> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionAdvice.class));
    var prescriptionAdviceList = querydsl.applySorting(pageable.getSort(), query).from(pad)
        .leftJoin(pad.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionAdviceDto> resultList = prescriptionAdviceList.stream()
        .map(prescriptionAdvice -> mapPrescriptionAdviceDto(prescriptionAdvice))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }
}
