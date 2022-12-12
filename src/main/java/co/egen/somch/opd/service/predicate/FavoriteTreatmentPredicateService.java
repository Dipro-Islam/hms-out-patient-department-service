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
    if (!StringUtils.isEmpty(favoriteTreatmentSearchDto.getId())) {
      builder.and(qFavoriteTreatment.doctorId.eq(favoriteTreatmentSearchDto.getId()));
    }
    if (!StringUtils.isEmpty(favoriteTreatmentSearchDto.getDoctorId())) {
      builder.and(qFavoriteTreatment.doctorId.eq(favoriteTreatmentSearchDto.getDoctorId()));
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
