package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.LookupDto;
import co.egen.somch.opd.entity.OpdLookup;

public class LookupTransform {
    public static LookupDto prepareLookupDto(OpdLookup lookup, LookupDto lookupDto) {
         lookupDto.setId(lookup.getId());
         lookupDto.setName(lookup.getName());
         lookupDto.setDescription(lookup.getDescription());
         lookupDto.setParentId(lookup.getParentOpdLookupId());
         return lookupDto;
    }
}
