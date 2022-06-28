package co.egen.somch.opd.controller.request_dto;

import lombok.*;
import co.egen.somch.common.dto.SearchDto;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PackTypeMapWithDoseSearchDto extends SearchDto {
  private String opdLookupDetailDoseId;
  private String opdLookupDetailPackTypeId;
  private Integer serialNo;
}
