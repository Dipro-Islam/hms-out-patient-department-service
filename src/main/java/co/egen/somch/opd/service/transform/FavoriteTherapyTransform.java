package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.FavoriteTherapyDto;
import co.egen.somch.opd.entity.FavoriteTherapy;
import org.springframework.beans.BeanUtils;

public class FavoriteTherapyTransform {

  public static FavoriteTherapyDto toFavoriteTherapyDto(FavoriteTherapy favoriteTherapy) {
    var favoriteTherapyDto = new FavoriteTherapyDto();
    BeanUtils.copyProperties(favoriteTherapy, favoriteTherapyDto);
    return favoriteTherapyDto;
  }

  public static FavoriteTherapy toFavoriteTherapy(FavoriteTherapyDto favoriteTherapyDto) {
    var favoriteTherapy = new FavoriteTherapy();
    BeanUtils.copyProperties(favoriteTherapyDto, favoriteTherapy);
    return favoriteTherapy;
  }

}


