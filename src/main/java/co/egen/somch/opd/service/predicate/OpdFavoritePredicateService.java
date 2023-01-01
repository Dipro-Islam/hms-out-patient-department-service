package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.FavoriteSearchDto;
import co.egen.somch.opd.entity.QOpdFavorite;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

public class OpdFavoritePredicateService {
  private static final QOpdFavorite favorite = QOpdFavorite.opdFavorite;

  public static Predicate getFavoritePredicate(FavoriteSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    if (!StringUtils.isEmpty(searchDto.getPrescribedById())) {
      builder.and(favorite.prescribedById.eq(searchDto.getPrescribedById()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescribedByName())) {
      builder.and(favorite.prescribedByName.eq(searchDto.getPrescribedByName()));
    }
    if (!StringUtils.isEmpty(searchDto.getDepartmentId())) {
      builder.and(favorite.departmentId.eq(searchDto.getDepartmentId()));
    }
    /*if (!StringUtils.isEmpty(searchDto.getFavouriteItemName())) {
      builder.and(favorite.favouriteItemName.likeIgnoreCase(
          "%" + searchDto.getFavouriteItemName().toLowerCase() + "%"
      ));
    }*/
    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailNcId())) {
      builder.and(favorite.opdLookupDetailNcId.eq(searchDto.getOpdLookupDetailNcId()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getFavoriteEnumTypeList())) {
      builder.and(favorite.favoriteType.in(searchDto.getFavoriteEnumTypeList()));
    }

    builder.and(favorite.enabled.eq(true));
    return builder;
  }
}
