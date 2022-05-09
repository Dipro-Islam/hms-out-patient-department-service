package co.egen.somch.opd.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class DynamicGroupDepartmentDto {
  private String id;
  private DynamicGroupDto dynamicGroupDto;
  private String dynamicGroupId;
  private Integer serialNo;
  private String departmentId;
}
