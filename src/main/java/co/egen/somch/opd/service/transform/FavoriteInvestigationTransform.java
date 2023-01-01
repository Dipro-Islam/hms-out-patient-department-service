package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.FavoriteInvestigationDto;
import co.egen.somch.opd.entity.FavoriteInvestigation;

public class FavoriteInvestigationTransform {
  public static FavoriteInvestigationDto mapFavoriteInvestigationDto(FavoriteInvestigation favoriteInvestigation) {
    return FavoriteInvestigationDto.builder()
            .id(favoriteInvestigation.getId())
            .investigationId(favoriteInvestigation.getInvestigationId())
            .investigationCode(favoriteInvestigation.getInvestigationCode())
            .investigationName(favoriteInvestigation.getInvestigationName())
            .investigationStatusEnumKey(favoriteInvestigation.getInvestigationStatusEnumKey())
            .investigationTypeEnumKey(favoriteInvestigation.getInvestigationTypeEnumKey())
            .investigationDepartmentType(favoriteInvestigation.getInvestigationDepartmentType())
            .investigationDepartmentId(favoriteInvestigation.getInvestigationDepartmentId())
            .investigationDepartmentName(favoriteInvestigation.getInvestigationDepartmentName())
            .investigationBranchId(favoriteInvestigation.getInvestigationBranchId())
            .departmentId(favoriteInvestigation.getDepartmentId())
            .departmentName(favoriteInvestigation.getDepartmentName())
            .prescribedById(favoriteInvestigation.getPrescribedById())
            .prescribedByName(favoriteInvestigation.getPrescribedByName())
            .build();
  }

  public static FavoriteInvestigation mapFavoriteInvestigation(FavoriteInvestigationDto favoriteInvestigationDto) {
    return FavoriteInvestigation.builder()
            .id(favoriteInvestigationDto.getId())
            .investigationId(favoriteInvestigationDto.getInvestigationId())
            .investigationCode(favoriteInvestigationDto.getInvestigationCode())
            .investigationName(favoriteInvestigationDto.getInvestigationName())
            .investigationStatusEnumKey(favoriteInvestigationDto.getInvestigationStatusEnumKey())
            .investigationTypeEnumKey(favoriteInvestigationDto.getInvestigationTypeEnumKey())
            .investigationDepartmentType(favoriteInvestigationDto.getInvestigationDepartmentType())
            .investigationDepartmentId(favoriteInvestigationDto.getInvestigationDepartmentId())
            .investigationDepartmentName(favoriteInvestigationDto.getInvestigationDepartmentName())
            .investigationBranchId(favoriteInvestigationDto.getInvestigationBranchId())
            .departmentId(favoriteInvestigationDto.getDepartmentId())
            .departmentName(favoriteInvestigationDto.getDepartmentName())
            .prescribedById(favoriteInvestigationDto.getPrescribedById())
            .prescribedByName(favoriteInvestigationDto.getPrescribedByName())
            .build();
  }
}
