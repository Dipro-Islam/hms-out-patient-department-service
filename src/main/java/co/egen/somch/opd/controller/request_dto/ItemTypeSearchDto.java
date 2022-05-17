package co.egen.somch.opd.controller.request_dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ItemTypeSearchDto implements Searchable {
  private String parentId;
  private String name;
  private Integer serialNo;
  private Integer page;
  private Integer size = 10;
  private String sortKey;
  private String sortOrder;
}
