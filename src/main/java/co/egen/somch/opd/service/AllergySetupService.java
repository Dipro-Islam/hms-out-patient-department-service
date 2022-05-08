package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.AllergySetupSearchDto;
import co.egen.somch.opd.dto.AllergySetupDto;
import co.egen.somch.opd.entity.AllergySetup;
import co.egen.somch.opd.entity.QAllergySetup;
import co.egen.somch.opd.enums.AllergySetupSortKey;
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

import static co.egen.somch.opd.service.predicate.AllergySetupPredicateService.getAllergySetupPredicate;
import static co.egen.somch.opd.service.transform.AllergySetupTransform.prepareAllergySetupResponse;

@Service
@Transactional
@Slf4j
public class AllergySetupService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public AllergySetupService(EntityValidationService entityValidationService, EntityManager entityManager) {
    this.entityValidationService = entityValidationService;
    this.entityManager = entityManager;
  }

  public AllergySetupDto getAllergySetupById(String id) {
    var allergySetup = entityValidationService.validateAllergySetup(id);
    return prepareAllergySetupResponse(allergySetup, new AllergySetupDto());
  }

  public Page<AllergySetupDto> searchAllergySetupPage(AllergySetupSearchDto searchDto) {
    Predicate predicate = getAllergySetupPredicate(searchDto);
    Pageable pageable = getPageable(searchDto);

    final QAllergySetup as = QAllergySetup.allergySetup;
    final JPAQuery<AllergySetup> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(AllergySetup.class));
    var allergySetupList = querydsl.applySorting(pageable.getSort(), query)
        .from(as)
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();

    List<AllergySetupDto> resultList = allergySetupList.stream()
        .map(allergySetup -> prepareAllergySetupResponse(allergySetup, new AllergySetupDto()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<AllergySetupDto> searchAllergySetupList(AllergySetupSearchDto searchDto) {
    Predicate predicate = getAllergySetupPredicate(searchDto);

    final QAllergySetup ol = QAllergySetup.allergySetup;
    final JPAQuery<AllergySetup> query = new JPAQuery<>(entityManager);

    var allergySetupList = query.from(ol)
        .where(predicate)
        .fetch();

    List<AllergySetupDto> resultList = allergySetupList.stream()
        .map(allergySetup -> prepareAllergySetupResponse(allergySetup, new AllergySetupDto()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  private Pageable getPageable(AllergySetupSearchDto searchDto) {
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
    return AllergySetupSortKey.sortKeyMap.get(key);
  }
}
