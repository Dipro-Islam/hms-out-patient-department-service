package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.ItemDetailDto;
import co.egen.somch.opd.entity.ItemDetail;

public class ItemDetailTransform {
  public static ItemDetailDto prepareItemDetailResponse(ItemDetail itemDetail, ItemDetailDto itemDetailDto) {
    return itemDetailDto
        .setId(itemDetail.getId());//todo set data
  }
}
