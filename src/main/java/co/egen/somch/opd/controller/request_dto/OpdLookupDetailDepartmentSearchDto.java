package co.egen.somch.opd.controller.request_dto;

import lombok.*;
import co.egen.somch.common.dto.SearchDto;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OpdLookupDetailDepartmentSearchDto extends SearchDto {
  private String opdLookupDetailId;
  private String departmentId;
  private String departmentName;
  private Boolean defaultIndicator;
}
