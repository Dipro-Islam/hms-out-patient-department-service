package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.OpdFavoriteDto;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.opd.controller.request_dto.FavoriteSearchDto;
import co.egen.somch.opd.controller.response_dto.FavoriteByLookupEnumResponse;
import co.egen.somch.opd.entity.OpdFavorite;
import co.egen.somch.opd.entity.QOpdFavorite;
import co.egen.somch.opd.repository.OpdFavoriteRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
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
import static co.egen.somch.opd.service.predicate.OpdFavoritePredicateService.getFavoritePredicate;
import static co.egen.somch.opd.service.transform.OpdFavoriteTransform.*;

@Service
@AllArgsConstructor
public class OpdFavoriteService {

  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final OpdFavoriteRepository opdFavoriteRepository;
  private final CurrentEmployeeProvider currentEmployeeProvider;

  @org.springframework.transaction.annotation.Transactional
  public OpdFavoriteDto saveFavorite(OpdFavoriteDto opdFavoriteDto) {
    OpdFavorite opdFavorite = mapFavorite(opdFavoriteDto);
    opdFavorite.setPrescribedById(currentEmployeeProvider.getCurrentEmployee().getId());
    opdFavorite.setPrescribedByName(currentEmployeeProvider.getCurrentEmployee().getFullName());
    return mapFavoriteDto(opdFavoriteRepository.save(opdFavorite));
  }

  public List<FavoriteByLookupEnumResponse<OpdFavoriteDto>> getFavoriteListByEnumKeyListAndSearch(
    FavoriteSearchDto searchDto) {
    Predicate predicate = getFavoritePredicate(searchDto);
    List<OpdFavorite> opdFavoriteList = getFavorites(searchDto, predicate);
    return searchDto.getFavoriteEnumTypeList()
        .stream()
        .map(key -> mapToFavoriteByLookupEnumResponse(key, opdFavoriteList))
        .collect(Collectors.toList());
  }

  public Page<OpdFavoriteDto> searchFavoriteList(FavoriteSearchDto searchDto) {
    searchDto.setPrescribedById(currentEmployeeProvider.getCurrentEmployee().getId());
    searchDto.setPrescribedByName(currentEmployeeProvider.getCurrentEmployee().getFullName());
    Predicate predicate = getFavoritePredicate(searchDto);
    List<OpdFavorite> opdFavoriteList = getFavorites(searchDto, predicate);
    List<OpdFavoriteDto> resultList = opdFavoriteList.stream()
        .map(favorite -> mapFavoriteDto(favorite))
        .collect(Collectors.toList());
    return new PageImpl<>(resultList);
  }

  public Page<OpdFavoriteDto> searchFavoritePage(FavoriteSearchDto searchDto) {
    searchDto.setPrescribedById(currentEmployeeProvider.getCurrentEmployee().getId());
    searchDto.setPrescribedByName(currentEmployeeProvider.getCurrentEmployee().getFullName());
    Predicate predicate = getFavoritePredicate(searchDto);
    Pageable pageable = getPageable(searchDto, FavoriteSortKey.sortKeyMap);
    final QOpdFavorite qFavorite = QOpdFavorite.opdFavorite;
    final JPAQuery<OpdFavorite> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(OpdFavorite.class));
    List<OpdFavorite> opdFavoriteList = querydsl.applySorting(pageable.getSort(), query).from(qFavorite)
        .where(predicate)
        .fetch();
    List<OpdFavoriteDto> resultList = opdFavoriteList.stream()
        .map(favorite -> mapFavoriteDto(favorite))
        .collect(Collectors.toList());
    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  private List<OpdFavorite> getFavorites(FavoriteSearchDto searchDto, Predicate predicate) {
    Sort sort = getSort(searchDto, FavoriteSortKey.sortKeyMap);
    final QOpdFavorite qFavorite = QOpdFavorite.opdFavorite;
    final JPAQuery<OpdFavorite> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(OpdFavorite.class));
    return querydsl.applySorting(sort, query).from(qFavorite)
        .where(predicate)
        .fetch();
  }

  @org.springframework.transaction.annotation.Transactional
  public void disableFavorite(String id) {
    OpdFavorite opdFavorite = entityValidationService.validateFavorite(id);
    if (Objects.nonNull(opdFavorite)) {
      opdFavorite.setEnabled(false);
    }
  }

}
