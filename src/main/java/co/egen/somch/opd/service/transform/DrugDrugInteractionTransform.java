package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.DrugDrugInteractionDto;
import co.egen.somch.opd.entity.DrugDrugInteraction;

public class DrugDrugInteractionTransform {
  public static DrugDrugInteractionDto prepareDrugDrugInteractionResponse(DrugDrugInteraction drugDrugInteraction, DrugDrugInteractionDto.DrugDrugInteractionDtoBuilder builderDto) {
    return builderDto
        .id(drugDrugInteraction.getId())
        .itemDetailDrugId(drugDrugInteraction.getItemDetailDrugId())
        .drugName(drugDrugInteraction.getDrugName())
        .itemDetailInteractDrugId(drugDrugInteraction.getItemDetailInteractDrugId())
        .interactDrugName(drugDrugInteraction.getInteractDrugName())
        .interactionAlertMsg(drugDrugInteraction.getInteractionAlertMsg())
        .severityInd(drugDrugInteraction.getSeverityInd())
        .severityText(drugDrugInteraction.getSeverityText())
        .createdDate(drugDrugInteraction.getCreatedDate())
        .lastModifiedDate(drugDrugInteraction.getLastModifiedDate())
        .build();
  }
}
