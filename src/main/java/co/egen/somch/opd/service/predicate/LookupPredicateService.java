package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.LookupSearchDto;
import co.egen.somch.opd.entity.QOpdLookup;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;

import java.util.Objects;

public class LookupPredicateService {
    private static final QOpdLookup lookup = QOpdLookup.opdLookup;

    public static Predicate getLookupPredicate(LookupSearchDto searchDto) {
        BooleanBuilder builder = new BooleanBuilder();

        if (Objects.nonNull(searchDto.getName())) {
            builder.and(lookup.name.eq(searchDto.getName()));
        }
        if (Objects.nonNull(searchDto.getParentId())) {
            builder.and(lookup.parentOpdLookupId.eq(searchDto.getParentId()));
        }

        builder.and(lookup.enabled.eq(true));
        return builder;
    }
}
