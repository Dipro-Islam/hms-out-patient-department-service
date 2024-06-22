package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateMedicalHistoryDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplateMedicalHistory;

import java.util.List;
import java.util.stream.Collectors;

public class PrescriptionTemplateMedicalHistoryTransform {

  public static List<PrescriptionTemplateMedicalHistory> mapPrescriptionTemplateMedicalHistoryList(
    PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateMedicalHistoryDto> prescriptionTemplateMedicalHistoryDtoList) {
    return prescriptionTemplateMedicalHistoryDtoList.stream()
      .map(prescriptionTemplateMedicalHistoryDto -> mapPrescriptionTemplateMedicalHistory(prescriptionTemplate, prescriptionTemplateMedicalHistoryDto))
      .collect(Collectors.toList());
  }

  public static PrescriptionTemplateMedicalHistory mapPrescriptionTemplateMedicalHistory(
    PrescriptionTemplate prescriptionTemplate, PrescriptionTemplateMedicalHistoryDto prescriptionTemplateMedicalHistoryDto) {

    PrescriptionTemplateMedicalHistory prescriptionTemplateMedicalHistory = PrescriptionTemplateMedicalHistory.builder()
      .id(prescriptionTemplateMedicalHistoryDto.getId())
      .prescriptionTemplate(prescriptionTemplate)
      .prescriptionTemplateId(prescriptionTemplateMedicalHistoryDto.getPrescriptionTemplateId())
      .userInput(prescriptionTemplateMedicalHistoryDto.getUserInput())
      .opdLookupDetailId(prescriptionTemplateMedicalHistoryDto.getOpdLookupDetailId())
      .opdLookupDetailName(prescriptionTemplateMedicalHistoryDto.getOpdLookupDetailName())
      .opdLookupDetailNcId(prescriptionTemplateMedicalHistoryDto.getOpdLookupDetailNcId())
      .note(prescriptionTemplateMedicalHistoryDto.getNote())
      .build();
    prescriptionTemplateMedicalHistory.setEnabled(prescriptionTemplateMedicalHistoryDto.getEnabled());

    return prescriptionTemplateMedicalHistory;
  }

  public static List<PrescriptionTemplateMedicalHistoryDto> mapPrescriptionTemplateMedicalHistoryDtoList(
    List<PrescriptionTemplateMedicalHistory> prescriptionTemplateMedicalHistoryList) {
    return prescriptionTemplateMedicalHistoryList.stream()
      .map(prescriptionTemplateMedicalHistory -> mapPrescriptionTemplateMedicalHistoryDto(prescriptionTemplateMedicalHistory))
      .collect(Collectors.toList());
  }

  public static PrescriptionTemplateMedicalHistoryDto mapPrescriptionTemplateMedicalHistoryDto(
    PrescriptionTemplateMedicalHistory prescriptionTemplateMedicalHistory) {
    PrescriptionTemplateMedicalHistoryDto prescriptionTemplateMedicalHistoryDto = PrescriptionTemplateMedicalHistoryDto.builder()
      .id(prescriptionTemplateMedicalHistory.getId())
      // .prescriptionTemplate(prescriptionTemplate)
      .prescriptionTemplateId(prescriptionTemplateMedicalHistory.getPrescriptionTemplateId())
      .userInput(prescriptionTemplateMedicalHistory.getUserInput())
      .opdLookupDetailId(prescriptionTemplateMedicalHistory.getOpdLookupDetailId())
      .opdLookupDetailName(prescriptionTemplateMedicalHistory.getOpdLookupDetailName())
      .opdLookupDetailNcId(prescriptionTemplateMedicalHistory.getOpdLookupDetailNcId())
      .note(prescriptionTemplateMedicalHistory.getNote())
      .enabled(prescriptionTemplateMedicalHistory.getEnabled())
      .build();
    return prescriptionTemplateMedicalHistoryDto;
  }
}
