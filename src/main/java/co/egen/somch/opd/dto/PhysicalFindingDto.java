package co.egen.somch.opd.dto;

import co.egen.somch.opd.entity.DynamicGroup;
import co.egen.somch.opd.entity.DynamicGroupDetail;
import co.egen.somch.opd.entity.DynamicGroupDetailRelation;
import co.egen.somch.opd.entity.Prescription;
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
  private Prescription prescription;
  private String prescriptionId;
  private String admission_id;
  private DynamicGroup dynamicGroup;
  private String dynamicGroupId;
  private String dynamicGroupName;
  private DynamicGroupDetail dynamicGroupDetail;
  private String dynamicGroupDetailId;
  private String dynamicGroupDetailsName;
  private DynamicGroupDetailRelation dynamicGroupDetailRelation;
  private String dynamicGroupDetailRelationId;
  private String dynamicGroupDetailRelationName;
  private String serialNo;
  private String eyeIndicator;
  private String otherValue;
}
