package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.DrugDiseaseInteractionSearchDto;
import co.egen.somch.opd.dto.DrugDiseaseInteractionDto;
import co.egen.somch.opd.entity.DrugDiseaseInteraction;
import co.egen.somch.opd.entity.QDrugDiseaseInteraction;
import co.egen.somch.opd.entity.QItemDetail;
import co.egen.somch.opd.entity.QOpdLookupDetail;
import co.egen.somch.opd.service.enums.DrugDiseaseInteractionSortKey;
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
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.common.Utils.getPageable;
import static co.egen.somch.opd.service.predicate.DrugDiseaseInteractionPredicate.getDrugDiseaseInteractionPredicate;
import static co.egen.somch.opd.service.transform.DrugDiseaseInteractionTransform.prepareDrugDiseaseInteractionResponse;

@Service
@Transactional
@AllArgsConstructor
public class DrugDiseaseInteractionService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public DrugDiseaseInteractionDto getDrugDiseaseInteractionById(String id) {
    var drugDiseaseInteraction = entityValidationService.validateDrugDiseaseInteraction(id);
    return prepareDrugDiseaseInteractionResponse(drugDiseaseInteraction, DrugDiseaseInteractionDto.builder());
  }

  public Page<DrugDiseaseInteractionDto> searchDrugDiseaseInteractionPage(DrugDiseaseInteractionSearchDto searchDto) {
    Predicate predicate = getDrugDiseaseInteractionPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, DrugDiseaseInteractionSortKey.sortKeyMap);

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
        .map(diseaseInteraction -> prepareDrugDiseaseInteractionResponse(diseaseInteraction, DrugDiseaseInteractionDto.builder()))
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
        .map(drugDiseaseInteraction -> prepareDrugDiseaseInteractionResponse(drugDiseaseInteraction, DrugDiseaseInteractionDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
