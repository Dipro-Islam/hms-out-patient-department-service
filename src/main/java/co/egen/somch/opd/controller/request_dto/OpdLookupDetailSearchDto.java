package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.enums.opd_service.OpdLookupEnum;
import lombok.*;

import java.util.List;
import co.egen.somch.common.dto.SearchDto;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OpdLookupDetailSearchDto extends SearchDto {

  private String name;
  private String searchTerm;
  private List<OpdLookupEnum> lookupEnumKeyList;
  private OpdLookupEnum opdLookupEnumKey;
  private String opdLookupDetailNcId;
  private Boolean enabled;

}
