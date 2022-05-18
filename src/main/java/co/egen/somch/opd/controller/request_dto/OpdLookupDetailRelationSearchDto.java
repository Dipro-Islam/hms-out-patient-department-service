package co.egen.somch.opd.controller.request_dto;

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
public class OpdLookupDetailRelationSearchDto extends SearchDto {
  private String opdLookupDetailOneId;
  private String opdLookupDetailManyId;
}
