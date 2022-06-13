package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.PrescriptionChronicDiseaseDto;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionChronicDisease;

import java.util.List;
import java.util.stream.Collectors;

public class PrescriptionChronicDiseaseTransform {
  public static List<PrescriptionChronicDisease> mapPrescriptionChronicDiseaseList(Prescription prescription, PrescriptionDto prescriptionDto) {
    return prescriptionDto.getPrescriptionChronicDiseaseDtoList().stream()
        .map(chronicDiseaseDto -> mapPrescriptionChronicDisease(prescription, chronicDiseaseDto))
        .collect(Collectors.toList());
  }

  private static PrescriptionChronicDisease mapPrescriptionChronicDisease(Prescription prescription, PrescriptionChronicDiseaseDto chronicDiseaseDto) {
    return PrescriptionChronicDisease.builder()
        .prescription(prescription)
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .admissionId(chronicDiseaseDto.getAdmissionId())
        .chronicDiseaseId(chronicDiseaseDto.getChronicDiseaseId())
        .chronicDiseaseName(chronicDiseaseDto.getChronicDiseaseName())
        .chronicDiseaseSeverityId(chronicDiseaseDto.getChronicDiseaseSeverityId())
        .chronicDiseaseSeverityName(chronicDiseaseDto.getChronicDiseaseSeverityName())
        .build();
  }

  public static List<PrescriptionChronicDiseaseDto> mapPrescriptionChronicDiseaseDtoList(List<PrescriptionChronicDisease> prescriptionChronicDiseaseList, PrescriptionDto prescriptionDto) {
    return prescriptionChronicDiseaseList.stream()
        .map(prescriptionChronicDisease -> mapPrescriptionChronicDiseaseDto(prescriptionDto, prescriptionChronicDisease))
        .collect(Collectors.toList());
  }

  public static PrescriptionChronicDiseaseDto mapPrescriptionChronicDiseaseDto(PrescriptionDto prescriptionDto, PrescriptionChronicDisease chronicDisease) {
    return PrescriptionChronicDiseaseDto.builder()
        .id(chronicDisease.getId())
        .prescriptionId(prescriptionDto.getId())
        .prescriptionDto(prescriptionDto)
        .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
        .admissionId(chronicDisease.getAdmissionId())
        .chronicDiseaseId(chronicDisease.getChronicDiseaseId())
        .chronicDiseaseName(chronicDisease.getChronicDiseaseName())
        .chronicDiseaseSeverityId(chronicDisease.getChronicDiseaseSeverityId())
        .chronicDiseaseSeverityName(chronicDisease.getChronicDiseaseSeverityName())
        .createdDate(chronicDisease.getCreatedDate())
        .lastModifiedDate(chronicDisease.getLastModifiedDate())
        .build();
  }
}
