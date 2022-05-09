package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.OpdLookupDto;
import co.egen.somch.opd.entity.OpdLookup;

import java.util.Objects;

public class OpdLookupTransform {

    public static OpdLookupDto prepareLookupDto(OpdLookup lookup, OpdLookupDto lookupDto) {
      return lookupDto
         .setId(lookup.getId())
         .setName(lookup.getName())
         .setDescription(lookup.getDescription())
          .setParentOpdLookupDto(
              Objects.nonNull(lookup.getParentOpdLookup()) ?
                  OpdLookupTransform.prepareLookupDto(lookup.getParentOpdLookup(), new OpdLookupDto()) : null
          )
         .setParentOpdLookupId(lookup.getParentOpdLookupId());
    }

    public static OpdLookup prepareLookup(OpdLookup lookup, OpdLookupDto lookupDto) {
      return lookup
         .setId(lookupDto.getId())
         .setName(lookupDto.getName())
         .setDescription(lookupDto.getDescription())
          .setParentOpdLookup(
              Objects.nonNull(lookupDto.getParentOpdLookupDto()) ?
                  OpdLookupTransform.prepareLookup(new OpdLookup(),lookupDto.getParentOpdLookupDto()) : null
          )
         .setParentOpdLookupId(lookupDto.getParentOpdLookupId());
    }

}
