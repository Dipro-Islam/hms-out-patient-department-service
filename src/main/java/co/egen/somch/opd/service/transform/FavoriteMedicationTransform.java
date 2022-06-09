package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.FavoriteMedicationDto;
import co.egen.somch.opd.entity.FavoriteMedication;

public class FavoriteMedicationTransform {
  public static FavoriteMedicationDto mapFavoriteMedicationDto(FavoriteMedication favoriteMedication) {
    return FavoriteMedicationDto.builder()
        .id(favoriteMedication.getId())
        .brandId(favoriteMedication.getBrandId())
        .brandName(favoriteMedication.getBrandName())
        .departmentId(favoriteMedication.getDepartmentId())
        .departmentName(favoriteMedication.getDepartmentName())
        .doctorId(favoriteMedication.getDoctorId())
        .genericId(favoriteMedication.getGenericId())
        .genericName(favoriteMedication.getGenericName())
        .itemId(favoriteMedication.getItemId())
        .itemName(favoriteMedication.getItemName())
        .routeId(favoriteMedication.getRouteId())
        .routeName(favoriteMedication.getRouteName())
        .continueIndicator(favoriteMedication.getContinueIndicator())
        .detailNote(favoriteMedication.getDetailNote())
        .medicinePackTypeId(favoriteMedication.getMedicinePackTypeId())
        .medicinePackTypeName(favoriteMedication.getMedicinePackTypeName())
        //.mixDoseIndicator(favoriteMedication.getMixDoseIndicator())
       //.mixDoseReferenceId(favoriteMedication.getMixDoseReferenceId())
        .createdDate(favoriteMedication.getCreatedDate())
        .lastModifiedDate(favoriteMedication.getLastModifiedDate())
        .build();
  }

  public static FavoriteMedication mapFavoriteMedication(FavoriteMedicationDto favoriteMedicationDto) {
    return FavoriteMedication.builder()
        .id(favoriteMedicationDto.getId())
        .brandId(favoriteMedicationDto.getBrandId())
        .brandName(favoriteMedicationDto.getBrandName())
        .departmentId(favoriteMedicationDto.getDepartmentId())
        .departmentName(favoriteMedicationDto.getDepartmentName())
        .doctorId(favoriteMedicationDto.getDoctorId())
        .genericId(favoriteMedicationDto.getGenericId())
        .genericName(favoriteMedicationDto.getGenericName())
        .itemId(favoriteMedicationDto.getItemId())
        .itemName(favoriteMedicationDto.getItemName())
        .routeId(favoriteMedicationDto.getRouteId())
        .routeName(favoriteMedicationDto.getRouteName())
        .continueIndicator(favoriteMedicationDto.getContinueIndicator())
        .detailNote(favoriteMedicationDto.getDetailNote())
        .medicinePackTypeId(favoriteMedicationDto.getMedicinePackTypeId())
        .medicinePackTypeName(favoriteMedicationDto.getMedicinePackTypeName())
        //.mixDoseIndicator(favoriteMedicationDto.getMixDoseIndicator())
        //.mixDoseReferenceId(favoriteMedicationDto.getMixDoseReferenceId())
        .build();
  }
}
