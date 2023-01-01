package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.FavoriteInvestigationSearchDto;
import co.egen.somch.opd.entity.QFavoriteInvestigation;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class FavoriteInvestigationPredicateService {
  private static final QFavoriteInvestigation favorite = QFavoriteInvestigation.favoriteInvestigation;

  public static Predicate getFavoriteInvestigationPredicate(FavoriteInvestigationSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    if (!StringUtils.isEmpty(searchDto.getId())) {
      builder.and(favorite.id.eq(searchDto.getId()));
    }
    if (!StringUtils.isEmpty(searchDto.getInvestigationId())) {
      builder.and(favorite.investigationId.eq(searchDto.getInvestigationId()));
    }
    if (!StringUtils.isEmpty(searchDto.getInvestigationCode())) {
      builder.and(favorite.investigationCode.eq(searchDto.getInvestigationCode()));
    }
    if (!StringUtils.isEmpty(searchDto.getInvestigationName())) {
      builder.and(favorite.investigationName.likeIgnoreCase("%" + searchDto.getInvestigationName().toLowerCase() + "%"));
    }
    if (!StringUtils.isEmpty(searchDto.getInvestigationDepartmentType())) {
      builder.and(favorite.investigationDepartmentType.eq(searchDto.getInvestigationDepartmentType()));
    }
    if (!StringUtils.isEmpty(searchDto.getInvestigationDepartmentId())) {
      builder.and(favorite.investigationDepartmentId.eq(searchDto.getInvestigationDepartmentId()));
    }
    if (!StringUtils.isEmpty(searchDto.getInvestigationDepartmentName())) {
      builder.and(favorite.investigationDepartmentName.likeIgnoreCase("%" + searchDto.getInvestigationDepartmentName().toLowerCase() + "%"));
    }
    if (!StringUtils.isEmpty(searchDto.getInvestigationBranchId())) {
      builder.and(favorite.investigationBranchId.eq(searchDto.getInvestigationBranchId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescribedById())) {
      builder.and(favorite.prescribedById.eq(searchDto.getPrescribedById()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescribedByName())) {
      builder.and(favorite.prescribedByName.eq(searchDto.getPrescribedByName()));
    }
    if (!StringUtils.isEmpty(searchDto.getDepartmentId())) {
      builder.and(favorite.departmentId.eq(searchDto.getDepartmentId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDepartmentName())) {
      builder.and(favorite.departmentName.likeIgnoreCase("%" + searchDto.getDepartmentName().toLowerCase() + "%"));
    }

    builder.and(favorite.enabled.eq(true));
    return builder;
  }
}
