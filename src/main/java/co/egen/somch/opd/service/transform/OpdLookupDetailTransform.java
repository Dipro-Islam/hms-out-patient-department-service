package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.OpdLookupDetailDto;
import co.egen.somch.opd.dto.OpdLookupDto;
import co.egen.somch.opd.entity.OpdLookupDetail;

import java.util.Objects;

import static co.egen.somch.opd.service.transform.OpdLookupTransform.prepareLookupDto;

public class OpdLookupDetailTransform {
  public static OpdLookupDetailDto prepareLookupDetailDto(OpdLookupDetail lookupDetail, OpdLookupDetailDto.OpdLookupDetailDtoBuilder builderDto) {
    return builderDto
        .id(lookupDetail.getId())
        .name(lookupDetail.getName())
        .description(lookupDetail.getDescription())
        .serialNo(lookupDetail.getSerialNo())
        .opdLookupId(lookupDetail.getOpdLookupId())
        .parentOpdLookupDetailId(lookupDetail.getParentOpdLookupDetailId())
        .defaultIndicator(lookupDetail.getDefaultIndicator())
        .opdLookupDto(
            Objects.nonNull(lookupDetail.getOpdLookup()) ?
                prepareLookupDto(lookupDetail.getOpdLookup(), OpdLookupDto.builder()) : null
        )
        .parentOpdLookupDetailDto(
            Objects.nonNull(lookupDetail.getParentOpdLookupDetail()) ?
                prepareLookupDetailDto(lookupDetail.getParentOpdLookupDetail(), OpdLookupDetailDto.builder()) : null
        )
        .createdDate(lookupDetail.getCreatedDate())
        .lastModifiedDate(lookupDetail.getLastModifiedDate())
        .build();
  }
}
