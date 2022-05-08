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
public class DrugDiseaseInteractionDto {
  private String id;
  private ItemDetailDto itemDetailDto;
  private String drugItemId;
  private String drugName;
  private OpdLookupDetailDto opdLookupDetailDto;
  private String diseaseId;
  private String diseaseName;
  private String interactionAlertMessage;
  private String severityIndicator;
  private String severityText;
}
