package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.OpdFavoriteDto;
import co.egen.somch.common.enums.opd_service.FavoriteType;
import co.egen.somch.opd.controller.response_dto.FavoriteByLookupEnumResponse;
import co.egen.somch.opd.entity.OpdFavorite;

import java.util.List;
import java.util.stream.Collectors;

public class OpdFavoriteTransform {

  public static OpdFavoriteDto mapFavoriteDto(OpdFavorite opdFavorite) {
    return OpdFavoriteDto.builder()
      .id(opdFavorite.getId())
      .userInput(opdFavorite.getUserInput())
      .opdLookupDetailId(opdFavorite.getOpdLookupDetailId())
      .opdLookupDetailName(opdFavorite.getOpdLookupDetailName())
      .opdLookupDetailNcId(opdFavorite.getOpdLookupDetailNcId())
      .favoriteType(opdFavorite.getFavoriteType())
      .duration(opdFavorite.getDuration())
      .durationUnitId(opdFavorite.getDurationUnitId())
      .durationUnitName(opdFavorite.getDurationUnitName())
      .doctorId(opdFavorite.getDoctorId())
      .departmentId(opdFavorite.getDepartmentId())
      .departmentName(opdFavorite.getDepartmentName())

      .build();
  }

  public static OpdFavorite mapFavorite(OpdFavoriteDto opdFavoriteDto) {
    return OpdFavorite.builder()
      .id(opdFavoriteDto.getId())
      .userInput(opdFavoriteDto.getUserInput())
      .opdLookupDetailId(opdFavoriteDto.getOpdLookupDetailId())
      .opdLookupDetailName(opdFavoriteDto.getOpdLookupDetailName())
      .opdLookupDetailNcId(opdFavoriteDto.getOpdLookupDetailNcId())
      .favoriteType(opdFavoriteDto.getFavoriteType())
      .duration(opdFavoriteDto.getDuration())
      .durationUnitId(opdFavoriteDto.getDurationUnitId())
      .durationUnitName(opdFavoriteDto.getDurationUnitName())
      .doctorId(opdFavoriteDto.getDoctorId())
      .departmentId(opdFavoriteDto.getDepartmentId())
      .departmentName(opdFavoriteDto.getDepartmentName())
      .build();
  }



  public static FavoriteByLookupEnumResponse<OpdFavoriteDto> mapToFavoriteByLookupEnumResponse(
    FavoriteType key, List<OpdFavorite> opdFavoriteList) {
    var FavoriteByLookupEnumResponse = new FavoriteByLookupEnumResponse<OpdFavoriteDto>();
    FavoriteByLookupEnumResponse.setKey(key);
    FavoriteByLookupEnumResponse.setList(
      opdFavoriteList.stream()
        .filter(l -> l.getFavoriteType().equals(key))
        .map(l -> mapFavoriteDto(l))
        .collect(Collectors.toList()));
    return FavoriteByLookupEnumResponse;
  }
}
