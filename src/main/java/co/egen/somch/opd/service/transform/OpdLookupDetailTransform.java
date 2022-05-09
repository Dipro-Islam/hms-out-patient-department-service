package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.OpdLookupDetailDto;
import co.egen.somch.opd.dto.OpdLookupDto;
import co.egen.somch.opd.entity.OpdLookupDetail;

import java.util.Objects;

public class OpdLookupDetailTransform {
  public static OpdLookupDetailDto prepareLookupDetailDto(OpdLookupDetail lookupDetail, OpdLookupDetailDto lookupDetailDto) {
    return lookupDetailDto
        .setId(lookupDetail.getId())
        .setName(lookupDetail.getName())
        .setDescription(lookupDetail.getDescription())
        .setSerialNo(lookupDetail.getSerialNo())
        .setOpdLookupId(lookupDetail.getOpdLookupId())
        .setParentOpdLookupDetailId(lookupDetail.getParentOpdLookupDetailId())
        .setDefaultIndicator(lookupDetail.getDefaultIndicator())
        .setOpdLookupDto(
            Objects.nonNull(lookupDetail.getOpdLookup()) ?
                OpdLookupTransform.prepareLookupDto(lookupDetail.getOpdLookup(), new OpdLookupDto()) : null
        )
        .setParentOpdLookupDetailDto(
            Objects.nonNull(lookupDetail.getParentOpdLookupDetail()) ?
                OpdLookupDetailTransform.prepareLookupDetailDto(lookupDetail.getParentOpdLookupDetail(), new OpdLookupDetailDto()) : null
        );
  }

  /*public static OpdLookupDetailDto prepareLookupDetail(OpdLookupDetail lookup, OpdLookupDetailDto lookupDto) {
    return lookup
        .setId(lookupDto.getId())
        .setName(lookupDto.getName())
        .setDescription(lookupDto.getDescription())
        .setParentOpdLookup(
            Objects.nonNull(lookupDto.getParentOpdLookup()) ?
                OpdLookupTransform.prepareLookup(new OpdLookup(),lookupDto.getParentOpdLookup()) : null
        )
        .setParentOpdLookupId(lookupDto.getParentOpdLookupId());
  }*/
}
