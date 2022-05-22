package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.OpdLookupDto;
import co.egen.somch.opd.entity.OpdLookup;

import java.util.Objects;

public class OpdLookupTransform {
  public static OpdLookupDto prepareLookupDto(OpdLookup lookup, OpdLookupDto.OpdLookupDtoBuilder builderDto) {
      return builderDto
         .id(lookup.getId())
         .name(lookup.getName())
         .description(lookup.getDescription())
          .parentOpdLookupDto(
              Objects.nonNull(lookup.getParentOpdLookup()) ?
                  OpdLookupTransform.prepareLookupDto(lookup.getParentOpdLookup(), OpdLookupDto.builder()) : null
          )
         .parentOpdLookupId(lookup.getParentOpdLookupId())
          .createdDate(lookup.getCreatedDate())
          .lastModifiedDate(lookup.getLastModifiedDate())
          .build();
    }
}
