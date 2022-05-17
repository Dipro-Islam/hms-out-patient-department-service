package co.egen.somch.opd.controller.request_dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OpdLookupDetailRelationSearchDto implements Searchable {
  private String opdLookupDetailOneId;
  private String opdLookupDetailManyId;
  private Integer page;
  private Integer size = 10;
  private String sortKey;
  private String sortOrder;
}
