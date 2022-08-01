package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.FavoriteMedicationDoseDto;
import co.egen.somch.common.enums.opd_service.MedicationType;
import co.egen.somch.opd.entity.FavoriteDose;
import co.egen.somch.opd.entity.FavoriteMedication;
import co.egen.somch.opd.entity.FavoriteMedicationDose;

import java.util.List;
import java.util.stream.Collectors;

public class FavoriteMedicationDoseTransform {
  public static FavoriteMedicationDoseDto mapFavoriteMedicationDoseDto(FavoriteMedicationDose favoriteMedicationDose) {
    return FavoriteMedicationDoseDto.builder()
        .id(favoriteMedicationDose.getId())
        .favoriteMedicationId(favoriteMedicationDose.getFavoriteMedicationId())
        .favoriteDoseId(favoriteMedicationDose.getFavoriteDoseId())
        .referenceId(favoriteMedicationDose.getReferenceId())
        .medicationType(favoriteMedicationDose.getMedicationType())
        .build();
  }

  public static FavoriteMedicationDose mapFavoriteMedicationDose(FavoriteMedication favoriteMedication, FavoriteDose favoriteDose, MedicationType medicationType) {
    return FavoriteMedicationDose.builder()
        .favoriteDose(favoriteDose)
        .favoriteDoseId(favoriteDose.getId())
        .favoriteMedication(favoriteMedication)
        .favoriteMedicationId(favoriteMedication.getId())
        .referenceId(favoriteMedication.getReferenceId())
        .medicationType(medicationType)
        .build();
  }
}
