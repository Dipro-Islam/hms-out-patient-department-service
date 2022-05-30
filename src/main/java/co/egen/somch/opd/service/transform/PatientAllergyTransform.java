package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.AllergySetupDto;
import co.egen.somch.opd.dto.PrescriptionAllergyDto;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.entity.PrescriptionAllergy;

import java.util.Objects;

public class PatientAllergyTransform {
  public static PrescriptionAllergyDto preparePatientAllergyDto(PrescriptionAllergy patientAllergy, PrescriptionAllergyDto.PatientAllergyDtoBuilder builderDto) {
    return builderDto
        .id(patientAllergy.getId())
        .patientId(patientAllergy.getPatientId())
        .allergyDate(patientAllergy.getAllergyDate())
        .doctorId(patientAllergy.getDoctorId())
        .prescriptionId(patientAllergy.getPrescriptionId())
        .allergySetupId(patientAllergy.getAllergySetupId())
        .allergyName(patientAllergy.getAllergyName())
        .allergySeverityId(patientAllergy.getAllergySeverityId())
        .allergySeverityText(patientAllergy.getAllergySeverityText())
        .severityText(patientAllergy.getSeverityText())
        .remarks(patientAllergy.getRemarks())
        .prescriptionDto(
            Objects.nonNull(patientAllergy.getPrescription()) ?
                PrescriptionTransform.preparePrescriptionDto(patientAllergy.getPrescription(), PrescriptionDto.builder()) : null
        )
        .allergySetupDto(
            Objects.nonNull(patientAllergy.getAllergySetup()) ?
                AllergySetupTransform.prepareAllergySetupResponse(patientAllergy.getAllergySetup(), AllergySetupDto.builder()) : null
        )
        .createdDate(patientAllergy.getCreatedDate())
        .lastModifiedDate(patientAllergy.getLastModifiedDate())
        .build();
  }
}
