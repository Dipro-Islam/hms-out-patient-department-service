package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.OpdLookupDetailSearchDto;
import co.egen.somch.opd.entity.QOpdLookup;
import co.egen.somch.opd.entity.QOpdLookupDetail;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class OpdLookupDetailPredicateService {
  private static final QOpdLookupDetail lookupDetail = QOpdLookupDetail.opdLookupDetail;
  private static final QOpdLookup lookup = QOpdLookup.opdLookup;

  public static Predicate getLookupDetailPredicate(OpdLookupDetailSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getName())) {
      builder.and(lookupDetail.name.containsIgnoreCase(searchDto.getName()));
    }
    if (Objects.nonNull(searchDto.getSerialNo())) {
      builder.and(lookupDetail.serialNo.eq(searchDto.getSerialNo()));
    }
    if (!StringUtils.isEmpty(searchDto.getOpdLookupId())) {
      builder.and(lookupDetail.opdLookupId.eq(searchDto.getOpdLookupId()));
    }
    if (!StringUtils.isEmpty(searchDto.getOpdLookupName())) {
      builder.and(lookup.name.containsIgnoreCase(searchDto.getOpdLookupName()));
    }
    if (!StringUtils.isEmpty(searchDto.getParentOpdLookupDetailId())) {
      builder.and(lookupDetail.parentOpdLookupDetailId.eq(searchDto.getParentOpdLookupDetailId()));
    }
    if (Objects.nonNull(searchDto.getDefaultIndicator()) && searchDto.getDefaultIndicator()) {
      builder.and(lookupDetail.defaultIndicator.eq(true));
    } else {
      builder.and(lookupDetail.defaultIndicator.eq(false));
    }

    builder.and(lookupDetail.enabled.eq(true));
    return builder;
  }
}
