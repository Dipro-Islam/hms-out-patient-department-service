package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.FavoriteTreatmentSearchDto;
import co.egen.somch.opd.entity.QFavoriteMedicationDose;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class FavoriteTreatmentPredicateService {
  private static final QFavoriteMedicationDose medicationDose = QFavoriteMedicationDose.favoriteMedicationDose;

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

    builder.and(medicationDose.favoriteMedication.enabled.eq(true));
    return builder;
  }
}
