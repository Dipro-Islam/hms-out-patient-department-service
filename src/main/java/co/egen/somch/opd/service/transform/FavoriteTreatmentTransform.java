package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.FavoriteInvestigationDto;
import co.egen.somch.common.dto.opd_service.FavoriteTreatmentDto;
import co.egen.somch.common.dto.opd_service.PrescriptionAllergyDto;
import co.egen.somch.opd.entity.FavoriteInvestigation;
import co.egen.somch.opd.entity.FavoriteTreatment;
import org.springframework.beans.BeanUtils;

public class FavoriteTreatmentTransform {

  public static FavoriteTreatmentDto toFavoriteTreatmentDto(FavoriteTreatment favoriteTreatment) {
    var favoriteTreatmentDto = new FavoriteTreatmentDto();
    BeanUtils.copyProperties(favoriteTreatment, favoriteTreatmentDto);
    return favoriteTreatmentDto;
  }

  public static FavoriteTreatment toFavoriteTreatment(FavoriteTreatmentDto favoriteTreatmentDto) {
    var favoriteTreatment = new FavoriteTreatment();
    BeanUtils.copyProperties(favoriteTreatmentDto, favoriteTreatment);
    return favoriteTreatment;
  }
}


