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

  public static void prepareFavoriteSetup(FavoriteSetup favoriteSetup, FavoriteSetupDto favoriteSetupDto) {
    favoriteSetup.setName(favoriteSetupDto.getName());
    favoriteSetup.setDepartmentId(favoriteSetupDto.getDepartmentId());
    favoriteSetup.setDepartmentName(favoriteSetupDto.getDepartmentName());
    favoriteSetup.setDoctorId(favoriteSetupDto.getDoctorId());
    favoriteSetup.setFavouriteItemId(favoriteSetupDto.getFavouriteItemId());
    favoriteSetup.setFavouriteValue(favoriteSetupDto.getFavouriteValue());
    favoriteSetup.setBrandNameId(favoriteSetupDto.getBrandNameId());
    favoriteSetup.setDosage(favoriteSetupDto.getDosage());
    favoriteSetup.setDuration(favoriteSetupDto.getDuration());
    favoriteSetup.setMedicineInstruction(favoriteSetupDto.getMedicineInstruction());
    favoriteSetup.setRoute(favoriteSetupDto.getRoute());
    favoriteSetup.setContinueIndicator(favoriteSetupDto.getContinueIndicator());
    favoriteSetup.setItemQuantity(favoriteSetupDto.getItemQuantity());
    favoriteSetup.setStrength(favoriteSetupDto.getStrength());
    favoriteSetup.setBrandNameUniqueId(favoriteSetupDto.getBrandNameUniqueId());
    favoriteSetup.setLookupId(favoriteSetupDto.getLookupId());
    favoriteSetup.setDepartmentStatus(favoriteSetupDto.getDepartmentStatus());
    favoriteSetup.setGenericBarcode(favoriteSetupDto.getGenericBarcode());
  }
}
