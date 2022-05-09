package co.egen.somch.opd.dto;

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
public class OpdLookupDetailDto {
  private String id;
  private String name;
  private String description;
  private Integer serialNo;
  private OpdLookupDto opdLookupDto;
  private String opdLookupId;
  private OpdLookupDetailDto parentOpdLookupDetailDto;
  private String parentOpdLookupDetailId;
  private Boolean defaultIndicator;
}
