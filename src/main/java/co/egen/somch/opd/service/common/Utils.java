package co.egen.somch.opd.service.common;

import co.egen.somch.opd.controller.request_dto.SearchDto;
import co.egen.somch.opd.enums.SortOrder;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class Utils {
  public static Pageable getPageable(SearchDto searchDto, Map<String, String> sortKeyMap) {
    Pageable pageable;
    if (Objects.nonNull(searchDto.getSortKeyOrderMap())) {
      List<Sort.Order> sorts = new ArrayList<>();
      searchDto.getSortKeyOrderMap().forEach((key, order) -> {
        String property = sortKeyMap.get(key);
        if (Objects.nonNull(property)) {
          if (SortOrder.DESC.getParamSortOrder().equalsIgnoreCase(order)) {
            sorts.add(new Sort.Order(Sort.Direction.DESC, property));
          } else {
            sorts.add(new Sort.Order(Sort.Direction.ASC, property));
          }
        }
      });
      pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize(), Sort.by(sorts));
    } else {
      pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize());
    }
    return pageable;
  }
}
