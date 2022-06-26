package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.OpdLookupDetailRelationDto;
import co.egen.somch.opd.entity.OpdLookupDetailRelation;

import java.util.Objects;

public class OpdLookupDetailRelationTransform {
  public static OpdLookupDetailRelationDto mapLookupDetailRelationDto(OpdLookupDetailRelation lookupDetailRelation) {
    return OpdLookupDetailRelationDto.builder()
        .id(lookupDetailRelation.getId())
        .opdLookupDetailOneId(lookupDetailRelation.getOpdLookupDetailOneId())
        .opdLookupDetailManyId(lookupDetailRelation.getOpdLookupDetailManyId())
        /*.opdLookupDetailOneDto(
            Objects.nonNull(lookupDetailRelation.getOpdLookupDetailOne()) ?
                mapLookupDetailDto(lookupDetailRelation.getOpdLookupDetailOne()) : null
        )
        .opdLookupDetailManyDto(
            Objects.nonNull(lookupDetailRelation.getOpdLookupDetailMany()) ?
                mapLookupDetailDto(lookupDetailRelation.getOpdLookupDetailMany()) : null
        )*/
        .createdDate(lookupDetailRelation.getCreatedDate())
        .lastModifiedDate(lookupDetailRelation.getLastModifiedDate())
        .build();

    //todo: need to fix
  }
}
