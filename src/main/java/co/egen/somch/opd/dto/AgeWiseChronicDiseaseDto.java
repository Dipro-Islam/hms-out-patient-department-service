package co.egen.somch.opd.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AgeWiseChronicDiseaseDto {
  private String opdLookupDetailName;
  private Integer age;
  private Long totalCount;

}
