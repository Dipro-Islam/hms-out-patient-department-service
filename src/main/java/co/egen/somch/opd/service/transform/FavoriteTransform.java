package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.FavoriteDto;
import co.egen.somch.opd.entity.Favorite;

public class FavoriteTransform {
  public static FavoriteDto mapFavoriteDto(Favorite favorite) {
    return FavoriteDto.builder()
        .id(favorite.getId())
        .favouriteItemId(favorite.getFavouriteItemId())
        .favouriteItemName(favorite.getFavouriteItemName())
        .duration(favorite.getDuration())
        .durationUnitId(favorite.getDurationUnitId())
        .durationUnitName(favorite.getDurationUnitName())
        .doctorId(favorite.getDoctorId())
        .departmentId(favorite.getDepartmentId())
        .departmentName(favorite.getDepartmentName())
        .favoriteType(favorite.getFavoriteType())
        .createdDate(favorite.getCreatedDate())
        .lastModifiedDate(favorite.getLastModifiedDate())
        .build();
  }

  public static Favorite mapFavorite(FavoriteDto favoriteDto) {
    return Favorite.builder()
        .id(favoriteDto.getId())
        .favouriteItemId(favoriteDto.getFavouriteItemId())
        .favouriteItemName(favoriteDto.getFavouriteItemName())
        .duration(favoriteDto.getDuration())
        .durationUnitId(favoriteDto.getDurationUnitId())
        .durationUnitName(favoriteDto.getDurationUnitName())
        .doctorId(favoriteDto.getDoctorId())
        .departmentId(favoriteDto.getDepartmentId())
        .departmentName(favoriteDto.getDepartmentName())
        .favoriteType(favoriteDto.getFavoriteType())
        .build();
  }
}
