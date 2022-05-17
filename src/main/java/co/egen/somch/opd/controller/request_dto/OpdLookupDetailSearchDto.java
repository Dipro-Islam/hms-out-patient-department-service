package co.egen.somch.opd.controller.request_dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OpdLookupDetailSearchDto implements Searchable {
  private String name;
  private Integer serialNo;
  private String opdLookupId;
  private String opdLookupName;
  private String parentOpdLookupDetailId;
  private Boolean defaultIndicator;
  private Integer page;
  private Integer size = 10;
  private String sortKey;
  private String sortOrder;
}
