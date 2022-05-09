package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.OpdLookupDetailDto;
import co.egen.somch.opd.dto.OpdLookupDetailRelationDto;
import co.egen.somch.opd.entity.OpdLookupDetailRelation;

import java.util.Objects;

public class OpdLookupDetailRelationTransform {
  public static OpdLookupDetailRelationDto prepareLookupDetailRelationDto(OpdLookupDetailRelation lookupDetailRelation, OpdLookupDetailRelationDto opdLookupDetailRelationDto) {
    return opdLookupDetailRelationDto
        .setId(lookupDetailRelation.getId())
        .setOpdLookupDetailOneId(lookupDetailRelation.getOpdLookupDetailOneId())
        .setOpdLookupDetailManyId(lookupDetailRelation.getOpdLookupDetailManyId())
        .setOpdLookupDetailOneDto(
            Objects.nonNull(lookupDetailRelation.getOpdLookupDetailOne()) ?
                OpdLookupDetailTransform.prepareLookupDetailDto(lookupDetailRelation.getOpdLookupDetailOne(), new OpdLookupDetailDto()) : null
        )
        .setOpdLookupDetailManyDto(
            Objects.nonNull(lookupDetailRelation.getOpdLookupDetailMany()) ?
                OpdLookupDetailTransform.prepareLookupDetailDto(lookupDetailRelation.getOpdLookupDetailMany(), new OpdLookupDetailDto()) : null
        );
  }
}
