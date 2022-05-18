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
public class DynamicGroupDetailDto {
  private String id;
  private DynamicGroupDto dynamicGroupDto;
  private String dynamicGroupId;
  private String detailText;
  private String description;
  private Integer serialNo;
  private Boolean defaultIndicator;
  private Boolean valueTypeIndicator;
  private DynamicGroupDetailDto parentDynamicGroupDetailDto;
  private String parentDynamicGroupDetailId;
}
