package co.egen.somch.opd.controller.request_dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import co.egen.somch.common.dto.SearchDto;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PhysicalFindingSearchDto extends SearchDto {
  private String prescriptionId;
  private String admissionId;
  private String dynamicGroupId;
  private String dynamicGroupName;
  private String dynamicGroupDetailId;
  private String dynamicGroupDetailName;
  private String dynamicGroupDetailRelationId;
  private String dynamicGroupDetailRelationName;
  private String serialNo;
  private String eyeIndicator;
  private String otherValue;
}
