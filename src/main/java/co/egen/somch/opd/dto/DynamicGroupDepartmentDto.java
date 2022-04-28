package co.egen.somch.opd.dto;

import co.egen.somch.opd.entity.DynamicGroup;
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
  private DynamicGroup dynamicGroup;
  private String dynamicGroupId;
  private Integer serialNo;
  private String departmentId;
}
