package co.egen.somch.opd.controller.request_dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PackTypeMapWithDoseSearchDto implements Searchable {
  private String opdLookupDetailDoseId;
  private String opdLookupDetailPackTypeId;
  private Integer serialNo;
  private Integer page;
  private Integer size = 10;
  private String sortKey;
  private String sortOrder;
}
