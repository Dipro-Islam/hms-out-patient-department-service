package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.DynamicGroupDetailDto;
import co.egen.somch.opd.dto.DynamicGroupDto;
import co.egen.somch.opd.entity.DynamicGroupDetail;

import java.util.Objects;

import static co.egen.somch.opd.service.transform.DynamicGroupTransform.prepareDynamicGroupDto;

public class DynamicGroupDetailTransform {
  public static DynamicGroupDetailDto prepareDynamicGroupDetailDto(DynamicGroupDetail dynamicGroupDetail, DynamicGroupDetailDto.DynamicGroupDetailDtoBuilder builderDto) {
    return builderDto
        .id(dynamicGroupDetail.getId())
        .dynamicGroupDto(Objects.nonNull(dynamicGroupDetail.getDynamicGroup()) ?
            prepareDynamicGroupDto(dynamicGroupDetail.getDynamicGroup(), DynamicGroupDto.builder()) : null)
        .dynamicGroupId(dynamicGroupDetail.getDynamicGroupId())
        .detailText(dynamicGroupDetail.getDetailText())
        .description(dynamicGroupDetail.getDescription())
        .serialNo(dynamicGroupDetail.getSerialNo())
        .defaultIndicator(dynamicGroupDetail.getDefaultIndicator())
        .valueTypeIndicator(dynamicGroupDetail.getValueTypeIndicator())
        .parentDynamicGroupDetailDto(Objects.nonNull(dynamicGroupDetail.getParentDynamicGroupDetail()) ?
            prepareDynamicGroupDetailDto(dynamicGroupDetail.getParentDynamicGroupDetail(), DynamicGroupDetailDto.builder()) : null)
        .parentDynamicGroupDetailId(dynamicGroupDetail.getParentDynamicGroupDetailId())
        .createdDate(dynamicGroupDetail.getCreatedDate())
        .lastModifiedDate(dynamicGroupDetail.getLastModifiedDate())
        .build();
  }
}
