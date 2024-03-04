package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.FavoriteInvestigationDto;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.opd.controller.request_dto.FavoriteInvestigationSearchDto;
import co.egen.somch.opd.entity.FavoriteInvestigation;
import co.egen.somch.opd.entity.QFavoriteInvestigation;
import co.egen.somch.opd.repository.FavoriteInvestigationRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.enums.FavoriteInvestigationSortKey;
import co.egen.somch.opd.service.enums.FavoriteSortKey;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.common.utill.PageSortUtil.getSort;
import static co.egen.somch.opd.service.predicate.FavoriteInvestigationPredicateService.getFavoriteInvestigationPredicate;
import static co.egen.somch.opd.service.transform.FavoriteInvestigationTransform.mapFavoriteInvestigation;
import static co.egen.somch.opd.service.transform.FavoriteInvestigationTransform.mapFavoriteInvestigationDto;

@Service
@AllArgsConstructor
public class FavoriteInvestigationService {

  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final FavoriteInvestigationRepository favoriteInvestigationRepository;
  private final CurrentEmployeeProvider currentEmployeeProvider;

  @org.springframework.transaction.annotation.Transactional
  public FavoriteInvestigationDto saveFavoriteInvestigation(FavoriteInvestigationDto favoriteInvestigationDto) {
    FavoriteInvestigation favoriteInvestigation = mapFavoriteInvestigation(favoriteInvestigationDto);
    favoriteInvestigation.setPrescribedById(currentEmployeeProvider.getCurrentEmployee().getId());
    favoriteInvestigation.setPrescribedByName(currentEmployeeProvider.getCurrentEmployee().getFullName());
    return mapFavoriteInvestigationDto(favoriteInvestigationRepository.save(favoriteInvestigation));
  }

  public Page<FavoriteInvestigationDto> searchFavoriteInvestigationPage(FavoriteInvestigationSearchDto searchDto) {
    searchDto.setPrescribedById(currentEmployeeProvider.getCurrentEmployee().getId());
    searchDto.setPrescribedByName(currentEmployeeProvider.getCurrentEmployee().getFullName());
    Predicate predicate = getFavoriteInvestigationPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, FavoriteInvestigationSortKey.sortKeyMap);

    final QFavoriteInvestigation qFavoriteInvestigation = QFavoriteInvestigation.favoriteInvestigation;
    final JPAQuery<FavoriteInvestigation> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(FavoriteInvestigation.class));

    var favoriteInvestigationList = querydsl.applySorting(pageable.getSort(), query)
            .from(qFavoriteInvestigation)
            .where(predicate)
            .limit(pageable.getPageSize())
            .offset(pageable.getOffset())
            .fetch();

    List<FavoriteInvestigationDto> resultList = favoriteInvestigationList.stream()
            .map(favoriteInvestigation -> mapFavoriteInvestigationDto(favoriteInvestigation))
            .collect(Collectors.toList());
    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<FavoriteInvestigationDto> searchFavoriteInvestigationList(FavoriteInvestigationSearchDto searchDto) {
    //todo need to update
    searchDto.setPrescribedById(currentEmployeeProvider.getCurrentEmployee().getId());
    searchDto.setPrescribedByName(currentEmployeeProvider.getCurrentEmployee().getFullName());
    Predicate predicate = getFavoriteInvestigationPredicate(searchDto);
    Sort sort = getSort(searchDto, FavoriteSortKey.sortKeyMap);

    final QFavoriteInvestigation qFavoriteInvestigation = QFavoriteInvestigation.favoriteInvestigation;
    final JPAQuery<FavoriteInvestigation> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(FavoriteInvestigation.class));
    List<FavoriteInvestigation> favoriteInvestigationList = querydsl.applySorting(sort, query).from(qFavoriteInvestigation)
            .where(predicate)
            .fetch();
    List<FavoriteInvestigationDto> resultList = favoriteInvestigationList.stream()
            .map(favorite -> mapFavoriteInvestigationDto(favorite))
            .collect(Collectors.toList());
    return new PageImpl<>(resultList);
  }

  @org.springframework.transaction.annotation.Transactional
  public void disableFavoriteInvestigation(String id) {
    FavoriteInvestigation favoriteInvestigation = entityValidationService.validateFavoriteInvestigation(id);
    if (Objects.nonNull(favoriteInvestigation)) {
      favoriteInvestigation.setEnabled(false);
      this.favoriteInvestigationRepository.save(favoriteInvestigation);
    }

  }
}
