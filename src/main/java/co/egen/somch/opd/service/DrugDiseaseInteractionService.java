package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.DrugDiseaseInteractionSearchDto;
import co.egen.somch.opd.dto.DrugDiseaseInteractionDto;
import co.egen.somch.opd.entity.DrugDiseaseInteraction;
import co.egen.somch.opd.entity.QDrugDiseaseInteraction;
import co.egen.somch.opd.entity.QItemDetail;
import co.egen.somch.opd.entity.QOpdLookupDetail;
import co.egen.somch.opd.enums.DrugDiseaseInteractionSortKey;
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

import static co.egen.somch.opd.service.predicate.DrugDiseaseInteractionPredicate.getDrugDiseaseInteractionPredicate;
import static co.egen.somch.opd.service.transform.DrugDiseaseInteractionTransform.prepareDrugDiseaseInteractionResponse;

@Service
@Transactional
@Slf4j
public class DrugDiseaseInteractionService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public DrugDiseaseInteractionService(EntityValidationService entityValidationService, EntityManager entityManager) {
    this.entityValidationService = entityValidationService;
    this.entityManager = entityManager;
  }

  public DrugDiseaseInteractionDto getDrugDiseaseInteractionById(String id) {
    var drugDiseaseInteraction = entityValidationService.validateDrugDiseaseInteraction(id);
    return prepareDrugDiseaseInteractionResponse(drugDiseaseInteraction, new DrugDiseaseInteractionDto());
  }

  public Page<DrugDiseaseInteractionDto> searchDrugDiseaseInteractionPage(DrugDiseaseInteractionSearchDto searchDto) {
    Predicate predicate = getDrugDiseaseInteractionPredicate(searchDto);
    Pageable pageable = getPageable(searchDto);

    final QDrugDiseaseInteraction ddi = QDrugDiseaseInteraction.drugDiseaseInteraction;
    final QOpdLookupDetail old = QOpdLookupDetail.opdLookupDetail;
    final QItemDetail itd = QItemDetail.itemDetail;
    final JPAQuery<DrugDiseaseInteraction> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(DrugDiseaseInteraction.class));
    var drugDiseaseInteractionList = querydsl.applySorting(pageable.getSort(), query)
        .from(ddi)
        .leftJoin(ddi.opdLookupDetail, old)
        .leftJoin(ddi.itemDetail, itd)
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();

    List<DrugDiseaseInteractionDto> resultList = drugDiseaseInteractionList.stream()
        .map(diseaseInteraction -> prepareDrugDiseaseInteractionResponse(diseaseInteraction, new DrugDiseaseInteractionDto()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<DrugDiseaseInteractionDto> searchDrugDiseaseInteractionList(DrugDiseaseInteractionSearchDto searchDto) {
    Predicate predicate = getDrugDiseaseInteractionPredicate(searchDto);

    final QDrugDiseaseInteraction ddi = QDrugDiseaseInteraction.drugDiseaseInteraction;
    final QOpdLookupDetail old = QOpdLookupDetail.opdLookupDetail;
    final QItemDetail itd = QItemDetail.itemDetail;
    final JPAQuery<DrugDiseaseInteraction> query = new JPAQuery<>(entityManager);

    var drugDiseaseInteractionList = query.from(ddi)
        .leftJoin(ddi.opdLookupDetail, old)
        .leftJoin(ddi.itemDetail, itd)
        .where(predicate)
        .fetch();

    List<DrugDiseaseInteractionDto> resultList = drugDiseaseInteractionList.stream()
        .map(drugDiseaseInteraction -> prepareDrugDiseaseInteractionResponse(drugDiseaseInteraction, new DrugDiseaseInteractionDto()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  private Pageable getPageable(DrugDiseaseInteractionSearchDto searchDto) {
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
    return DrugDiseaseInteractionSortKey.sortKeyMap.get(key);
  }
}
