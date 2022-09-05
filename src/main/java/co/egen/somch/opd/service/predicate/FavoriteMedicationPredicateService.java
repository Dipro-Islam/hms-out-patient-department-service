package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.FavoriteMedicationSearchDto;
import co.egen.somch.opd.entity.QFavoriteMedication;
import co.egen.somch.opd.entity.QFavoriteMedicationDose;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class FavoriteMedicationPredicateService {
  private static final QFavoriteMedicationDose medicationDose = QFavoriteMedicationDose.favoriteMedicationDose;

  public static Predicate getFavoriteMedicationPredicate(FavoriteMedicationSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    if (!StringUtils.isEmpty(searchDto.getDoctorId())) {
      builder.and(medicationDose.favoriteMedication.doctorId.eq(searchDto.getDoctorId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDepartmentId())) {
      builder.and(medicationDose.favoriteMedication.departmentId.eq(searchDto.getDepartmentId()));
    }
    if (!StringUtils.isEmpty(searchDto.getGenericName())) {
      builder.and(medicationDose.favoriteMedication.genericName.containsIgnoreCase(searchDto.getGenericName()));
    }
    if (!StringUtils.isEmpty(searchDto.getMedicineName())) {
      builder.and(medicationDose.favoriteMedication.medicineName.containsIgnoreCase(searchDto.getMedicineName()));
    }

    builder.and(medicationDose.favoriteMedication.enabled.eq(true));
    return builder;
  }
}
