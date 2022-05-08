package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.DrugDrugInteractionSearchDto;
import co.egen.somch.opd.dto.DrugDrugInteractionDto;
import co.egen.somch.opd.entity.DrugDrugInteraction;
import co.egen.somch.opd.entity.QDrugDrugInteraction;
import co.egen.somch.opd.entity.QItemDetail;
import co.egen.somch.opd.enums.DrugDrugInteractionSortKey;
import co.egen.somch.opd.enums.SortOrder;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.predicate.DrugDrugInteractionPredicate.getDrugDrugInteractionPredicate;
import static co.egen.somch.opd.service.transform.DrugDrugInteractionTransform.prepareDrugDrugInteractionResponse;

@Service
@Transactional
@Slf4j
public class DrugDrugInteractionService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public DrugDrugInteractionService(EntityValidationService entityValidationService, EntityManager entityManager) {
    this.entityValidationService = entityValidationService;
    this.entityManager = entityManager;
  }

  public DrugDrugInteractionDto getDrugDrugInteractionById(String id) {
    var drugDrugInteraction = entityValidationService.validateDrugDrugInteraction(id);
    return prepareDrugDrugInteractionResponse(drugDrugInteraction, new DrugDrugInteractionDto());
  }

  public Page<DrugDrugInteractionDto> searchDrugDrugInteractionPage(DrugDrugInteractionSearchDto searchDto) {
    Predicate predicate = getDrugDrugInteractionPredicate(searchDto);
    Pageable pageable = getPageable(searchDto);

    final QDrugDrugInteraction ddi = QDrugDrugInteraction.drugDrugInteraction;
    final QItemDetail idd = QItemDetail.itemDetail;
    final QItemDetail idid = QItemDetail.itemDetail;
    final JPAQuery<DrugDrugInteraction> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(DrugDrugInteraction.class));
    var drugDrugInteractionList = querydsl.applySorting(pageable.getSort(), query)
        .from(ddi)
        .leftJoin(ddi.itemDetailDrug, idd)
        .leftJoin(ddi.itemDetailInteractDrug, idid)
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();

    List<DrugDrugInteractionDto> resultList = drugDrugInteractionList.stream()
        .map(drugDrugInteraction -> prepareDrugDrugInteractionResponse(drugDrugInteraction, new DrugDrugInteractionDto()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<DrugDrugInteractionDto> searchDrugDrugInteractionList(DrugDrugInteractionSearchDto searchDto) {
    Predicate predicate = getDrugDrugInteractionPredicate(searchDto);

    final QDrugDrugInteraction ddi = QDrugDrugInteraction.drugDrugInteraction;
    final QItemDetail idd = QItemDetail.itemDetail;
    final QItemDetail idid = QItemDetail.itemDetail;
    final JPAQuery<DrugDrugInteraction> query = new JPAQuery<>(entityManager);

    var drugDrugInteractionList = query.from(ddi)
        .leftJoin(ddi.itemDetailDrug, idd)
        .leftJoin(ddi.itemDetailInteractDrug, idid)
        .where(predicate)
        .fetch();

    List<DrugDrugInteractionDto> resultList = drugDrugInteractionList.stream()
        .map(drugDrugInteraction -> prepareDrugDrugInteractionResponse(drugDrugInteraction, new DrugDrugInteractionDto()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  private Pageable getPageable(DrugDrugInteractionSearchDto searchDto) {
    Pageable pageable;
    if (Objects.nonNull(searchDto.getSortKey())) {
      Sort sortCriteria;
      if (searchDto.getSortOrder().equals(SortOrder.DESC.getParamSortOrder())) {
        sortCriteria = Sort.by(convertToSortKey(searchDto.getSortKey())).descending();
      } else {
        sortCriteria = Sort.by(convertToSortKey(searchDto.getSortKey())).ascending();
      }
      pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize(), sortCriteria);
    } else {
      pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize());
    }
    return pageable;
  }

  private String convertToSortKey(String key) {
    return DrugDrugInteractionSortKey.sortKeyMap.get(key);
  }
}
