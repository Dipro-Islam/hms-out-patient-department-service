package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionAllergyDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionAllergy;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PrescriptionAllergyTransform {
  public static List<PrescriptionAllergy> mapPrescriptionAllergyList(Prescription prescription, List<PrescriptionAllergyDto> prescriptionAllergyDtoList) {
    return prescriptionAllergyDtoList.stream()
      .map(allergyDto -> mapPrescriptionAllergy(prescription, allergyDto))
      .collect(Collectors.toList());
  }

  public static PrescriptionAllergy mapPrescriptionAllergy(Prescription prescription, PrescriptionAllergyDto allergyDto) {
    PrescriptionAllergy prescriptionAllergy = PrescriptionAllergy.builder()
      .id(allergyDto.getId())

      .userInput(allergyDto.getUserInput())
      .opdLookupDetailId(allergyDto.getOpdLookupDetailId())
      .opdLookupDetailName(allergyDto.getOpdLookupDetailName())
      .opdLookupDetailNcId(allergyDto.getOpdLookupDetailNcId())

      .prescriptionId(prescription.getId())
      .prescription(prescription)
      .prescriptionNcId(prescription.getPrescriptionNcId())
      .prescribedById(prescription.getPrescribedById())
      .prescribedByName(prescription.getPrescribedByName())
      .patientId(prescription.getPatientId())
      .patientRegId(prescription.getPatientRegId())
      .admissionId(allergyDto.getAdmissionId())
      .allergyDate(allergyDto.getAllergyDate())
      .doctorId(allergyDto.getDoctorId())

      .allergySeverityId(allergyDto.getAllergySeverityId())
      .allergySeverityName(allergyDto.getAllergySeverityName())
      .allergyType(allergyDto.getAllergyType())
      .remarks(allergyDto.getRemarks())
      .build();

    if (Objects.nonNull(allergyDto.getEnabled()) && allergyDto.getEnabled() == false) {
      prescriptionAllergy.setEnabled(false);
    }
    return prescriptionAllergy;
  }

  public static List<PrescriptionAllergyDto> mapPrescriptionAllergyDtoList(List<PrescriptionAllergy> prescriptionAllergyList) {
    return prescriptionAllergyList.stream().map(prescriptionAllergy -> mapPrescriptionAllergyDto(prescriptionAllergy)).collect(Collectors.toList());
  }

  public static PrescriptionAllergyDto mapPrescriptionAllergyDto(PrescriptionAllergy allergy) {
    return PrescriptionAllergyDto.builder()
      .id(allergy.getId())

      .userInput(allergy.getUserInput())
      .opdLookupDetailId(allergy.getOpdLookupDetailId())
      .opdLookupDetailName(allergy.getOpdLookupDetailName())
      .opdLookupDetailNcId(allergy.getOpdLookupDetailNcId())

      .prescriptionId(allergy.getPrescriptionId())
//        .prescriptionDto(prescriptionDto)
      .prescriptionNcId(allergy.getPrescriptionNcId())
      .prescribedById(allergy.getPrescribedById())
      .prescribedByName(allergy.getPrescribedByName())
      .patientId(allergy.getPatientId())
      .patientRegId(allergy.getPatientRegId())
      .admissionId(allergy.getAdmissionId())
      .allergyDate(allergy.getAllergyDate())
      .doctorId(allergy.getDoctorId())

      .allergySeverityId(allergy.getAllergySeverityId())
      .allergySeverityName(allergy.getAllergySeverityName())

      .allergyType(allergy.getAllergyType())
      .remarks(allergy.getRemarks())
      .createdDate(allergy.getCreatedDate())
      .lastModifiedDate(allergy.getLastModifiedDate())
      .build();
  }
}
