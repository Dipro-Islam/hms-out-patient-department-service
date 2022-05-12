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
public class PhysicalFindingDto {
  private String id;
  private PrescriptionDto prescriptionDto;
  private String prescriptionId;
  private String admissionId;
  private DynamicGroupDto dynamicGroupDto;
  private String dynamicGroupId;
  private String dynamicGroupName;
  private DynamicGroupDetailDto dynamicGroupDetailDto;
  private String dynamicGroupDetailId;
  private String dynamicGroupDetailName;
  private DynamicGroupDetailRelationDto dynamicGroupDetailRelationDto;
  private String dynamicGroupDetailRelationId;
  private String dynamicGroupDetailRelationName;
  private String serialNo;
  private String eyeIndicator;
  private String otherValue;
}
