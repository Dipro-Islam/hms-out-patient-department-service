package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.*;
import co.egen.somch.opd.entity.PatientDrugDiseasesInteraction;

import java.util.Objects;

public class PatientDrugDiseasesInteractionTransform {
  public static PatientDrugDiseasesInteractionDto preparePatientDrugDiseasesInteractionDto(PatientDrugDiseasesInteraction patientDrugDiseasesInteraction,
                                                                                           PatientDrugDiseasesInteractionDto.PatientDrugDiseasesInteractionDtoBuilder builderDto) {
    return builderDto
        .id(patientDrugDiseasesInteraction.getId())
        .patientId(patientDrugDiseasesInteraction.getPatientId())
        .dateOfDrugDisease(patientDrugDiseasesInteraction.getDateOfDrugDisease())
        .identifiedDoctor(patientDrugDiseasesInteraction.getIdentifiedDoctor())
        .prescriptionId(patientDrugDiseasesInteraction.getPrescriptionId())
        .drugDiseaseInteractionId(patientDrugDiseasesInteraction.getDrugDiseaseInteractionId())
        .itemDetailId(patientDrugDiseasesInteraction.getItemDetailId())
        .drugName(patientDrugDiseasesInteraction.getDrugName())
        .opdLookupDetailId(patientDrugDiseasesInteraction.getOpdLookupDetailId())
        .diseasesName(patientDrugDiseasesInteraction.getDiseasesName())
        .severityText(patientDrugDiseasesInteraction.getSeverityText())
        .interactionAlertMessage(patientDrugDiseasesInteraction.getInteractionAlertMessage())
        .severityIndicator(patientDrugDiseasesInteraction.getSeverityIndicator())
        .prescriptionDto(
            Objects.nonNull(patientDrugDiseasesInteraction.getPrescription()) ?
                PrescriptionTransform.preparePrescriptionDto(patientDrugDiseasesInteraction.getPrescription(), PrescriptionDto.builder()) : null
        )
        .drugDiseaseInteractionDto(
            Objects.nonNull(patientDrugDiseasesInteraction.getDrugDiseaseInteraction()) ?
                DrugDiseaseInteractionTransform.prepareDrugDiseaseInteractionResponse(patientDrugDiseasesInteraction.getDrugDiseaseInteraction(), DrugDiseaseInteractionDto.builder()) : null
        )
        .itemDetailDto(
            Objects.nonNull(patientDrugDiseasesInteraction.getItemDetail()) ?
                ItemDetailTransform.prepareItemDetailResponse(patientDrugDiseasesInteraction.getItemDetail(), ItemDetailDto.builder()) : null
        )
        .opdLookupDetailDto(
            Objects.nonNull(patientDrugDiseasesInteraction.getOpdLookupDetail()) ?
                OpdLookupDetailTransform.prepareLookupDetailDto(patientDrugDiseasesInteraction.getOpdLookupDetail(), OpdLookupDetailDto.builder()) : null
        )
        .createdDate(patientDrugDiseasesInteraction.getCreatedDate())
        .lastModifiedDate(patientDrugDiseasesInteraction.getLastModifiedDate())
        .build();
  }
}
