package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionChronicDiseaseDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDto;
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
        .prescribedById(chronicDiseaseDto.getPrescribedById())
        .prescribedByName(chronicDiseaseDto.getPrescribedByName())
        .patientId(chronicDiseaseDto.getPatientId())
        .patientRegId(chronicDiseaseDto.getPatientRegId())
        .admissionId(chronicDiseaseDto.getAdmissionId())
        .chronicDiseaseId(chronicDiseaseDto.getChronicDiseaseId())
        .chronicDiseaseName(chronicDiseaseDto.getChronicDiseaseName())
        .opdLookupDetailNcId(chronicDiseaseDto.getOpdLookupDetailNcId())
        .chronicDiseaseSeverityId(chronicDiseaseDto.getChronicDiseaseSeverityId())
        .chronicDiseaseSeverityName(chronicDiseaseDto.getChronicDiseaseSeverityName())
        .duration(chronicDiseaseDto.getDuration())
        .durationUnitId(chronicDiseaseDto.getDurationUnitId())
        .durationUnitName(chronicDiseaseDto.getDurationUnitName())
        .build();
  }

  public static List<PrescriptionChronicDiseaseDto> mapPrescriptionChronicDiseaseDtoList(List<PrescriptionChronicDisease> prescriptionChronicDiseaseList) {
    return prescriptionChronicDiseaseList.stream()
        .map(prescriptionChronicDisease -> mapPrescriptionChronicDiseaseDto(prescriptionChronicDisease))
        .collect(Collectors.toList());
  }

  public static PrescriptionChronicDiseaseDto mapPrescriptionChronicDiseaseDto(PrescriptionChronicDisease chronicDisease) {
    return PrescriptionChronicDiseaseDto.builder()
        .id(chronicDisease.getId())
        .prescriptionId(chronicDisease.getPrescriptionId())
//        .prescriptionDto(prescriptionDto)
        .prescriptionNcId(chronicDisease.getPrescriptionNcId())
        .prescribedById(chronicDisease.getPrescribedById())
        .prescribedByName(chronicDisease.getPrescribedByName())
        .patientId(chronicDisease.getPatientId())
        .patientRegId(chronicDisease.getPatientRegId())
        .admissionId(chronicDisease.getAdmissionId())
        .chronicDiseaseId(chronicDisease.getChronicDiseaseId())
        .chronicDiseaseName(chronicDisease.getChronicDiseaseName())
        .opdLookupDetailNcId(chronicDisease.getOpdLookupDetailNcId())
        .chronicDiseaseSeverityId(chronicDisease.getChronicDiseaseSeverityId())
        .chronicDiseaseSeverityName(chronicDisease.getChronicDiseaseSeverityName())
        .duration(chronicDisease.getDuration())
        .durationUnitId(chronicDisease.getDurationUnitId())
        .durationUnitName(chronicDisease.getDurationUnitName())
        .createdDate(chronicDisease.getCreatedDate())
        .lastModifiedDate(chronicDisease.getLastModifiedDate())
        .build();
  }
}
