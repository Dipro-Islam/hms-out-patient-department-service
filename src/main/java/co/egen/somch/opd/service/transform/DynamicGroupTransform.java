package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.DynamicGroupDto;
import co.egen.somch.opd.entity.DynamicGroup;

public class DynamicGroupTransform {
  public static DynamicGroupDto prepareDynamicGroupDto(DynamicGroup dynamicGroup, DynamicGroupDto.DynamicGroupDtoBuilder builderDto) {
    return builderDto
        .id(dynamicGroup.getId())
        .name(dynamicGroup.getName())
        .serialNo(dynamicGroup.getSerialNo())
        .description(dynamicGroup.getDescription())
        .dynamicGroupType(dynamicGroup.getDynamicGroupType())
        .createdDate(dynamicGroup.getCreatedDate())
        .lastModifiedDate(dynamicGroup.getLastModifiedDate())
        .build();
  }
}
