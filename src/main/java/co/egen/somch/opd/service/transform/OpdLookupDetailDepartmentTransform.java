package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.OpdLookupDetailDepartmentDto;
import co.egen.somch.opd.entity.OpdLookupDetailDepartment;

import java.util.Objects;

public class OpdLookupDetailDepartmentTransform {
  public static OpdLookupDetailDepartmentDto mapLookupDetailDepartmentDto(OpdLookupDetailDepartment lookupDetailDepartment) {
    return OpdLookupDetailDepartmentDto.builder()
        .id(lookupDetailDepartment.getId())
        .departmentId(lookupDetailDepartment.getDepartmentId())
        .defaultIndicator(lookupDetailDepartment.getDefaultIndicator())
        .departmentName(lookupDetailDepartment.getDepartmentName())
        .opdLookupDetailId(lookupDetailDepartment.getOpdLookupDetailId())
        /*.opdLookupDetailDto(
            Objects.nonNull(lookupDetailDepartment.getOpdLookupDetail()) ?
              OpdLookupDetailTransformService.mapLookupDetailDto(lookupDetailDepartment.getOpdLookupDetail()) : null
        )*/
        .createdDate(lookupDetailDepartment.getCreatedDate())
        .lastModifiedDate(lookupDetailDepartment.getLastModifiedDate())
        .build();

        //todo: need to fix
  }
}
