package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.*;
import co.egen.somch.opd.entity.PatientDrugDiseasesInteraction;

import java.util.Objects;

public class PatientDrugDiseasesInteractionTransform {
  public static PatientDrugDiseasesInteractionDto preparePatientDrugDiseasesInteractionDto(PatientDrugDiseasesInteraction patientDrugDiseasesInteraction,
                                                                                           PatientDrugDiseasesInteractionDto patientDrugDiseasesInteractionDto) {
    return patientDrugDiseasesInteractionDto
        .setId(patientDrugDiseasesInteraction.getId())
        .setPatientId(patientDrugDiseasesInteraction.getPatientId())
        .setDateOfDrugDisease(patientDrugDiseasesInteraction.getDateOfDrugDisease())
        .setIdentifiedDoctor(patientDrugDiseasesInteraction.getIdentifiedDoctor())
        .setPrescriptionId(patientDrugDiseasesInteraction.getPrescriptionId())
        .setDrugDiseaseInteractionId(patientDrugDiseasesInteraction.getDrugDiseaseInteractionId())
        .setItemDetailId(patientDrugDiseasesInteraction.getItemDetailId())
        .setDrugName(patientDrugDiseasesInteraction.getDrugName())
        .setOpdLookupDetailId(patientDrugDiseasesInteraction.getOpdLookupDetailId())
        .setDiseasesName(patientDrugDiseasesInteraction.getDiseasesName())
        .setSeverityText(patientDrugDiseasesInteraction.getSeverityText())
        .setInteractionAlertMessage(patientDrugDiseasesInteraction.getInteractionAlertMessage())
        .setSeverityIndicator(patientDrugDiseasesInteraction.getSeverityIndicator())
        .setPrescriptionDto(
            Objects.nonNull(patientDrugDiseasesInteraction.getPrescription()) ?
                PrescriptionTransform.preparePrescriptionDto(patientDrugDiseasesInteraction.getPrescription(), new PrescriptionDto()) : null
        )
        .setDrugDiseaseInteractionDto(
            Objects.nonNull(patientDrugDiseasesInteraction.getDrugDiseaseInteraction()) ?
                DrugDiseaseInteractionTransform.prepareDrugDiseaseInteractionResponse(patientDrugDiseasesInteraction.getDrugDiseaseInteraction(), DrugDiseaseInteractionDto.builder()) : null
        )
        .setItemDetailDto(
            Objects.nonNull(patientDrugDiseasesInteraction.getItemDetail()) ?
                ItemDetailTransform.prepareItemDetailResponse(patientDrugDiseasesInteraction.getItemDetail(), new ItemDetailDto()) : null
        )
        .setOpdLookupDetailDto(
            Objects.nonNull(patientDrugDiseasesInteraction.getOpdLookupDetail()) ?
                OpdLookupDetailTransform.prepareLookupDetailDto(patientDrugDiseasesInteraction.getOpdLookupDetail(), OpdLookupDetailDto.builder()) : null
        );
  }
}
