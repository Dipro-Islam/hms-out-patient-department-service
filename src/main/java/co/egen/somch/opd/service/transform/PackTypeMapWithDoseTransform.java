package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.OpdLookupDetailDto;
import co.egen.somch.opd.dto.PackTypeMapWithDoseDto;
import co.egen.somch.opd.entity.PackTypeMapWithDose;

import java.util.Objects;

public class PackTypeMapWithDoseTransform {
  public static PackTypeMapWithDoseDto preparePackTypeMapWithDoseDto(PackTypeMapWithDose packTypeMapWithDose, PackTypeMapWithDoseDto packTypeMapWithDoseDto) {
    return packTypeMapWithDoseDto
        .setId(packTypeMapWithDose.getId())
        .setOpdLookupDetailDoseId(packTypeMapWithDose.getOpdLookupDetailDoseId())
        .setOpdLookupDetailPackTypeId(packTypeMapWithDose.getOpdLookupDetailPackTypeId())
        .setOpdLookupDetailDoseDto(
            Objects.nonNull(packTypeMapWithDose.getOpdLookupDetailDose()) ?
                OpdLookupDetailTransform.prepareLookupDetailDto(packTypeMapWithDose.getOpdLookupDetailDose(), new OpdLookupDetailDto()) : null
        )
        .setOpdLookupDetailPackTypeDto(
            Objects.nonNull(packTypeMapWithDose.getOpdLookupDetailPackType()) ?
                OpdLookupDetailTransform.prepareLookupDetailDto(packTypeMapWithDose.getOpdLookupDetailPackType(), new OpdLookupDetailDto()) : null
        )
        .setSerialNo(packTypeMapWithDose.getSerialNo());
  }
}
