package co.egen.somch.opd.controller.request_dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OpdLookupDetailSearchDto extends SearchDto {
  private String name;
  private Integer serialNo;
  private String opdLookupId;
  private String opdLookupName;
  private String parentOpdLookupDetailId;
  private Boolean defaultIndicator;
}
