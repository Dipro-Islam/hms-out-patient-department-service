package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.DrugDiseaseInteractionDto;
import co.egen.somch.opd.dto.ItemDetailDto;
import co.egen.somch.opd.dto.OpdLookupDetailDto;
import co.egen.somch.opd.entity.DrugDiseaseInteraction;

import java.util.Objects;

public class DrugDiseaseInteractionTransform {
  public static DrugDiseaseInteractionDto prepareDrugDiseaseInteractionResponse(DrugDiseaseInteraction diseaseInteraction, DrugDiseaseInteractionDto drugDiseaseInteractionDto) {
    return drugDiseaseInteractionDto
        .setId(diseaseInteraction.getId())
        .setDrugItemId(diseaseInteraction.getDrugItemId())
        .setDrugName(diseaseInteraction.getDrugName())
        .setDiseaseId(diseaseInteraction.getDiseaseId())
        .setDiseaseName(diseaseInteraction.getDiseaseName())
        .setInteractionAlertMessage(diseaseInteraction.getInteractionAlertMessage())
        .setSeverityIndicator(diseaseInteraction.getSeverityIndicator())
        .setSeverityText(diseaseInteraction.getSeverityText())
        .setItemDetailDto(
            Objects.nonNull(diseaseInteraction.getItemDetail()) ?
                ItemDetailTransform.prepareItemDetailResponse(diseaseInteraction.getItemDetail(), new ItemDetailDto()) : null
        )
        .setOpdLookupDetailDto(
            Objects.nonNull(diseaseInteraction.getOpdLookupDetail()) ?
                OpdLookupDetailTransform.prepareLookupDetailDto(diseaseInteraction.getOpdLookupDetail(), new OpdLookupDetailDto()) : null
        );
  }
}
