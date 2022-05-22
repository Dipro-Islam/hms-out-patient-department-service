package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.DrugDiseaseInteractionDto;
import co.egen.somch.opd.dto.ItemDetailDto;
import co.egen.somch.opd.dto.OpdLookupDetailDto;
import co.egen.somch.opd.entity.DrugDiseaseInteraction;

import java.util.Objects;

public class DrugDiseaseInteractionTransform {
  public static DrugDiseaseInteractionDto prepareDrugDiseaseInteractionResponse(DrugDiseaseInteraction diseaseInteraction, DrugDiseaseInteractionDto.DrugDiseaseInteractionDtoBuilder builderDto) {
    return builderDto
        .id(diseaseInteraction.getId())
        .drugItemId(diseaseInteraction.getDrugItemId())
        .drugName(diseaseInteraction.getDrugName())
        .diseaseId(diseaseInteraction.getDiseaseId())
        .diseaseName(diseaseInteraction.getDiseaseName())
        .interactionAlertMessage(diseaseInteraction.getInteractionAlertMessage())
        .severityIndicator(diseaseInteraction.getSeverityIndicator())
        .severityText(diseaseInteraction.getSeverityText())
        .itemDetailDto(
            Objects.nonNull(diseaseInteraction.getItemDetail()) ?
                ItemDetailTransform.prepareItemDetailResponse(diseaseInteraction.getItemDetail(), ItemDetailDto.builder()) : null
        )
        .opdLookupDetailDto(
            Objects.nonNull(diseaseInteraction.getOpdLookupDetail()) ?
                OpdLookupDetailTransform.prepareLookupDetailDto(diseaseInteraction.getOpdLookupDetail(), OpdLookupDetailDto.builder()) : null
        )
        .createdDate(diseaseInteraction.getCreatedDate())
        .lastModifiedDate(diseaseInteraction.getLastModifiedDate())
        .build();
  }
}
