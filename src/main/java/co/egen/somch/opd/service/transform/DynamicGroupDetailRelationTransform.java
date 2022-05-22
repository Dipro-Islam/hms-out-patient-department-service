package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.DynamicGroupDetailDto;
import co.egen.somch.opd.dto.DynamicGroupDetailRelationDto;
import co.egen.somch.opd.entity.DynamicGroupDetailRelation;

import java.util.Objects;

import static co.egen.somch.opd.service.transform.DynamicGroupDetailTransform.prepareDynamicGroupDetailDto;

public class DynamicGroupDetailRelationTransform {
  public static DynamicGroupDetailRelationDto prepareDynamicGroupDetailRelationDto(DynamicGroupDetailRelation dynamicGroupDetailRelation, DynamicGroupDetailRelationDto.DynamicGroupDetailRelationDtoBuilder builderDto) {
    return builderDto
        .id(dynamicGroupDetailRelation.getId())
        .dynamicGroupDetailDto(Objects.nonNull(dynamicGroupDetailRelation.getDynamicGroupDetail()) ?
            prepareDynamicGroupDetailDto(dynamicGroupDetailRelation.getDynamicGroupDetail(), DynamicGroupDetailDto.builder()) : null)
        .dynamicGroupDetailId(dynamicGroupDetailRelation.getDynamicGroupDetailId())
        .detailText(dynamicGroupDetailRelation.getDetailText())
        .description(dynamicGroupDetailRelation.getDescription())
        .serialNo(dynamicGroupDetailRelation.getSerialNo())
        .defaultIndicator(dynamicGroupDetailRelation.getDefaultIndicator())
        .createdDate(dynamicGroupDetailRelation.getCreatedDate())
        .lastModifiedDate(dynamicGroupDetailRelation.getLastModifiedDate())
        .build();
  }
}
