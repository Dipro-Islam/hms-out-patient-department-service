package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.FavoriteDto;
import co.egen.somch.common.service.CurrentEmployeeProvider;
import co.egen.somch.opd.controller.request_dto.FavoriteSearchDto;
import co.egen.somch.opd.controller.response_dto.FavoriteByLookupEnumResponse;
import co.egen.somch.opd.entity.Favorite;
import co.egen.somch.opd.entity.QFavorite;
import co.egen.somch.opd.repository.FavoriteRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.enums.FavoriteSortKey;
import co.egen.somch.opd.service.enums.PrescriptionTemplateSortKey;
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
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.common.utill.PageSortUtil.getSort;
import static co.egen.somch.opd.service.predicate.FavoritePredicateService.getFavoritePredicate;
import static co.egen.somch.opd.service.transform.FavoriteTransform.*;

@Service
@AllArgsConstructor
public class FavoriteService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final FavoriteRepository favoriteRepository;
  private final CurrentEmployeeProvider currentEmployeeProvider;

  @Transactional
  public FavoriteDto saveFavorite(FavoriteDto favoriteDto) {
    Favorite favorite = mapFavorite(favoriteDto);
    favorite.setDoctorId(currentEmployeeProvider.getCurrentEmployee().getUserId());
    return mapFavoriteDto(favoriteRepository.save(favorite));
  }

  public List<FavoriteByLookupEnumResponse<FavoriteDto>> getFavoriteListByEnumKeyListAndSearch(FavoriteSearchDto searchDto) {
    Predicate predicate = getFavoritePredicate(searchDto);
    List<Favorite> favoriteList = getFavorites(searchDto, predicate);
    return searchDto.getFavoriteEnumTypeList()
        .stream()
        .map(key -> mapToFavoriteByLookupEnumResponse(key, favoriteList))
        .collect(Collectors.toList());
  }

  public Page<FavoriteDto> searchFavoriteList(FavoriteSearchDto searchDto) {
    //todo need to update
    searchDto.setDoctorId(currentEmployeeProvider.getCurrentEmployee().getUserId());
    Predicate predicate = getFavoritePredicate(searchDto);
    List<Favorite> favoriteList = getFavorites(searchDto, predicate);
    List<FavoriteDto> resultList = favoriteList.stream()
        .map(favorite -> mapFavoriteDto(favorite))
        .collect(Collectors.toList());
    return new PageImpl<>(resultList);
  }

  public Page<FavoriteDto> searchFavoritePage(FavoriteSearchDto searchDto) {
    //todo need to update
    searchDto.setDoctorId(currentEmployeeProvider.getCurrentEmployee().getUserId());
    Predicate predicate = getFavoritePredicate(searchDto);
    Pageable pageable = getPageable(searchDto, FavoriteSortKey.sortKeyMap);
    final QFavorite qFavorite = QFavorite.favorite;
    final JPAQuery<Favorite> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(Favorite.class));

    List<Favorite> favoriteList = querydsl.applySorting(pageable.getSort(), query).from(qFavorite)
        .where(predicate)
        .fetch();
    List<FavoriteDto> resultList = favoriteList.stream()
        .map(favorite -> mapFavoriteDto(favorite))
        .collect(Collectors.toList());
    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  private List<Favorite> getFavorites(FavoriteSearchDto searchDto, Predicate predicate) {
    Sort sort = getSort(searchDto, FavoriteSortKey.sortKeyMap);
    final QFavorite qFavorite = QFavorite.favorite;
    final JPAQuery<Favorite> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(Favorite.class));
    return querydsl.applySorting(sort, query).from(qFavorite)
        .where(predicate)
        .fetch();
  }

  @Transactional
  public void disableFavorite(String id) {
    Favorite favorite = entityValidationService.validateFavorite(id);
    if (Objects.nonNull(favorite)) {
      favorite.setEnabled(false);
    }
  }
}
