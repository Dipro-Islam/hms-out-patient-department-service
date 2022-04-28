package co.egen.somch.opd.dto;

import co.egen.somch.opd.entity.ItemDetail;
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
public class DrugDiseaseInteractionDto {
  private String id;
  private ItemDetail itemDetail;
  private String drugItemId;
  private String drugName;
  private OpdLookupDetail opdLookupDetail;
  private String diseaseId;
  private String diseaseName;
  private String interactionAlertMessage;
  private String severityIndicator;
  private String severityText;
}
