package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.controller.response_dto.FavoriteByLookupEnumResponse;
import co.egen.somch.common.dto.opd_service.FavoriteDto;
import co.egen.somch.opd.entity.Favorite;
import co.egen.somch.common.enums.opd_service.FavoriteType;

import java.util.List;
import java.util.stream.Collectors;

public class FavoriteTransform {
  public static FavoriteDto mapFavoriteDto(Favorite favorite) {
    return FavoriteDto.builder()
        .id(favorite.getId())
        .favouriteItemId(favorite.getFavouriteItemId())
        .favouriteItemName(favorite.getFavouriteItemName())
        .opdLookupDetailNcId(favorite.getOpdLookupDetailNcId())
        .duration(favorite.getDuration())
        .durationUnitId(favorite.getDurationUnitId())
        .durationUnitName(favorite.getDurationUnitName())
        .doctorId(favorite.getDoctorId())
        .departmentId(favorite.getDepartmentId())
        .departmentName(favorite.getDepartmentName())
        .favoriteType(favorite.getFavoriteType())
        .build();
  }

  public static Favorite mapFavorite(FavoriteDto favoriteDto) {
    return Favorite.builder()
        .id(favoriteDto.getId())
        .favouriteItemId(favoriteDto.getFavouriteItemId())
        .favouriteItemName(favoriteDto.getFavouriteItemName())
        .opdLookupDetailNcId(favoriteDto.getOpdLookupDetailNcId())
        .duration(favoriteDto.getDuration())
        .durationUnitId(favoriteDto.getDurationUnitId())
        .durationUnitName(favoriteDto.getDurationUnitName())
        .doctorId(favoriteDto.getDoctorId())
        .departmentId(favoriteDto.getDepartmentId())
        .departmentName(favoriteDto.getDepartmentName())
        .favoriteType(favoriteDto.getFavoriteType())
        .build();
  }

  public static FavoriteByLookupEnumResponse<FavoriteDto> mapToFavoriteByLookupEnumResponse(FavoriteType key, List<Favorite> favoriteList) {
    var FavoriteByLookupEnumResponse = new FavoriteByLookupEnumResponse<FavoriteDto>();
    FavoriteByLookupEnumResponse.setKey(key);
    FavoriteByLookupEnumResponse.setList(
        favoriteList.stream()
            .filter(l -> l.getFavoriteType().equals(key))
            .map(l -> mapFavoriteDto(l))
            .collect(Collectors.toList()));
    return FavoriteByLookupEnumResponse;
  }
}
