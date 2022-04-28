package co.egen.somch.opd.dto;

import co.egen.somch.opd.entity.ItemDetail;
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
public class DrugDrugInteractionDto {
  private String id;
  private ItemDetail itemDetailDrug;
  private String itemDetailDrugId;
  private String drugName;
  private ItemDetail itemDetailInteractDrug;
  private String itemDetailInteractDrugId;
  private String interactDrugName;
  private String interactionAlertMsg;
  private String severityInd;
  private String severityText;
}
