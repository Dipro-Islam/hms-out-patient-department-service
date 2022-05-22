package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.DrugDrugInteractionDto;
import co.egen.somch.opd.dto.ItemDetailDto;
import co.egen.somch.opd.entity.DrugDrugInteraction;

import java.util.Objects;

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
        .itemDetailDrugDto(
            Objects.nonNull(drugDrugInteraction.getItemDetailDrug()) ?
                ItemDetailTransform.prepareItemDetailResponse(drugDrugInteraction.getItemDetailDrug(), ItemDetailDto.builder()) : null
        )
        .itemDetailInteractDrugDto(
            Objects.nonNull(drugDrugInteraction.getItemDetailInteractDrug()) ?
                ItemDetailTransform.prepareItemDetailResponse(drugDrugInteraction.getItemDetailInteractDrug(), ItemDetailDto.builder()) : null
        )
        .createdDate(drugDrugInteraction.getCreatedDate())
        .lastModifiedDate(drugDrugInteraction.getLastModifiedDate())
        .build();
  }
}
