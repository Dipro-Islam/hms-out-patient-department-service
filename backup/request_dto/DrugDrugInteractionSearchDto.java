package co.egen.somch.opd.controller.request_dto;

import lombok.*;
import co.egen.somch.common.dto.SearchDto;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DrugDrugInteractionSearchDto extends SearchDto {
  private String itemDetailDrugId;
  private String drugName;
  private String itemDetailInteractDrugId;
  private String interactDrugName;
  private String interactionAlertMsg;
  private String severityInd;
  private String severityText;
}
