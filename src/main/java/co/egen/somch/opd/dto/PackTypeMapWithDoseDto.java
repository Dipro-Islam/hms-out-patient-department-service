package co.egen.somch.opd.dto;

import co.egen.somch.opd.entity.OpdLookupDetail;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PackTypeMapWithDoseDto {
  private String id;
  private OpdLookupDetailDto opdLookupDetailDoseDto;
  private String opdLookupDetailDoseId;
  private OpdLookupDetailDto opdLookupDetailPackTypeDto;
  private String opdLookupDetailPackTypeId;
  private Integer serialNo;
}
