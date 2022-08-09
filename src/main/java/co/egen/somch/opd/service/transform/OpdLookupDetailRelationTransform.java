package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.OpdLookupDetailDto;
import co.egen.somch.common.dto.opd_service.OpdLookupDetailRelationDto;
import co.egen.somch.opd.entity.OpdLookupDetailRelation;

import java.util.Objects;

import static co.egen.somch.opd.service.transform.OpdLookupDetailTransformService.mapLookupDetailDto;

public class OpdLookupDetailRelationTransform {
  public static OpdLookupDetailRelationDto mapLookupDetailRelationDto(OpdLookupDetailRelation lookupDetailRelation) {
    return OpdLookupDetailRelationDto.builder()
        .id(lookupDetailRelation.getId())
        .opdLookupDetailOneId(lookupDetailRelation.getOpdLookupDetailOneId())
        .opdLookupDetailManyId(lookupDetailRelation.getOpdLookupDetailManyId())
//        .opdLookupDetailOneDto(
//            Objects.nonNull(lookupDetailRelation.getOpdLookupDetailOne()) ?
//                mapLookupDetailDto(lookupDetailRelation.getOpdLookupDetailOne(), new OpdLookupDetailDto()) : null
//        )
//        .opdLookupDetailManyDto(
//            Objects.nonNull(lookupDetailRelation.getOpdLookupDetailMany()) ?
//                mapLookupDetailDto(lookupDetailRelation.getOpdLookupDetailMany(), new OpdLookupDetailDto()) : null
//        )
        .createdDate(lookupDetailRelation.getCreatedDate())
        .lastModifiedDate(lookupDetailRelation.getLastModifiedDate())
        .build();

    //todo: need to fix
  }
}
