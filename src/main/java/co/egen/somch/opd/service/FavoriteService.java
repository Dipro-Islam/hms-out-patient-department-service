package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.FavoriteSearchDto;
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
import static co.egen.somch.opd.service.transform.FavoriteTransform.mapFavorite;
import static co.egen.somch.opd.service.transform.FavoriteTransform.mapFavoriteDto;

@Service
@AllArgsConstructor
public class FavoriteService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final FavoriteRepository favoriteRepository;

  @Transactional
  public FavoriteDto saveFavorite(FavoriteDto favoriteDto) {
    Favorite favorite = mapFavorite(favoriteDto);
    return mapFavoriteDto(favoriteRepository.save(favorite));
  }

  public Page<FavoriteDto> searchFavoriteList(FavoriteSearchDto searchDto) {
    Predicate predicate = getFavoritePredicate(searchDto);

    final QFavorite qFavorite = QFavorite.favorite;
    final JPAQuery<Favorite> query = new JPAQuery<>(entityManager);

    var favoriteList = query.from(qFavorite)
        .where(predicate)
        .fetch();

    List<FavoriteDto> resultList = favoriteList.stream()
        .map(favorite -> mapFavoriteDto(favorite))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
