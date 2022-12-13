package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplatePastHistoryDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplatePastHistory;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PrescriptionTemplatePastHistoryTransform {
  public static List<PrescriptionTemplatePastHistory> mapPrescriptionTemplatePastHistoryList(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplatePastHistoryDto> prescriptionTemplatePastHistoryDtoList) {

    return prescriptionTemplatePastHistoryDtoList.stream()
            .map(pastHistoryDto -> mapPrescriptionTemplatePastHistory(prescriptionTemplate, pastHistoryDto))
            .collect(Collectors.toList());
  }

  public static PrescriptionTemplatePastHistory mapPrescriptionTemplatePastHistory(PrescriptionTemplate prescriptionTemplate, PrescriptionTemplatePastHistoryDto pastHistoryTemplateDto) {
    PrescriptionTemplatePastHistory prescriptionTemplatePastHistory = PrescriptionTemplatePastHistory.builder()
            .id(pastHistoryTemplateDto.getId())
            .prescriptionTemplate(prescriptionTemplate)
            .prescriptionTemplateId(pastHistoryTemplateDto.getPrescriptionTemplateId())
            .userInput(pastHistoryTemplateDto.getUserInput())
            .opdLookupDetailId(pastHistoryTemplateDto.getOpdLookupDetailId())
            .opdLookupDetailName(pastHistoryTemplateDto.getOpdLookupDetailName())
            .opdLookupDetailNcId(pastHistoryTemplateDto.getOpdLookupDetailNcId())
            .duration(pastHistoryTemplateDto.getDuration())
            .durationUnitId(pastHistoryTemplateDto.getDurationUnitId())
            .durationUnitName(pastHistoryTemplateDto.getDurationUnitName())
            .build();
    prescriptionTemplatePastHistory.setEnabled(pastHistoryTemplateDto.getEnabled());

    return prescriptionTemplatePastHistory;
  }

  public static List<PrescriptionTemplatePastHistoryDto> mapPrescriptionTemplatePastHistoryDtoList(List<PrescriptionTemplatePastHistory> prescriptionTemplatePastHistoryList) {
    return prescriptionTemplatePastHistoryList.stream()
            .map(prescriptionPastHistory -> mapPrescriptionTemplatePastHistoryDto(prescriptionPastHistory))
            .collect(Collectors.toList());
  }

  public static PrescriptionTemplatePastHistoryDto mapPrescriptionTemplatePastHistoryDto(PrescriptionTemplatePastHistory templatePastHistory) {
    return PrescriptionTemplatePastHistoryDto.builder()
            .id(templatePastHistory.getId())
            //.prescriptionTemplate(prescriptionTemplate)
            .prescriptionTemplateId(templatePastHistory.getPrescriptionTemplateId())
            .userInput(templatePastHistory.getUserInput())
            .opdLookupDetailId(templatePastHistory.getOpdLookupDetailId())
            .opdLookupDetailName(templatePastHistory.getOpdLookupDetailName())
            .opdLookupDetailNcId(templatePastHistory.getOpdLookupDetailNcId())
            .duration(templatePastHistory.getDuration())
            .durationUnitId(templatePastHistory.getDurationUnitId())
            .durationUnitName(templatePastHistory.getDurationUnitName())
            .enabled(templatePastHistory.getEnabled())
            .build();
  }
}
