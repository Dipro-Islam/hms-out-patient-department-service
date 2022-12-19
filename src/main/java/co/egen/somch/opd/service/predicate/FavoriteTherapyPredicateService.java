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
    if (!StringUtils.isEmpty(favoriteTherapySearchDto.getId())) {
      builder.and(qFavoriteTherapy.doctorId.eq(favoriteTherapySearchDto.getId()));
    }
    if (!StringUtils.isEmpty(favoriteTherapySearchDto.getDoctorId())) {
      builder.and(qFavoriteTherapy.doctorId.eq(favoriteTherapySearchDto.getDoctorId()));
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
