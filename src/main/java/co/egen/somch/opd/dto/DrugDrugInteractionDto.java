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
public class DrugDrugInteractionDto {
  private String id;
  private ItemDetailDto itemDetailDrugDto;
  private String itemDetailDrugId;
  private String drugName;
  private ItemDetailDto itemDetailInteractDrugDto;
  private String itemDetailInteractDrugId;
  private String interactDrugName;
  private String interactionAlertMsg;
  private String severityInd;
  private String severityText;
}
