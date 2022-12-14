package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateChronicDiseaseDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplateChronicDisease;

import java.util.List;
import java.util.stream.Collectors;

public class PrescriptionTemplateChronicDiseaseTransform {

  public static List<PrescriptionTemplateChronicDisease> mapPrescriptionTemplateChronicDiseaseList(
          PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateChronicDiseaseDto> prescriptionTemplateChronicDiseaseDtoList) {
    return prescriptionTemplateChronicDiseaseDtoList.stream()
            .map(prescriptionTemplateChronicDiseaseDto -> mapPrescriptionTemplateChronicDisease(prescriptionTemplate, prescriptionTemplateChronicDiseaseDto))
            .collect(Collectors.toList());
  }

  public static PrescriptionTemplateChronicDisease mapPrescriptionTemplateChronicDisease(
          PrescriptionTemplate prescriptionTemplate, PrescriptionTemplateChronicDiseaseDto prescriptionTemplateChronicDiseaseDto) {

    PrescriptionTemplateChronicDisease prescriptionTemplateChronicDisease = PrescriptionTemplateChronicDisease.builder()
            .id(prescriptionTemplateChronicDiseaseDto.getId())
            .prescriptionTemplate(prescriptionTemplate)
            .userInput(prescriptionTemplateChronicDiseaseDto.getUserInput())
            .opdLookupDetailId(prescriptionTemplateChronicDiseaseDto.getOpdLookupDetailId())
            .opdLookupDetailName(prescriptionTemplateChronicDiseaseDto.getOpdLookupDetailName())
            .opdLookupDetailNcId(prescriptionTemplateChronicDiseaseDto.getOpdLookupDetailNcId())
            .chronicDiseaseSeverityId(prescriptionTemplateChronicDiseaseDto.getChronicDiseaseSeverityId())
            .chronicDiseaseSeverityName(prescriptionTemplateChronicDiseaseDto.getChronicDiseaseSeverityName())
            .duration(prescriptionTemplateChronicDiseaseDto.getDuration())
            .durationUnitId(prescriptionTemplateChronicDiseaseDto.getDurationUnitId())
            .durationUnitName(prescriptionTemplateChronicDiseaseDto.getDurationUnitName())
            .build();
    prescriptionTemplateChronicDisease.setEnabled(prescriptionTemplateChronicDiseaseDto.getEnabled());

    return prescriptionTemplateChronicDisease;
  }

  public static List<PrescriptionTemplateChronicDiseaseDto> mapPrescriptionTemplateChronicDiseaseDtoList(
          List<PrescriptionTemplateChronicDisease> prescriptionTemplateChronicDiseaseList) {
    return prescriptionTemplateChronicDiseaseList.stream()
            .map(prescriptionTemplateChronicDisease -> mapPrescriptionTemplateChronicDiseaseDto(prescriptionTemplateChronicDisease))
            .collect(Collectors.toList());
  }

  public static PrescriptionTemplateChronicDiseaseDto mapPrescriptionTemplateChronicDiseaseDto(
          PrescriptionTemplateChronicDisease prescriptionTemplateChronicDisease) {
    PrescriptionTemplateChronicDiseaseDto prescriptionTemplateChronicDiseaseDto = PrescriptionTemplateChronicDiseaseDto.builder()
            .id(prescriptionTemplateChronicDisease.getId())
           // .prescriptionTemplate(prescriptionTemplate)
            .prescriptionTemplateId(prescriptionTemplateChronicDisease.getPrescriptionTemplateId())
            .userInput(prescriptionTemplateChronicDisease.getUserInput())
            .opdLookupDetailId(prescriptionTemplateChronicDisease.getOpdLookupDetailId())
            .opdLookupDetailName(prescriptionTemplateChronicDisease.getOpdLookupDetailName())
            .opdLookupDetailNcId(prescriptionTemplateChronicDisease.getOpdLookupDetailNcId())
            .chronicDiseaseSeverityId(prescriptionTemplateChronicDisease.getChronicDiseaseSeverityId())
            .chronicDiseaseSeverityName(prescriptionTemplateChronicDisease.getChronicDiseaseSeverityName())
            .duration(prescriptionTemplateChronicDisease.getDuration())
            .durationUnitId(prescriptionTemplateChronicDisease.getDurationUnitId())
            .durationUnitName(prescriptionTemplateChronicDisease.getDurationUnitName())
            .enabled(prescriptionTemplateChronicDisease.getEnabled())
            .build();
    return prescriptionTemplateChronicDiseaseDto;
  }
}
