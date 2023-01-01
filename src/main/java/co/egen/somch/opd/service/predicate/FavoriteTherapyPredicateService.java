package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.FavoriteTherapySearchDto;
import co.egen.somch.opd.entity.QFavoriteTherapy;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.springframework.util.StringUtils;

public class FavoriteTherapyPredicateService {

  private static final QFavoriteTherapy qFavoriteTherapy = QFavoriteTherapy.favoriteTherapy;

  public static Predicate getFavoriteTherapyPredicate(FavoriteTherapySearchDto favoriteTherapySearchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    if (!StringUtils.isEmpty(favoriteTherapySearchDto.getPrescribedById())) {
      builder.and(qFavoriteTherapy.prescribedById.eq(favoriteTherapySearchDto.getPrescribedById()));
    }
    if (!StringUtils.isEmpty(favoriteTherapySearchDto.getPrescribedByName())) {
      builder.and(qFavoriteTherapy.prescribedByName.eq(favoriteTherapySearchDto.getPrescribedByName()));
    }
    if (!StringUtils.isEmpty(favoriteTherapySearchDto.getDepartmentId())) {
      builder.and(qFavoriteTherapy.departmentId.eq(favoriteTherapySearchDto.getDepartmentId()));
    }
    if (!StringUtils.isEmpty(favoriteTherapySearchDto.getDepartmentName())) {
      builder.and(qFavoriteTherapy.departmentName.eq(favoriteTherapySearchDto.getDepartmentName()));
    }
    builder.and(qFavoriteTherapy.enabled.eq(true));
    return builder;
  }
}
