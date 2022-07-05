package co.egen.somch.opd.controller.request_dto;

import lombok.*;
import co.egen.somch.common.dto.SearchDto;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ItemTypeSearchDto extends SearchDto {
  private String parentId;
  private String name;
  private Integer serialNo;
}
