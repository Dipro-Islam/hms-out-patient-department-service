package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.entity.QOpdLookupDetail;
import co.egen.somch.opd.controller.request_dto.OpdLookupDetailSearchDto;
import co.egen.somch.opd.entity.QOpdLookupDetail;
import co.egen.somch.common.enums.opd_service.OpdLookupEnum;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;

public class OpdLookupDetailPredicateService {

  private static final QOpdLookupDetail qLookupDetail = QOpdLookupDetail.opdLookupDetail;

  public static Predicate lookupDetailSearch(OpdLookupDetailSearchDto lookupDetailSearchDto) {
    String searchTerm = lookupDetailSearchDto.getSearchTerm();
    BooleanBuilder builder = new BooleanBuilder();
    if (!StringUtils.isEmpty(lookupDetailSearchDto.getSearchTerm())) {
      builder.or(qLookupDetail.name.containsIgnoreCase(searchTerm));
      builder.or(qLookupDetail.lookupEnumValue.containsIgnoreCase(searchTerm));

      boolean isValue = Arrays.stream(OpdLookupEnum.values()).anyMatch(t -> t.name().equals(searchTerm));
      if (isValue) {
        builder.or(qLookupDetail.lookupEnumKey.eq(OpdLookupEnum.valueOf(searchTerm)));
      }
    }
    if (!StringUtils.isEmpty(lookupDetailSearchDto.getOpdLookupDetailNcId())) {
      builder.and(qLookupDetail.opdLookupDetailNcId.eq(lookupDetailSearchDto.getOpdLookupDetailNcId()));
    }
    builder.and(qLookupDetail.enabled.eq(true));
    return builder;
  }

  public static Predicate lookupDetailSearchByEnumKeyListAndSearch(OpdLookupDetailSearchDto lookupDetailSearchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    if (!StringUtils.isEmpty(lookupDetailSearchDto.getSearchTerm())) {
      builder.and(qLookupDetail.name.likeIgnoreCase(
        "%" + lookupDetailSearchDto.getSearchTerm().toLowerCase() + "%"
      ));
    }
    if (null != lookupDetailSearchDto.getLookupEnumKeyList() && !lookupDetailSearchDto.getLookupEnumKeyList().isEmpty()) {
      builder.and(qLookupDetail.lookupEnumKey.in(lookupDetailSearchDto.getLookupEnumKeyList()));
    }
    if (!StringUtils.isEmpty(lookupDetailSearchDto.getOpdLookupDetailNcId())) {
      builder.and(qLookupDetail.opdLookupDetailNcId.eq(lookupDetailSearchDto.getOpdLookupDetailNcId()));
    }
    builder.and(qLookupDetail.enabled.eq(true));
    return builder;

  }
}
