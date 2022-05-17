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
public class AllergySetupSearchDto implements Searchable {
  private String name;
  private String categoryAllergy;

  private Integer page;
  private Integer size = 10;

  private String sortKey;
  private String sortOrder;
}
