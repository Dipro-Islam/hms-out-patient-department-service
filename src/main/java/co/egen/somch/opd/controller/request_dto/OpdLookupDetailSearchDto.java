package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.opd.enums.OpdLookupEnum;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OpdLookupDetailSearchDto extends SearchDto {
  private String name;
  private Integer serialNo;
  private String searchTerm;
  private List<OpdLookupEnum> lookupEnumKeyList;

}
