package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.FavoriteDto;
import co.egen.somch.opd.entity.Favorite;

public class FavoriteSetupTransform {
  //todo set all properties
  public static FavoriteDto prepareFavoriteSetupDto(Favorite favoriteSetup, FavoriteDto.FavoriteDtoBuilder builderDto) {
    return builderDto
        .id(favoriteSetup.getId())
        .departmentId(favoriteSetup.getDepartmentId())
        .departmentName(favoriteSetup.getDepartmentName())
        .doctorId(favoriteSetup.getDoctorId())
        .favouriteItemId(favoriteSetup.getFavouriteItemId())
        .duration(favoriteSetup.getDuration())
        .build();
  }

  public static Favorite prepareFavoriteSetup(Favorite.FavoriteBuilder builder, FavoriteDto favoriteSetupDto) {
    return builder
        .departmentId(favoriteSetupDto.getDepartmentId())
        .departmentName(favoriteSetupDto.getDepartmentName())
        .doctorId(favoriteSetupDto.getDoctorId())
        .favouriteItemId(favoriteSetupDto.getFavouriteItemId())
        .build();
  }

  public static void prepareFavoriteSetup(Favorite favoriteSetup, FavoriteDto favoriteSetupDto) {
    favoriteSetup.setDepartmentId(favoriteSetupDto.getDepartmentId());
    favoriteSetup.setDepartmentName(favoriteSetupDto.getDepartmentName());
    favoriteSetup.setDoctorId(favoriteSetupDto.getDoctorId());
    favoriteSetup.setFavouriteItemId(favoriteSetupDto.getFavouriteItemId());
  }
}
