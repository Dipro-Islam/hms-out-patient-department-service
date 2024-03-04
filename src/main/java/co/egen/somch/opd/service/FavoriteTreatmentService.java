package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.FavoriteTreatmentDto;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.opd.controller.request_dto.FavoriteTreatmentSearchDto;
import co.egen.somch.opd.entity.FavoriteTreatment;
import co.egen.somch.opd.entity.QFavoriteTreatment;
import co.egen.somch.opd.repository.FavoriteTreatmentRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.enums.FavoriteTreatmentSortKey;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.opd.service.predicate.FavoriteTreatmentPredicateService.getFavoriteTreatmentPredicate;
import static co.egen.somch.opd.service.transform.FavoriteTreatmentTransform.toFavoriteTreatment;
import static co.egen.somch.opd.service.transform.FavoriteTreatmentTransform.toFavoriteTreatmentDto;

@Service
@AllArgsConstructor
public class FavoriteTreatmentService {

  private final EntityManager entityManager;
  private final FavoriteTreatmentRepository favoriteTreatmentRepository;
  private final CurrentEmployeeProvider currentEmployeeProvider;
  private final EntityValidationService entityValidationService;

  @org.springframework.transaction.annotation.Transactional
  public FavoriteTreatmentDto save(FavoriteTreatmentDto favoriteTreatmentDto) {
    FavoriteTreatment favoriteTreatment = toFavoriteTreatment(favoriteTreatmentDto);
    favoriteTreatment.setPrescribedById(currentEmployeeProvider.getCurrentEmployee().getId());
    favoriteTreatment.setPrescribedByName(currentEmployeeProvider.getCurrentEmployee().getFullName());
    return toFavoriteTreatmentDto(favoriteTreatmentRepository.save(favoriteTreatment));
  }

  @org.springframework.transaction.annotation.Transactional
  public void delete(String id) {
    FavoriteTreatment favoriteTreatment = entityValidationService.validateFavoriteTreatment(id);
    if (Objects.nonNull(favoriteTreatment)) {
      favoriteTreatment.setEnabled(false);
      this.favoriteTreatmentRepository.save(favoriteTreatment);
    }
  }

  public Page<FavoriteTreatmentDto> searchFavoriteTreatmentPage(FavoriteTreatmentSearchDto favoriteTreatmentSearchDto) {
    Predicate predicate = getFavoriteTreatmentPredicate(favoriteTreatmentSearchDto);
    Pageable pageable = getPageable(favoriteTreatmentSearchDto, FavoriteTreatmentSortKey.sortKeyMap);
    final QFavoriteTreatment qFavoriteTreatment = QFavoriteTreatment.favoriteTreatment;
    final JPAQuery<FavoriteTreatment> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(FavoriteTreatment.class));
    var favoriteTreatmentList = querydsl.applySorting(pageable.getSort(), query)
            .from(qFavoriteTreatment)
            .where(predicate)
            .limit(pageable.getPageSize())
            .offset(pageable.getOffset())
            .fetch();
    List<FavoriteTreatmentDto> resultList = favoriteTreatmentList.stream()
            .map(favoriteTreatment -> toFavoriteTreatmentDto(favoriteTreatment))
            .collect(Collectors.toList());
    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

}
