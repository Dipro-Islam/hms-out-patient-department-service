package co.egen.somch.opd.service.common;

import co.egen.somch.opd.controller.request_dto.Searchable;
import co.egen.somch.opd.enums.SortOrder;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.Map;
import java.util.Objects;

public class Ulits {
  public static Pageable getPageable(Searchable searchDto, Map<String, String> sortKeyMap) {
    Pageable pageable;
    if (Objects.nonNull(searchDto.getSortKey())) {
      Sort sortCriteria;
      if (searchDto.getSortOrder().equals(SortOrder.DESC.getParamSortOrder())) {
        sortCriteria = Sort.by(convertToSortKey(sortKeyMap, searchDto.getSortKey())).descending();
      } else {
        sortCriteria = Sort.by(convertToSortKey(sortKeyMap, searchDto.getSortKey())).ascending();
      }
      pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize(), sortCriteria);
    } else {
      pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize());
    }
    return pageable;
  }

  public static String convertToSortKey(Map<String, String> sortKeyMap, String key) {
    return sortKeyMap.get(key);
  }
}
