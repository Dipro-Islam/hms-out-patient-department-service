package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.OpdLookupDetailDto;
import co.egen.somch.opd.dto.PackTypeMapWithDoseDto;
import co.egen.somch.opd.entity.PackTypeMapWithDose;

import java.util.Objects;

public class PackTypeMapWithDoseTransform {
  public static PackTypeMapWithDoseDto preparePackTypeMapWithDoseDto(PackTypeMapWithDose packTypeMapWithDose, PackTypeMapWithDoseDto.PackTypeMapWithDoseDtoBuilder builderDto) {
    return builderDto
        .id(packTypeMapWithDose.getId())
        .opdLookupDetailDoseId(packTypeMapWithDose.getOpdLookupDetailDoseId())
        .opdLookupDetailPackTypeId(packTypeMapWithDose.getOpdLookupDetailPackTypeId())
        .opdLookupDetailDoseDto(
            Objects.nonNull(packTypeMapWithDose.getOpdLookupDetailDose()) ?
                OpdLookupDetailTransform.prepareLookupDetailDto(packTypeMapWithDose.getOpdLookupDetailDose(), OpdLookupDetailDto.builder()) : null
        )
        .opdLookupDetailPackTypeDto(
            Objects.nonNull(packTypeMapWithDose.getOpdLookupDetailPackType()) ?
                OpdLookupDetailTransform.prepareLookupDetailDto(packTypeMapWithDose.getOpdLookupDetailPackType(), OpdLookupDetailDto.builder()) : null
        )
        .serialNo(packTypeMapWithDose.getSerialNo())
        .createdDate(packTypeMapWithDose.getCreatedDate())
        .lastModifiedDate(packTypeMapWithDose.getLastModifiedDate())
        .build();
  }
}
