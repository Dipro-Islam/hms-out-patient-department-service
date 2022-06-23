package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.FavoriteMedicationDto;
import co.egen.somch.opd.entity.FavoriteMedication;

public class FavoriteMedicationTransform {
  public static FavoriteMedicationDto mapFavoriteMedicationDto(FavoriteMedication favoriteMedication) {
    return FavoriteMedicationDto.builder()
        .id(favoriteMedication.getId())
        .medicationType(favoriteMedication.getMedicationType())
        .itemId(favoriteMedication.getItemId())
        .itemName(favoriteMedication.getItemName())
        .doctorId(favoriteMedication.getDoctorId())
        .departmentId(favoriteMedication.getDepartmentId())
        .departmentName(favoriteMedication.getDepartmentName())
        .medicinePackTypeId(favoriteMedication.getMedicinePackTypeId())
        .medicinePackTypeName(favoriteMedication.getMedicinePackTypeName())
        .genericId(favoriteMedication.getGenericId())
        .genericName(favoriteMedication.getGenericName())
        .brandId(favoriteMedication.getBrandId())
        .brandName(favoriteMedication.getBrandName())
        .routeId(favoriteMedication.getRouteId())
        .routeName(favoriteMedication.getRouteName())
        .continueIndicator(favoriteMedication.getContinueIndicator())
        .detailNote(favoriteMedication.getDetailNote())
        .medicationSequence(favoriteMedication.getMedicationSequence())
        .medicationReferenceId(favoriteMedication.getMedicationReferenceId())
        .createdDate(favoriteMedication.getCreatedDate())
        .lastModifiedDate(favoriteMedication.getLastModifiedDate())
        .build();
  }

  public static FavoriteMedication mapFavoriteMedication(FavoriteMedicationDto favoriteMedicationDto) {
    return FavoriteMedication.builder()
        .id(favoriteMedicationDto.getId())
        .medicationType(favoriteMedicationDto.getMedicationType())
        .itemId(favoriteMedicationDto.getItemId())
        .itemName(favoriteMedicationDto.getItemName())
        .doctorId(favoriteMedicationDto.getDoctorId())
        .departmentId(favoriteMedicationDto.getDepartmentId())
        .departmentName(favoriteMedicationDto.getDepartmentName())
        .medicinePackTypeId(favoriteMedicationDto.getMedicinePackTypeId())
        .medicinePackTypeName(favoriteMedicationDto.getMedicinePackTypeName())
        .genericId(favoriteMedicationDto.getGenericId())
        .genericName(favoriteMedicationDto.getGenericName())
        .brandId(favoriteMedicationDto.getBrandId())
        .brandName(favoriteMedicationDto.getBrandName())
        .routeId(favoriteMedicationDto.getRouteId())
        .routeName(favoriteMedicationDto.getRouteName())
        .continueIndicator(favoriteMedicationDto.getContinueIndicator())
        .detailNote(favoriteMedicationDto.getDetailNote())
        .medicationSequence(favoriteMedicationDto.getMedicationSequence())
        .medicationReferenceId(favoriteMedicationDto.getMedicationReferenceId())
        .build();
  }
}
