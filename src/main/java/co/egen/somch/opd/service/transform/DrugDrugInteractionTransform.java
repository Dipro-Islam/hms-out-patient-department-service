package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.DrugDrugInteractionDto;
import co.egen.somch.opd.dto.ItemDetailDto;
import co.egen.somch.opd.entity.DrugDrugInteraction;

import java.util.Objects;

public class DrugDrugInteractionTransform {
  public static DrugDrugInteractionDto prepareDrugDrugInteractionResponse(DrugDrugInteraction drugDrugInteraction, DrugDrugInteractionDto drugDrugInteractionDto) {
    return drugDrugInteractionDto
        .setId(drugDrugInteraction.getId())
        .setItemDetailDrugId(drugDrugInteraction.getItemDetailDrugId())
        .setDrugName(drugDrugInteraction.getDrugName())
        .setItemDetailInteractDrugId(drugDrugInteraction.getItemDetailInteractDrugId())
        .setInteractDrugName(drugDrugInteraction.getInteractDrugName())
        .setInteractionAlertMsg(drugDrugInteraction.getInteractionAlertMsg())
        .setSeverityInd(drugDrugInteraction.getSeverityInd())
        .setSeverityText(drugDrugInteraction.getSeverityText())
        .setItemDetailDrugDto(
            Objects.nonNull(drugDrugInteraction.getItemDetailDrug()) ?
                ItemDetailTransform.prepareItemDetailResponse(drugDrugInteraction.getItemDetailDrug(), new ItemDetailDto()) : null
        )
        .setItemDetailInteractDrugDto(
            Objects.nonNull(drugDrugInteraction.getItemDetailInteractDrug()) ?
                ItemDetailTransform.prepareItemDetailResponse(drugDrugInteraction.getItemDetailInteractDrug(), new ItemDetailDto()) : null
        );
  }
}
