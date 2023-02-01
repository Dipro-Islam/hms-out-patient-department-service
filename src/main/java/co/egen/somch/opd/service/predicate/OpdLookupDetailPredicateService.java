package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.entity.QOpdLookupDetail;
import co.egen.somch.opd.controller.request_dto.OpdLookupDetailSearchDto;
import co.egen.somch.opd.entity.QOpdLookupDetail;
import co.egen.somch.common.enums.opd_service.OpdLookupEnum;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.Objects;

public class OpdLookupDetailPredicateService {

  private static final QOpdLookupDetail qLookupDetail = QOpdLookupDetail.opdLookupDetail;

  public static Predicate lookupDetailSearch(OpdLookupDetailSearchDto opdLookupDetailSearchDto) {
    String searchTerm = opdLookupDetailSearchDto.getSearchTerm();
    BooleanBuilder builder = new BooleanBuilder();
    if (!StringUtils.isEmpty(opdLookupDetailSearchDto.getSearchTerm())) {
      builder.or(qLookupDetail.name.containsIgnoreCase(searchTerm));
/*      builder.or(qLookupDetail.opdLookupEnumValue.containsIgnoreCase(searchTerm));

      boolean isValue = Arrays.stream(OpdLookupEnum.values()).anyMatch(t -> t.name().equals(searchTerm));
      if (isValue) {
        builder.or(qLookupDetail.opdLookupEnumKey.eq(OpdLookupEnum.valueOf(searchTerm)));
      }*/
    }
    if (!StringUtils.isEmpty(opdLookupDetailSearchDto.getOpdLookupDetailNcId())) {
      builder.and(qLookupDetail.opdLookupDetailNcId.eq(opdLookupDetailSearchDto.getOpdLookupDetailNcId()));
    }

    if (Objects.nonNull(opdLookupDetailSearchDto.getOpdLookupEnumKey())) {
      builder.and(qLookupDetail.opdLookupEnumKey.eq(opdLookupDetailSearchDto.getOpdLookupEnumKey()));
    }

    if (Objects.nonNull(opdLookupDetailSearchDto.getEnabled())) {
      builder.and(qLookupDetail.enabled.eq(opdLookupDetailSearchDto.getEnabled()));
    }

    return builder;
  }

  public static Predicate lookupDetailSearchByEnumKeyListAndSearch(OpdLookupDetailSearchDto lookupDetailSearchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(lookupDetailSearchDto.getSearchTerm())) {
      builder.and(qLookupDetail.name.containsIgnoreCase(lookupDetailSearchDto.getSearchTerm()));
    }
    if (null != lookupDetailSearchDto.getLookupEnumKeyList() && !lookupDetailSearchDto.getLookupEnumKeyList().isEmpty()) {
      builder.and(qLookupDetail.opdLookupEnumKey.in(lookupDetailSearchDto.getLookupEnumKeyList()));
    }
    if (!StringUtils.isEmpty(lookupDetailSearchDto.getOpdLookupDetailNcId())) {
      builder.and(qLookupDetail.opdLookupDetailNcId.eq(lookupDetailSearchDto.getOpdLookupDetailNcId()));
    }
    builder.and(qLookupDetail.enabled.eq(true));
    return builder;
  }


  public static Predicate lookupDetailSearchByEnumKeyListAndNameLike(OpdLookupDetailSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    if (StringUtils.isNotEmpty(searchDto.getName())) {
      builder.and(qLookupDetail.name.containsIgnoreCase(searchDto.getName()));
    }
    if (CollectionUtils.isNotEmpty(searchDto.getLookupEnumKeyList())) {
      builder.and(qLookupDetail.opdLookupEnumKey.in(searchDto.getLookupEnumKeyList()));
    }
    if(StringUtils.isNotEmpty(searchDto.getOpdLookupDetailNcId())) {
      builder.and(qLookupDetail.opdLookupDetailNcId.eq(searchDto.getOpdLookupDetailNcId()));
    }
    BooleanBuilder orBuilder = new BooleanBuilder();
    if(!StringUtils.isEmpty(searchDto.getSearchTerm())) {
      String searchTerm = searchDto.getSearchTerm();
      orBuilder.or(qLookupDetail.name.containsIgnoreCase(searchTerm));
      orBuilder.or(qLookupDetail.opdLookupEnumKey.stringValue().containsIgnoreCase(searchTerm));
      orBuilder.or(qLookupDetail.opdLookupEnumValue.containsIgnoreCase(searchTerm));
      orBuilder.or(qLookupDetail.opdLookupDetailNcId.containsIgnoreCase(searchTerm));
    }
    builder.and(qLookupDetail.enabled.eq(true));
    return builder.and(orBuilder);
  }
}
