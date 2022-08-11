package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.dto.SearchDto;
import co.egen.somch.common.enums.opd_service.OpdLookupDetailRelationTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class OpdLookupDetailRelationSearchDto extends SearchDto {
  private String id;
  private List<String> idList;
  private String firstLookupDetailId;
  private List<String> firstLookupDetailIdList;
  private String firstLookupDetailName;
  private String firstLookupEnumKey;
  private String firstLookupEnumValue;
  private OpdLookupDetailRelationTypeEnum firstLookupDetailType;
  private String secondLookupDetailId;
  private List<String> secondLookupDetailIdList;
  private String secondLookupDetailName;
  private String secondLookupEnumKey;
  private String secondLookupEnumValue;
  private OpdLookupDetailRelationTypeEnum secondLookupDetailType;
}
