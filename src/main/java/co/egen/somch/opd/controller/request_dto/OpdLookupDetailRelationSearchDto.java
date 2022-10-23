package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.dto.SearchDto;
import co.egen.somch.common.enums.opd_service.OpdLookupDetailRelationTypeEnum;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OpdLookupDetailRelationSearchDto extends SearchDto {
  private String id;
  private List<String> idList;
  private String firstLookupDetailId;
  private List<String> firstLookupDetailIdList;
  private String firstLookupDetailName;
  private String firstLookupEnumKey;
  private String firstLookupEnumValue;
  private String secondLookupDetailId;
  private List<String> secondLookupDetailIdList;
  private String secondLookupDetailName;
  private String secondLookupEnumKey;
  private String secondLookupEnumValue;
  private String searchTerm;
  private OpdLookupDetailRelationTypeEnum opdLookupDetailRelationTypeEnum;
  private List<OpdLookupDetailRelationTypeEnum> opdLookupDetailRelationTypeEnumList;
}
