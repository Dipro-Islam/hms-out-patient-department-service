package co.egen.somch.opd.controller.request_dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DrugDrugInteractionSearchDto implements Searchable {
  private String itemDetailDrugId;
  private String drugName;
  private String itemDetailInteractDrugId;
  private String interactDrugName;
  private String interactionAlertMsg;
  private String severityInd;
  private String severityText;
  private Integer page;
  private Integer size = 10;
  private String sortKey;
  private String sortOrder;
}
