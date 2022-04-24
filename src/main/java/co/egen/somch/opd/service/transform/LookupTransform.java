package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.controller.response_dto.LookupResponse;
import co.egen.somch.opd.entity.OpdLookup;

public class LookupTransform {
    public static LookupResponse prepareLookupResponse(OpdLookup lookup) {
        return LookupResponse.builder()
                .id(lookup.getId())
                .name(lookup.getName())
                .description(lookup.getDescription())
                .parentId(lookup.getParentOpdLookupId())
                .build();
    }
}
