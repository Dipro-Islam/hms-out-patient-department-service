package co.egen.somch.opd.controller.request_dto;

import lombok.*;
import co.egen.somch.common.dto.SearchDto;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DrugDiseaseInteractionSearchDto extends SearchDto {
  private String drugItemId;
  private String drugName;
  private String diseaseId;
  private String diseaseName;
  private String interactionAlertMessage;
  private String severityIndicator;
  private String severityText;
}
