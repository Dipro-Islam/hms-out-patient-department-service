package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.OpdLookupDetailDepartmentDto;
import co.egen.somch.opd.dto.OpdLookupDetailDto;
import co.egen.somch.opd.entity.OpdLookupDetailDepartment;

import java.util.Objects;

public class OpdLookupDetailDepartmentTransform {
  public static OpdLookupDetailDepartmentDto prepareLookupDetailDepartmentDto(OpdLookupDetailDepartment lookupDetailDepartment, OpdLookupDetailDepartmentDto lookupDetailDepartmentDto) {
    return lookupDetailDepartmentDto
        .setId(lookupDetailDepartment.getId())
        .setDepartmentId(lookupDetailDepartment.getDepartmentId())
        .setDefaultIndicator(lookupDetailDepartment.getDefaultIndicator())
        .setDepartmentName(lookupDetailDepartment.getDepartmentName())
        .setOpdLookupDetailId(lookupDetailDepartment.getOpdLookupDetailId())
        .setOpdLookupDetailDto(
            Objects.nonNull(lookupDetailDepartment.getOpdLookupDetail()) ?
                OpdLookupDetailTransform.prepareLookupDetailDto(lookupDetailDepartment.getOpdLookupDetail(), new OpdLookupDetailDto()) : null
        );
  }
}
