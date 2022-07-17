package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplatePastHistoryDto;
import co.egen.somch.opd.entity.PrescriptionTemplatePastHistory;
import co.egen.somch.opd.entity.QPrescriptionTemplatePastHistory;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;

import static co.egen.somch.opd.service.transform.PrescriptionTemplatePastHistoryTransform.mapPrescriptionTemplatePastHistoryDtoList;

@Service
@AllArgsConstructor
public class PrescriptionTemplatePastHistoryService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public List<PrescriptionTemplatePastHistoryDto> prescriptionTemplatePastHistoryDtoListByPrescriptionTemplateId(String prescriptionTemplateId) {
    final QPrescriptionTemplatePastHistory phis = QPrescriptionTemplatePastHistory.prescriptionTemplatePastHistory;
    final JPAQuery<PrescriptionTemplatePastHistory> pastHistoryQuery = new JPAQuery<>(entityManager);
    var prescriptionPastHistoryList = pastHistoryQuery.from(phis)
        .where(phis.enabled.eq(true)
            .and(phis.prescriptionTemplateId.eq(prescriptionTemplateId)))
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionPastHistoryList)) {
      return mapPrescriptionTemplatePastHistoryDtoList(prescriptionPastHistoryList);
    }
    return Collections.EMPTY_LIST;
  }

//  public Page<PrescriptionPastHistoryDto> searchPrescriptionPastHistoryList(PrescriptionPastHistorySearchDto searchDto) {
//    entityValidationService.validatePrescription(searchDto.getPrescriptionId());
//    Predicate predicate = getPrescriptionPastHistoryPredicate(searchDto);
//
//    final QPrescriptionPastHistory pad = QPrescriptionPastHistory.prescriptionPastHistory;
//    final QPrescription p = new QPrescription("p");
//    final JPAQuery<PrescriptionPastHistory> query = new JPAQuery<>(entityManager);
//    var prescriptionPastHistoryList = query.from(pad)
//        .leftJoin(pad.prescription, p)
//        .where(predicate)
//        .fetch();
//
//    List<PrescriptionPastHistoryDto> resultList = prescriptionPastHistoryList.stream()
//        .map(prescriptionPastHistory -> mapPrescriptionPastHistoryDto(prescriptionPastHistory))
//        .collect(Collectors.toList());
//
//    return new PageImpl<>(resultList);
//  }
//
//  public Page<PrescriptionPastHistoryDto> searchPrescriptionPastHistoryPage(PrescriptionPastHistorySearchDto searchDto) {
//    entityValidationService.validatePrescription(searchDto.getPrescriptionId());
//    Predicate predicate = getPrescriptionPastHistoryPredicate(searchDto);
//    Pageable pageable = getPageable(searchDto, PrescriptionPastHistorySortKey.sortKeyMap);
//
//    final QPrescriptionPastHistory pad = QPrescriptionPastHistory.prescriptionPastHistory;
//    final QPrescription p = new QPrescription("p");
//    final JPAQuery<PrescriptionPastHistory> query = new JPAQuery<>(entityManager);
//    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionPastHistory.class));
//    var prescriptionPastHistoryList = querydsl.applySorting(pageable.getSort(), query).from(pad)
//        .leftJoin(pad.prescription, p)
//        .where(predicate)
//        .fetch();
//
//    List<PrescriptionPastHistoryDto> resultList = prescriptionPastHistoryList.stream()
//        .map(prescriptionPastHistory -> mapPrescriptionPastHistoryDto(prescriptionPastHistory))
//        .collect(Collectors.toList());
//
//    return new PageImpl<>(resultList, pageable, query.fetchCount());
//  }
}
