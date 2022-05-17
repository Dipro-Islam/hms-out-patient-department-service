package co.egen.somch.opd.controller.request_dto;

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
public class PhysicalFindingSearchDto implements Searchable {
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
  private Integer page;
  private Integer size = 10;
  private String sortKey;
  private String sortOrder;
}
