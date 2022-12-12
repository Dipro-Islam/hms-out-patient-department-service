package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.FavoriteTreatmentSearchDto;
import co.egen.somch.opd.entity.QFavoriteTreatment;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;

public class FavoriteTreatmentPredicateService {

  private static final QFavoriteTreatment qFavoriteTreatment = QFavoriteTreatment.favoriteTreatment;

  public static Predicate getPredicate(FavoriteTreatmentSearchDto favoriteTreatmentSearchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    /*if (!StringUtils.isEmpty(favoriteTreatmentSearchDto.getDoctorId())) {
      builder.and(medicationDose.favoriteMedication.doctorId.eq(favoriteTreatmentSearchDto.getDoctorId()));
    }
    if (!StringUtils.isEmpty(favoriteTreatmentSearchDto.get())) {
      builder.and(medicationDose.favoriteMedication.departmentId.eq(favoriteTreatmentSearchDto.getDepartmentId()));
    }
    if (!StringUtils.isEmpty(favoriteTreatmentSearchDto.getGenericName())) {
      builder.and(medicationDose.favoriteMedication.genericName.containsIgnoreCase(favoriteTreatmentSearchDto.getGenericName()));
    }
    if (!StringUtils.isEmpty(favoriteTreatmentSearchDto.getMedicineName())) {
      builder.and(medicationDose.favoriteMedication.medicineName.containsIgnoreCase(favoriteTreatmentSearchDto.getMedicineName()));
    }*/

    builder.and(qFavoriteTreatment.enabled.eq(true));
    return builder;
  }
}
