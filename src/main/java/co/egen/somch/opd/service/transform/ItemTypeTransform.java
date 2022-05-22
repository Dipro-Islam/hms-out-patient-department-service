package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.ItemTypeDto;
import co.egen.somch.opd.entity.ItemType;

import java.util.Objects;

public class ItemTypeTransform {
  public static ItemTypeDto prepareItemTypeDto(ItemType itemType, ItemTypeDto.ItemTypeDtoBuilder builderDto) {
    return builderDto
        .id(itemType.getId())
        .name(itemType.getName())
        .parentId(itemType.getParentId())
        .serialNo(itemType.getSerialNo())
        .parentItemTypeDto(
            Objects.nonNull(itemType.getParentItemType()) ?
                ItemTypeTransform.prepareItemTypeDto(itemType.getParentItemType(), ItemTypeDto.builder()) : null
        )
        .createdDate(itemType.getCreatedDate())
        .lastModifiedDate(itemType.getLastModifiedDate())
        .build();
  }
}
