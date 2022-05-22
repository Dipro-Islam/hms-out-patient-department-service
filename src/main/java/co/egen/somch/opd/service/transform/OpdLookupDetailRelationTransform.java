package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.OpdLookupDetailDto;
import co.egen.somch.opd.dto.OpdLookupDetailRelationDto;
import co.egen.somch.opd.entity.OpdLookupDetailRelation;

import java.util.Objects;

public class OpdLookupDetailRelationTransform {
  public static OpdLookupDetailRelationDto prepareLookupDetailRelationDto(OpdLookupDetailRelation lookupDetailRelation, OpdLookupDetailRelationDto.OpdLookupDetailRelationDtoBuilder builderDto) {
    return builderDto
        .id(lookupDetailRelation.getId())
        .opdLookupDetailOneId(lookupDetailRelation.getOpdLookupDetailOneId())
        .opdLookupDetailManyId(lookupDetailRelation.getOpdLookupDetailManyId())
        .opdLookupDetailOneDto(
            Objects.nonNull(lookupDetailRelation.getOpdLookupDetailOne()) ?
                OpdLookupDetailTransform.prepareLookupDetailDto(lookupDetailRelation.getOpdLookupDetailOne(), OpdLookupDetailDto.builder()) : null
        )
        .opdLookupDetailManyDto(
            Objects.nonNull(lookupDetailRelation.getOpdLookupDetailMany()) ?
                OpdLookupDetailTransform.prepareLookupDetailDto(lookupDetailRelation.getOpdLookupDetailMany(), OpdLookupDetailDto.builder()) : null
        )
        .createdDate(lookupDetailRelation.getCreatedDate())
        .lastModifiedDate(lookupDetailRelation.getLastModifiedDate())
        .build();
  }
}
