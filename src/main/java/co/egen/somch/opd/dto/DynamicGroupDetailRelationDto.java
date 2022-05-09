package co.egen.somch.opd.dto;

import co.egen.somch.opd.entity.DynamicGroupDetail;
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
public class DynamicGroupDetailRelationDto {
  private String id;
  private DynamicGroupDetailDto dynamicGroupDetailDto;
  private String dynamicGroupDetailId;
  private String detailText;
  private String description;
  private Integer serialNo;
  private Boolean defaultIndicator;
}
