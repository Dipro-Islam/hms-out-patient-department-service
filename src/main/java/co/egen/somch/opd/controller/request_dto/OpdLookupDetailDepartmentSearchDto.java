package co.egen.somch.opd.controller.request_dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OpdLookupDetailDepartmentSearchDto implements Searchable {
  private String opdLookupDetailId;
  private String departmentId;
  private String departmentName;
  private Boolean defaultIndicator;
  private Integer page;
  private Integer size = 10;
  private String sortKey;
  private String sortOrder;
}
