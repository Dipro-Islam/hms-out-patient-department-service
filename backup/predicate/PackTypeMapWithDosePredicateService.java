package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PackTypeMapWithDoseSearchDto;
import co.egen.somch.opd.entity.QPackTypeMapWithDose;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class PackTypeMapWithDosePredicateService {
  private static final QPackTypeMapWithDose packTypeMapWithDose = QPackTypeMapWithDose.packTypeMapWithDose;

  public static Predicate getPackTypeMapWithDosePredicate(PackTypeMapWithDoseSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailPackTypeId())) {
      builder.and(packTypeMapWithDose.opdLookupDetailPackTypeId.eq(searchDto.getOpdLookupDetailPackTypeId()));
    }
    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailDoseId())) {
      builder.and(packTypeMapWithDose.opdLookupDetailDoseId.eq(searchDto.getOpdLookupDetailDoseId()));
    }
    if (Objects.nonNull(searchDto.getSerialNo())) {
      builder.and(packTypeMapWithDose.serialNo.eq(searchDto.getSerialNo()));
    }

    builder.and(packTypeMapWithDose.enabled.eq(true));
    return builder;
  }
}
