package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.FavoriteSetupDto;
import co.egen.somch.opd.entity.FavoriteSetup;

public class FavoriteSetupTransform {
  public static FavoriteSetupDto prepareFavoriteSetupResponse(FavoriteSetup favoriteSetup, FavoriteSetupDto favoriteSetupDto) {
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
}
