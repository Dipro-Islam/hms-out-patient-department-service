package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionChronicDiseaseDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionChronicDisease;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PrescriptionChronicDiseaseTransform {
  public static List<PrescriptionChronicDisease> mapPrescriptionChronicDiseaseList(Prescription prescription, List<PrescriptionChronicDiseaseDto> prescriptionChronicDiseaseDtoList) {
    return prescriptionChronicDiseaseDtoList.stream()
      .map(chronicDiseaseDto -> mapPrescriptionChronicDisease(prescription, chronicDiseaseDto))
      .collect(Collectors.toList());
  }

  public static PrescriptionChronicDisease mapPrescriptionChronicDisease(Prescription prescription, PrescriptionChronicDiseaseDto chronicDiseaseDto) {
    PrescriptionChronicDisease prescriptionChronicDisease = PrescriptionChronicDisease.builder()
      .id(chronicDiseaseDto.getId())

      .userInput(chronicDiseaseDto.getUserInput())
      .opdLookupDetailId(chronicDiseaseDto.getOpdLookupDetailId())
      .opdLookupDetailName(chronicDiseaseDto.getOpdLookupDetailName())
      .opdLookupDetailNcId(chronicDiseaseDto.getOpdLookupDetailNcId())

      .prescriptionId(prescription.getId())
      .prescription(prescription)
      .prescriptionNcId(prescription.getPrescriptionNcId())
      .prescribedById(prescription.getPrescribedById())
      .prescribedByName(prescription.getPrescribedByName())
      .patientId(prescription.getPatientId())
      .patientRegId(prescription.getPatientRegId())
      .admissionId(prescription.getAdmissionId())
      .admissionNcId(prescription.getAdmissionNcId())
      .opdLookupDetailNcId(chronicDiseaseDto.getOpdLookupDetailNcId())
      .chronicDiseaseSeverityId(chronicDiseaseDto.getChronicDiseaseSeverityId())
      .chronicDiseaseSeverityName(chronicDiseaseDto.getChronicDiseaseSeverityName())
      .duration(chronicDiseaseDto.getDuration())
      .durationUnitId(chronicDiseaseDto.getDurationUnitId())
      .durationUnitName(chronicDiseaseDto.getDurationUnitName())
      .diseaseType(chronicDiseaseDto.getDiseaseType())
      .build();
    if (Objects.nonNull(chronicDiseaseDto.getEnabled()) && chronicDiseaseDto.getEnabled() == false) {
      prescriptionChronicDisease.setEnabled(false);
    }
    return prescriptionChronicDisease;
  }

  public static List<PrescriptionChronicDiseaseDto> mapPrescriptionChronicDiseaseDtoList(List<PrescriptionChronicDisease> prescriptionChronicDiseaseList) {
    return prescriptionChronicDiseaseList.stream()
      .map(prescriptionChronicDisease -> mapPrescriptionChronicDiseaseDto(prescriptionChronicDisease))
      .collect(Collectors.toList());
  }

  public static PrescriptionChronicDiseaseDto mapPrescriptionChronicDiseaseDto(PrescriptionChronicDisease chronicDisease) {
    return PrescriptionChronicDiseaseDto.builder()
      .id(chronicDisease.getId())

      .userInput(chronicDisease.getUserInput())
      .opdLookupDetailId(chronicDisease.getOpdLookupDetailId())
      .opdLookupDetailName(chronicDisease.getOpdLookupDetailName())
      .opdLookupDetailNcId(chronicDisease.getOpdLookupDetailNcId())

      .prescriptionId(chronicDisease.getPrescriptionId())
//        .prescriptionDto(prescriptionDto)
      .prescriptionNcId(chronicDisease.getPrescriptionNcId())
      .prescribedById(chronicDisease.getPrescribedById())
      .prescribedByName(chronicDisease.getPrescribedByName())
      .patientId(chronicDisease.getPatientId())
      .patientRegId(chronicDisease.getPatientRegId())
      .admissionId(chronicDisease.getAdmissionId())
      .admissionNcId(chronicDisease.getAdmissionNcId())
      .opdLookupDetailNcId(chronicDisease.getOpdLookupDetailNcId())
      .chronicDiseaseSeverityId(chronicDisease.getChronicDiseaseSeverityId())
      .chronicDiseaseSeverityName(chronicDisease.getChronicDiseaseSeverityName())
      .duration(chronicDisease.getDuration())
      .durationUnitId(chronicDisease.getDurationUnitId())
      .durationUnitName(chronicDisease.getDurationUnitName())
      .createdDate(chronicDisease.getCreatedDate())
      .lastModifiedDate(chronicDisease.getLastModifiedDate())
      .diseaseType(chronicDisease.getDiseaseType())
      .enabled(chronicDisease.getEnabled())
      .build();
  }
}
