package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.AllergySetupDto;
import co.egen.somch.opd.dto.PatientAllergyDto;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.entity.PatientAllergy;

import java.util.Objects;

public class PatientAllergyTransform {
  public static PatientAllergyDto preparePatientAllergyDto(PatientAllergy patientAllergy, PatientAllergyDto patientAllergyDto) {
    return patientAllergyDto
        .setId(patientAllergy.getId())
        .setPatientId(patientAllergy.getPatientId())
        .setAllergyDate(patientAllergy.getAllergyDate())
        .setDoctorId(patientAllergy.getDoctorId())
        .setPrescriptionId(patientAllergy.getPrescriptionId())
        .setAllergySetupId(patientAllergy.getAllergySetupId())
        .setAllergyName(patientAllergy.getAllergyName())
        .setAllergySeverityId(patientAllergy.getAllergySeverityId())
        .setAllergySeverityText(patientAllergy.getAllergySeverityText())
        .setSeverityText(patientAllergy.getSeverityText())
        .setRemarks(patientAllergy.getRemarks())
        .setPrescriptionDto(
            Objects.nonNull(patientAllergy.getPrescription()) ?
                PrescriptionTransform.preparePrescriptionDto(patientAllergy.getPrescription(), new PrescriptionDto()) : null
        )
        .setAllergySetupDto(
            Objects.nonNull(patientAllergy.getAllergySetup()) ?
                AllergySetupTransform.prepareAllergySetupResponse(patientAllergy.getAllergySetup(), AllergySetupDto.builder()) : null
        );
  }
}
