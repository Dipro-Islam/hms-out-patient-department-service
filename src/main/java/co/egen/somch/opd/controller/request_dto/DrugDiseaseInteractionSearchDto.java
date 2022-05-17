package co.egen.somch.opd.controller.request_dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DrugDiseaseInteractionSearchDto implements Searchable {
  private String drugItemId;
  private String drugName;
  private String diseaseId;
  private String diseaseName;
  private String interactionAlertMessage;
  private String severityIndicator;
  private String severityText;
  private Integer page;
  private Integer size = 10;
  private String sortKey;
  private String sortOrder;
}
