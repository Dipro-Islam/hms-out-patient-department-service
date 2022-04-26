package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.OpdLookupSearchDto;
import co.egen.somch.opd.entity.QOpdLookup;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class OpdLookupPredicateService {
    private static final QOpdLookup lookup = QOpdLookup.opdLookup;

    public static Predicate getLookupPredicate(OpdLookupSearchDto searchDto) {
        BooleanBuilder builder = new BooleanBuilder();

        if (!StringUtils.isEmpty(searchDto.getName())) {
            builder.and(lookup.name.containsIgnoreCase(searchDto.getName()));
        }
        if (!StringUtils.isEmpty(searchDto.getParentId())) {
            builder.and(lookup.parentOpdLookupId.eq(searchDto.getParentId()));
        }

        builder.and(lookup.enabled.eq(true));
        return builder;
    }
}
