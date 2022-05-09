package co.egen.somch.opd.dto;

import co.egen.somch.opd.entity.OpdLookupDetail;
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
public class OpdLookupDetailDepartmentDto {
  private String id;
  private OpdLookupDetailDto opdLookupDetailDto;
  private String opdLookupDetailId;
  private String departmentId;
  private String departmentName;
  private Boolean defaultIndicator;
}
