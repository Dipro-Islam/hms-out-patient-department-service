package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.OpdLookupDetailRelationSearchDto;
import co.egen.somch.opd.entity.QOpdLookupDetailRelation;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.util.Objects;

public class OpdLookupDetailRelationPredicateService {
  private static final QOpdLookupDetailRelation lookupDetailRelation = QOpdLookupDetailRelation.opdLookupDetailRelation;

  public static Predicate getLookupDetailRelationPredicate(OpdLookupDetailRelationSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    if (!StringUtils.isEmpty(searchDto.getId())) {
      builder.and(lookupDetailRelation.id.eq(searchDto.getId()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getIdList())) {
      builder.and(lookupDetailRelation.id.in(searchDto.getIdList()));
    }
    if (!StringUtils.isEmpty(searchDto.getFirstLookupDetailId())) {
      builder.and(lookupDetailRelation.firstLookupDetailId.eq(searchDto.getFirstLookupDetailId()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getFirstLookupDetailIdList())) {
      builder.and(lookupDetailRelation.firstLookupDetailId.in(searchDto.getFirstLookupDetailIdList()));
    }
    if (!StringUtils.isEmpty(searchDto.getFirstLookupDetailName())) {
      builder.and(lookupDetailRelation.firstLookupDetailName.likeIgnoreCase("%" + searchDto.getFirstLookupDetailName().toLowerCase() + "%"));
    }
    if (!StringUtils.isEmpty(searchDto.getFirstLookupEnumKey())) {
      builder.and(lookupDetailRelation.firstLookupEnumKey.eq(searchDto.getFirstLookupEnumKey()));
    }
    if (!StringUtils.isEmpty(searchDto.getFirstLookupEnumValue())) {
      builder.and(lookupDetailRelation.firstLookupEnumValue.eq(searchDto.getFirstLookupEnumValue()));
    }
    if (!StringUtils.isEmpty(searchDto.getSecondLookupDetailId())) {
      builder.and(lookupDetailRelation.secondLookupDetailId.eq(searchDto.getSecondLookupDetailId()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getSecondLookupDetailIdList())) {
      builder.and(lookupDetailRelation.secondLookupDetailId.in(searchDto.getSecondLookupDetailIdList()));
    }
    if (!StringUtils.isEmpty(searchDto.getSecondLookupDetailName())) {
      builder.and(lookupDetailRelation.secondLookupDetailName.likeIgnoreCase("%" + searchDto.getSecondLookupDetailName().toLowerCase() + "%"));
    }
    if (!StringUtils.isEmpty(searchDto.getSecondLookupEnumKey())) {
      builder.and(lookupDetailRelation.secondLookupEnumKey.eq(searchDto.getSecondLookupEnumKey()));
    }
    if (!StringUtils.isEmpty(searchDto.getSecondLookupEnumValue())) {
      builder.and(lookupDetailRelation.secondLookupEnumValue.eq(searchDto.getSecondLookupEnumValue()));
    }
    if (Objects.nonNull(searchDto.getOpdLookupDetailRelationTypeEnum())) {
      builder.and(lookupDetailRelation.opdLookupDetailRelationTypeEnum.eq(searchDto.getOpdLookupDetailRelationTypeEnum()));
    }

    if (!CollectionUtils.isEmpty(searchDto.getOpdLookupDetailRelationTypeEnumList())) {
      builder.and(lookupDetailRelation.opdLookupDetailRelationTypeEnum.in(searchDto.getOpdLookupDetailRelationTypeEnumList()));
    }

    BooleanBuilder orBuilder = new BooleanBuilder();
    if(!StringUtils.isEmpty(searchDto.getSearchTerm())) {
      String searchTerm = searchDto.getSearchTerm();
      orBuilder.or(lookupDetailRelation.firstLookupDetailId.containsIgnoreCase(searchTerm));
      orBuilder.or(lookupDetailRelation.firstLookupDetailName.containsIgnoreCase(searchTerm));
      orBuilder.or(lookupDetailRelation.firstLookupEnumKey.containsIgnoreCase(searchTerm));
      orBuilder.or(lookupDetailRelation.firstLookupEnumValue.containsIgnoreCase(searchTerm));
      orBuilder.or(lookupDetailRelation.secondLookupDetailId.containsIgnoreCase(searchTerm));
      orBuilder.or(lookupDetailRelation.secondLookupDetailName.containsIgnoreCase(searchTerm));
      orBuilder.or(lookupDetailRelation.secondLookupDetailName.containsIgnoreCase(searchTerm));
      orBuilder.or(lookupDetailRelation.secondLookupEnumKey.containsIgnoreCase(searchTerm));
      orBuilder.or(lookupDetailRelation.secondLookupEnumValue.containsIgnoreCase(searchTerm));
      orBuilder.or(lookupDetailRelation.opdLookupDetailRelationTypeEnum.stringValue().containsIgnoreCase(searchTerm));
    }
    builder.and(lookupDetailRelation.enabled.eq(Boolean.TRUE));
    return builder.and(orBuilder);
  }
}
