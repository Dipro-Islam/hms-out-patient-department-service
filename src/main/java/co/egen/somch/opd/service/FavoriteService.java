package co.egen.somch.opd.service;

import co.egen.somch.common.service.CurrentEmployeeProvider;
import co.egen.somch.opd.controller.request_dto.FavoriteSearchDto;
import co.egen.somch.opd.controller.response_dto.FavoriteByLookupEnumResponse;
import co.egen.somch.opd.dto.FavoriteDto;
import co.egen.somch.opd.entity.Favorite;
import co.egen.somch.opd.entity.QFavorite;
import co.egen.somch.opd.repository.FavoriteRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.stream.Collectors;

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
    System.out.println(currentEmployeeProvider.getCurrentEmployee().getUserId());
    System.out.println(currentEmployeeProvider.getCurrentEmployee().getEmail());
    System.out.println(currentEmployeeProvider.getCurrentEmployee().getUsername());
    favorite.setDoctorId(currentEmployeeProvider.getCurrentEmployee().getUserId());
    return mapFavoriteDto(favoriteRepository.save(favorite));
  }

  public List<FavoriteByLookupEnumResponse<FavoriteDto>> getFavoriteListByEnumKeyListAndSearch(FavoriteSearchDto searchDto) {
    Predicate predicate = getFavoritePredicate(searchDto);
    List<Favorite> favoriteList = getFavorites(predicate);
    return searchDto.getFavoriteEnumTypeList()
        .stream()
        .map(key -> mapToFavoriteByLookupEnumResponse(key, favoriteList))
        .collect(Collectors.toList());
  }

  public Page<FavoriteDto> searchFavoriteList(FavoriteSearchDto searchDto) {
    Predicate predicate = getFavoritePredicate(searchDto);
    List<Favorite> favoriteList = getFavorites(predicate);
    List<FavoriteDto> resultList = favoriteList.stream()
        .map(favorite -> mapFavoriteDto(favorite))
        .collect(Collectors.toList());
    return new PageImpl<>(resultList);
  }

  private List<Favorite> getFavorites(Predicate predicate) {
    final QFavorite qFavorite = QFavorite.favorite;
    final JPAQuery<Favorite> query = new JPAQuery<>(entityManager);
    return query.from(qFavorite)
        .where(predicate)
        .fetch();
  }
}
