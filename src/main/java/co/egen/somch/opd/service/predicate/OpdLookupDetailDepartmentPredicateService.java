package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.OpdLookupDetailDepartmentSearchDto;
import co.egen.somch.opd.entity.QOpdLookupDetailDepartment;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class OpdLookupDetailDepartmentPredicateService {
  private static final QOpdLookupDetailDepartment lookupDetailDepartment = QOpdLookupDetailDepartment.opdLookupDetailDepartment;

  public static Predicate getLookupDetailDepartmentPredicate(OpdLookupDetailDepartmentSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailId())) {
      builder.and(lookupDetailDepartment.opdLookupDetailId.eq(searchDto.getOpdLookupDetailId()));
    }
    if (Objects.nonNull(searchDto.getDepartmentId())) {
      builder.and(lookupDetailDepartment.departmentId.eq(searchDto.getDepartmentId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDepartmentName())) {
      builder.and(lookupDetailDepartment.departmentName.containsIgnoreCase(searchDto.getDepartmentName()));
    }
    if (Objects.nonNull(searchDto.getDefaultIndicator()) && searchDto.getDefaultIndicator()) {
      builder.and(lookupDetailDepartment.defaultIndicator.eq(true));
    } else {
      builder.and(lookupDetailDepartment.defaultIndicator.eq(false));
    }

    builder.and(lookupDetailDepartment.enabled.eq(true));
    return builder;
  }
}
