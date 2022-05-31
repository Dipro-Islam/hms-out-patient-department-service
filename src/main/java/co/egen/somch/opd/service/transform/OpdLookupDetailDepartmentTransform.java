package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.OpdLookupDetailDepartmentDto;
import co.egen.somch.opd.dto.OpdLookupDetailDto;
import co.egen.somch.opd.entity.OpdLookupDetailDepartment;

import java.util.Objects;

import static co.egen.somch.opd.service.transform.OpdLookupDetailTransform.prepareLookupDetailDto;

public class OpdLookupDetailDepartmentTransform {
  public static OpdLookupDetailDepartmentDto prepareLookupDetailDepartmentDto(OpdLookupDetailDepartment lookupDetailDepartment, OpdLookupDetailDepartmentDto.OpdLookupDetailDepartmentDtoBuilder builderDto) {
    return builderDto
        .id(lookupDetailDepartment.getId())
        .departmentId(lookupDetailDepartment.getDepartmentId())
        .defaultIndicator(lookupDetailDepartment.getDefaultIndicator())
        .departmentName(lookupDetailDepartment.getDepartmentName())
        .opdLookupDetailId(lookupDetailDepartment.getOpdLookupDetailId())
        .opdLookupDetailDto(
            Objects.nonNull(lookupDetailDepartment.getOpdLookupDetail()) ?
                prepareLookupDetailDto(lookupDetailDepartment.getOpdLookupDetail(), OpdLookupDetailDto.builder()) : null
        )
        .createdDate(lookupDetailDepartment.getCreatedDate())
        .lastModifiedDate(lookupDetailDepartment.getLastModifiedDate())
        .build();
  }
}
