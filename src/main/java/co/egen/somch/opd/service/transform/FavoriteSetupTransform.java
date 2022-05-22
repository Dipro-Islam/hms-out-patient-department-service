package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.FavoriteSetupDto;
import co.egen.somch.opd.entity.FavoriteSetup;

public class FavoriteSetupTransform {
  public static FavoriteSetupDto prepareFavoriteSetupDto(FavoriteSetup favoriteSetup, FavoriteSetupDto.FavoriteSetupDtoBuilder builderDto) {
    return builderDto
        .id(favoriteSetup.getId())
        .name(favoriteSetup.getName())
        .departmentId(favoriteSetup.getDepartmentId())
        .departmentName(favoriteSetup.getDepartmentName())
        .doctorId(favoriteSetup.getDoctorId())
        .favouriteItemId(favoriteSetup.getFavouriteItemId())
        .favouriteValue(favoriteSetup.getFavouriteValue())
        .brandNameId(favoriteSetup.getBrandNameId())
        .dosage(favoriteSetup.getDosage())
        .duration(favoriteSetup.getDuration())
        .medicineInstruction(favoriteSetup.getMedicineInstruction())
        .route(favoriteSetup.getRoute())
        .continueIndicator(favoriteSetup.getContinueIndicator())
        .itemQuantity(favoriteSetup.getItemQuantity())
        .strength(favoriteSetup.getStrength())
        .brandNameUniqueId(favoriteSetup.getBrandNameUniqueId())
        .lookupId(favoriteSetup.getLookupId())
        .departmentStatus(favoriteSetup.getDepartmentStatus())
        .genericBarcode(favoriteSetup.getGenericBarcode())
        .createdDate(favoriteSetup.getCreatedDate())
        .lastModifiedDate(favoriteSetup.getLastModifiedDate())
        .build();
  }

  public static FavoriteSetup prepareFavoriteSetup(FavoriteSetup.FavoriteSetupBuilder builder, FavoriteSetupDto favoriteSetupDto) {
    return builder
        .name(favoriteSetupDto.getName())
        .departmentId(favoriteSetupDto.getDepartmentId())
        .departmentName(favoriteSetupDto.getDepartmentName())
        .doctorId(favoriteSetupDto.getDoctorId())
        .favouriteItemId(favoriteSetupDto.getFavouriteItemId())
        .favouriteValue(favoriteSetupDto.getFavouriteValue())
        .brandNameId(favoriteSetupDto.getBrandNameId())
        .dosage(favoriteSetupDto.getDosage())
        .duration(favoriteSetupDto.getDuration())
        .medicineInstruction(favoriteSetupDto.getMedicineInstruction())
        .route(favoriteSetupDto.getRoute())
        .continueIndicator(favoriteSetupDto.getContinueIndicator())
        .itemQuantity(favoriteSetupDto.getItemQuantity())
        .strength(favoriteSetupDto.getStrength())
        .brandNameUniqueId(favoriteSetupDto.getBrandNameUniqueId())
        .lookupId(favoriteSetupDto.getLookupId())
        .departmentStatus(favoriteSetupDto.getDepartmentStatus())
        .genericBarcode(favoriteSetupDto.getGenericBarcode())
        .build();
  }
}
