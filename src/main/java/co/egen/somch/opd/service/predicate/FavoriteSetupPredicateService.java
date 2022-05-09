package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.FavoriteSetupSearchDto;
import co.egen.somch.opd.entity.QFavoriteSetup;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang.StringUtils;

import java.util.Objects;

public class FavoriteSetupPredicateService {
  private static final QFavoriteSetup favoriteSetup = QFavoriteSetup.favoriteSetup;

  public static Predicate getFavoriteSetupPredicate(FavoriteSetupSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getId())) {
      builder.and(favoriteSetup.id.eq(searchDto.getId()));
    }
    if (!StringUtils.isEmpty(searchDto.getName())) {
      builder.and(favoriteSetup.name.containsIgnoreCase(searchDto.getName()));
    }
    if (!StringUtils.isEmpty(searchDto.getDepartmentId())) {
      builder.and(favoriteSetup.departmentId.eq(searchDto.getDepartmentId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDepartmentName())) {
      builder.and(favoriteSetup.departmentName.containsIgnoreCase(searchDto.getDepartmentName()));
    }
    if (!StringUtils.isEmpty(searchDto.getDoctorId())) {
      builder.and(favoriteSetup.doctorId.eq(searchDto.getDoctorId()));
    }
    if (!StringUtils.isEmpty(searchDto.getFavouriteItemId())) {
      builder.and(favoriteSetup.favouriteItemId.eq(searchDto.getFavouriteItemId()));
    }
    if (!StringUtils.isEmpty(searchDto.getFavouriteValue())) {
      builder.and(favoriteSetup.favouriteValue.containsIgnoreCase(searchDto.getFavouriteValue()));
    }
    if (!StringUtils.isEmpty(searchDto.getBrandNameId())) {
      builder.and(favoriteSetup.brandNameId.eq(searchDto.getBrandNameId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDosage())) {
      builder.and(favoriteSetup.dosage.containsIgnoreCase(searchDto.getDosage()));
    }
    if (!StringUtils.isEmpty(searchDto.getDuration())) {
      builder.and(favoriteSetup.duration.containsIgnoreCase(searchDto.getDuration()));
    }
    if (!StringUtils.isEmpty(searchDto.getMedicineInstruction())) {
      builder.and(favoriteSetup.medicineInstruction.containsIgnoreCase(searchDto.getMedicineInstruction()));
    }
    if (!StringUtils.isEmpty(searchDto.getRoute())) {
      builder.and(favoriteSetup.route.containsIgnoreCase(searchDto.getRoute()));
    }
    if (Objects.nonNull(searchDto.getItemQuantity())) {
      builder.and(favoriteSetup.itemQuantity.eq(searchDto.getItemQuantity()));
    }
    if (!StringUtils.isEmpty(searchDto.getStrength())) {
      builder.and(favoriteSetup.strength.containsIgnoreCase(searchDto.getStrength()));
    }
    if (!StringUtils.isEmpty(searchDto.getBrandNameUniqueId())) {
      builder.and(favoriteSetup.brandNameUniqueId.eq(searchDto.getBrandNameUniqueId()));
    }
    if (!StringUtils.isEmpty(searchDto.getLookupId())) {
      builder.and(favoriteSetup.lookupId.eq(searchDto.getLookupId()));
    }
    if (Objects.nonNull(searchDto.getDepartmentStatus())) {
      builder.and(favoriteSetup.departmentStatus.eq(searchDto.getDepartmentStatus()));
    }
    if (!StringUtils.isEmpty(searchDto.getGenericBarcode())) {
      builder.and(favoriteSetup.genericBarcode.containsIgnoreCase(searchDto.getGenericBarcode()));
    }
    if (Objects.nonNull(searchDto.getContinueIndicator()) && searchDto.getContinueIndicator()) {
      builder.and(favoriteSetup.continueIndicator.eq(true));
    } else {
      builder.and(favoriteSetup.continueIndicator.eq(false));
    }

    builder.and(favoriteSetup.enabled.eq(true));
    return builder;
  }
}
