package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.ItemTypeDto;
import co.egen.somch.opd.entity.ItemType;

import java.util.Objects;

public class ItemTypeTransform {
  public static ItemTypeDto prepareItemTypeDto(ItemType itemType, ItemTypeDto itemTypeDto) {
    return itemTypeDto
        .setId(itemType.getId())
        .setName(itemType.getName())
        .setParentId(itemType.getParentId())
        .setSerialNo(itemType.getSerialNo())
        .setParentItemTypeDto(
            Objects.nonNull(itemType.getParentItemType()) ?
                ItemTypeTransform.prepareItemTypeDto(itemType.getParentItemType(), new ItemTypeDto()) : null
        );
  }
}
