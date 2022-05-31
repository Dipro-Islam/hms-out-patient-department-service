package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.AllergySetupSearchDto;
import co.egen.somch.opd.dto.AllergySetupDto;
import co.egen.somch.opd.entity.AllergySetup;
import co.egen.somch.opd.entity.QAllergySetup;
import co.egen.somch.opd.repository.AllergySetupRepository;
import co.egen.somch.opd.service.enums.AllergySetupSortKey;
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
import static co.egen.somch.opd.service.predicate.AllergySetupPredicateService.getAllergySetupPredicate;
import static co.egen.somch.opd.service.transform.AllergySetupTransform.prepareAllergySetupResponse;

@Service
@Transactional
@AllArgsConstructor
public class AllergySetupService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final AllergySetupRepository allergySetupRepository;

  public AllergySetupDto getAllergySetupById(String id) {
    var allergySetup = entityValidationService.validateAllergySetup(id);
    return prepareAllergySetupResponse(allergySetup, AllergySetupDto.builder());
  }

  public Page<AllergySetupDto> searchAllergySetupPage(AllergySetupSearchDto searchDto) {
    Predicate predicate = getAllergySetupPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, AllergySetupSortKey.sortKeyMap);
    new Querydsl(entityManager, (new PathBuilderFactory()).create(AllergySetup.class));
    var allergySetupList = allergySetupRepository.findAll(predicate, pageable);
    List<AllergySetupDto> resultList = allergySetupList.stream()
        .map(allergySetup -> prepareAllergySetupResponse(allergySetup, AllergySetupDto.builder()))
        .collect(Collectors.toList());
    return new PageImpl<>(resultList, pageable, allergySetupRepository.count(predicate));
  }

  public Page<AllergySetupDto> searchAllergySetupList(AllergySetupSearchDto searchDto) {
    Predicate predicate = getAllergySetupPredicate(searchDto);

    final QAllergySetup ol = QAllergySetup.allergySetup;
    final JPAQuery<AllergySetup> query = new JPAQuery<>(entityManager);

    var allergySetupList = query.from(ol)
        .where(predicate)
        .fetch();

    List<AllergySetupDto> resultList = allergySetupList.stream()
        .map(allergySetup -> prepareAllergySetupResponse(allergySetup, AllergySetupDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
