package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.FavoriteDoseDto;
import co.egen.somch.opd.entity.FavoriteDose;

public class FavoriteDoseTransform {
  public static FavoriteDoseDto mapFavoriteDoseDto(FavoriteDose favoriteDose) {
    return FavoriteDoseDto.builder()
        .id(favoriteDose.getId())
        .dosageId(favoriteDose.getDosageId())
        .dosageName(favoriteDose.getDosageName())
        .dosageQuantity(favoriteDose.getDosageQuantity())
        .duration(favoriteDose.getDuration())
        .durationUnitId(favoriteDose.getDurationUnitId())
        .durationUnitName(favoriteDose.getDurationUnitName())
        .itemQuantity(favoriteDose.getItemQuantity())
        .instructionId(favoriteDose.getInstructionId())
        .instructionName(favoriteDose.getInstructionName())
        .strength(favoriteDose.getStrength())
        .medicineNote(favoriteDose.getMedicineNote())
        .doseSequence(favoriteDose.getDoseSequence())
        .doseReferenceId(favoriteDose.getDoseReferenceId())
        .createdDate(favoriteDose.getCreatedDate())
        .lastModifiedDate(favoriteDose.getLastModifiedDate())
        .build();
  }

  public static FavoriteDose mapFavoriteDose(FavoriteDoseDto favoriteDoseDto) {
    return FavoriteDose.builder()
        .id(favoriteDoseDto.getId())
        .dosageId(favoriteDoseDto.getDosageId())
        .dosageName(favoriteDoseDto.getDosageName())
        .dosageQuantity(favoriteDoseDto.getDosageQuantity())
        .duration(favoriteDoseDto.getDuration())
        .durationUnitId(favoriteDoseDto.getDurationUnitId())
        .durationUnitName(favoriteDoseDto.getDurationUnitName())
        .instructionId(favoriteDoseDto.getInstructionId())
        .instructionName(favoriteDoseDto.getInstructionName())
        .itemQuantity(favoriteDoseDto.getItemQuantity())
        .strength(favoriteDoseDto.getStrength())
        .medicineNote(favoriteDoseDto.getMedicineNote())
        .doseSequence(favoriteDoseDto.getDoseSequence())
        .doseReferenceId(favoriteDoseDto.getDoseReferenceId())
        .build();
  }
}
