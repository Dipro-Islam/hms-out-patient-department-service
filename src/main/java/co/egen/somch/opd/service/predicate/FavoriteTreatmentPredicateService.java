package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.FavoriteTreatmentSearchDto;
import co.egen.somch.opd.entity.QFavoriteTreatment;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.springframework.util.StringUtils;

public class FavoriteTreatmentPredicateService {

  private static final QFavoriteTreatment qFavoriteTreatment = QFavoriteTreatment.favoriteTreatment;

  public static Predicate getFavoriteTreatmentPredicate(FavoriteTreatmentSearchDto favoriteTreatmentSearchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    if (!StringUtils.isEmpty(favoriteTreatmentSearchDto.getPrescribedById())) {
      builder.and(qFavoriteTreatment.prescribedById.eq(favoriteTreatmentSearchDto.getPrescribedById()));
    }
    if (!StringUtils.isEmpty(favoriteTreatmentSearchDto.getPrescribedByName())) {
      builder.and(qFavoriteTreatment.prescribedByName.eq(favoriteTreatmentSearchDto.getPrescribedByName()));
    }
    if (!StringUtils.isEmpty(favoriteTreatmentSearchDto.getDepartmentId())) {
      builder.and(qFavoriteTreatment.departmentId.eq(favoriteTreatmentSearchDto.getDepartmentId()));
    }
    if (!StringUtils.isEmpty(favoriteTreatmentSearchDto.getDepartmentName())) {
      builder.and(qFavoriteTreatment.departmentName.eq(favoriteTreatmentSearchDto.getDepartmentName()));
    }
    builder.and(qFavoriteTreatment.enabled.eq(true));
    return builder;
  }
}
