package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.FavoriteSetupDto;
import co.egen.somch.opd.entity.FavoriteSetup;

public class FavoriteSetupTransform {
  public static FavoriteSetupDto prepareFavoriteSetupDto(FavoriteSetup favoriteSetup, FavoriteSetupDto favoriteSetupDto) {
    return favoriteSetupDto
        .setId(favoriteSetup.getId())
        .setName(favoriteSetup.getName())
        .setDepartmentId(favoriteSetup.getDepartmentId())
        .setDepartmentName(favoriteSetup.getDepartmentName())
        .setDoctorId(favoriteSetup.getDoctorId())
        .setFavouriteItemId(favoriteSetup.getFavouriteItemId())
        .setFavouriteValue(favoriteSetup.getFavouriteValue())
        .setBrandNameId(favoriteSetup.getBrandNameId())
        .setDosage(favoriteSetup.getDosage())
        .setDuration(favoriteSetup.getDuration())
        .setMedicineInstruction(favoriteSetup.getMedicineInstruction())
        .setRoute(favoriteSetup.getRoute())
        .setContinueIndicator(favoriteSetup.getContinueIndicator())
        .setItemQuantity(favoriteSetup.getItemQuantity())
        .setStrength(favoriteSetup.getStrength())
        .setBrandNameUniqueId(favoriteSetup.getBrandNameUniqueId())
        .setLookupId(favoriteSetup.getLookupId())
        .setDepartmentStatus(favoriteSetup.getDepartmentStatus())
        .setGenericBarcode(favoriteSetup.getGenericBarcode());
  }

  public static FavoriteSetup prepareFavoriteSetup(FavoriteSetup favoriteSetup, FavoriteSetupDto favoriteSetupDto) {
    return favoriteSetup
        .setName(favoriteSetupDto.getName())
        .setDepartmentId(favoriteSetupDto.getDepartmentId())
        .setDepartmentName(favoriteSetupDto.getDepartmentName())
        .setDoctorId(favoriteSetupDto.getDoctorId())
        .setFavouriteItemId(favoriteSetupDto.getFavouriteItemId())
        .setFavouriteValue(favoriteSetupDto.getFavouriteValue())
        .setBrandNameId(favoriteSetupDto.getBrandNameId())
        .setDosage(favoriteSetupDto.getDosage())
        .setDuration(favoriteSetupDto.getDuration())
        .setMedicineInstruction(favoriteSetupDto.getMedicineInstruction())
        .setRoute(favoriteSetupDto.getRoute())
        .setContinueIndicator(favoriteSetupDto.getContinueIndicator())
        .setItemQuantity(favoriteSetupDto.getItemQuantity())
        .setStrength(favoriteSetupDto.getStrength())
        .setBrandNameUniqueId(favoriteSetupDto.getBrandNameUniqueId())
        .setLookupId(favoriteSetupDto.getLookupId())
        .setDepartmentStatus(favoriteSetupDto.getDepartmentStatus())
        .setGenericBarcode(favoriteSetupDto.getGenericBarcode());
  }
}
