package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.OpdLookupDetailRelationDto;
import co.egen.somch.opd.entity.OpdLookupDetailRelation;

public class OpdLookupDetailRelationTransform {
  public static OpdLookupDetailRelationDto mapLookupDetailRelationDto(OpdLookupDetailRelation lookupDetailRelation) {
    return OpdLookupDetailRelationDto.builder()
      .id(lookupDetailRelation.getId())
      .firstLookupDetailId(lookupDetailRelation.getFirstLookupDetailId())
      .firstLookupDetailName(lookupDetailRelation.getFirstLookupDetailName())
      .firstLookupEnumKey(lookupDetailRelation.getFirstLookupEnumKey())
      .firstLookupEnumValue(lookupDetailRelation.getFirstLookupEnumValue())
      .secondLookupDetailId(lookupDetailRelation.getSecondLookupDetailId())
      .secondLookupDetailName(lookupDetailRelation.getSecondLookupDetailName())
      .secondLookupEnumKey(lookupDetailRelation.getSecondLookupEnumKey())
      .secondLookupEnumValue(lookupDetailRelation.getSecondLookupEnumValue())
      .opdLookupDetailRelationTypeEnum(lookupDetailRelation.getOpdLookupDetailRelationTypeEnum())
      .createdDate(lookupDetailRelation.getCreatedDate())
      .lastModifiedDate(lookupDetailRelation.getLastModifiedDate())
      .build();
  }

  public static OpdLookupDetailRelation mapLookupDetailRelationDto(OpdLookupDetailRelationDto lookupDetailRelationDto) {
    return OpdLookupDetailRelation.builder()
      .id(lookupDetailRelationDto.getId())
      .firstLookupDetailId(lookupDetailRelationDto.getFirstLookupDetailId())
      .firstLookupDetailName(lookupDetailRelationDto.getFirstLookupDetailName())
      .firstLookupEnumKey(lookupDetailRelationDto.getFirstLookupEnumKey())
      .firstLookupEnumValue(lookupDetailRelationDto.getFirstLookupEnumValue())
      .secondLookupDetailId(lookupDetailRelationDto.getSecondLookupDetailId())
      .secondLookupDetailName(lookupDetailRelationDto.getSecondLookupDetailName())
      .secondLookupEnumKey(lookupDetailRelationDto.getSecondLookupEnumKey())
      .secondLookupEnumValue(lookupDetailRelationDto.getSecondLookupEnumValue())
      .opdLookupDetailRelationTypeEnum(lookupDetailRelationDto.getOpdLookupDetailRelationTypeEnum())
      .build();
  }
}
