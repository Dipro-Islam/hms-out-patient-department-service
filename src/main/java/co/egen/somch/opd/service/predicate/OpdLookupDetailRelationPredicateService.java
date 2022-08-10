package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.OpdLookupDetailRelationSearchDto;
import co.egen.somch.opd.entity.QOpdLookupDetailRelation;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class OpdLookupDetailRelationPredicateService {
  private static final QOpdLookupDetailRelation lookupDetailRelation = QOpdLookupDetailRelation.opdLookupDetailRelation;

  public static Predicate getLookupDetailRelationPredicate(OpdLookupDetailRelationSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

//    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailOneId())) {
//      builder.and(lookupDetailRelation.opdLookupDetailOneId.eq(searchDto.getOpdLookupDetailOneId()));
//    }
//    if (Objects.nonNull(searchDto.getOpdLookupDetailManyId())) {
//      builder.and(lookupDetailRelation.opdLookupDetailManyId.eq(searchDto.getOpdLookupDetailManyId()));
//    }

    builder.and(lookupDetailRelation.enabled.eq(true));
    return builder;
  }
}
