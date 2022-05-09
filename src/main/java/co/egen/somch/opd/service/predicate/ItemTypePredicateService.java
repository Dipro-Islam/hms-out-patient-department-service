package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.ItemTypeSearchDto;
import co.egen.somch.opd.entity.QItemType;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class ItemTypePredicateService {
  private static final QItemType itemType = QItemType.itemType;

  public static Predicate getItemTypePredicate(ItemTypeSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getId())) {
      builder.and(itemType.id.eq(searchDto.getId()));
    }
    if (!StringUtils.isEmpty(searchDto.getName())) {
      builder.and(itemType.name.containsIgnoreCase(searchDto.getName()));
    }
    if (!StringUtils.isEmpty(searchDto.getParentId())) {
      builder.and(itemType.parentId.eq(searchDto.getParentId()));
    }
    if (Objects.nonNull(searchDto.getSerialNo())) {
      builder.and(itemType.serialNo.eq(searchDto.getSerialNo()));
    }

    builder.and(itemType.enabled.eq(true));
    return builder;
  }
}
