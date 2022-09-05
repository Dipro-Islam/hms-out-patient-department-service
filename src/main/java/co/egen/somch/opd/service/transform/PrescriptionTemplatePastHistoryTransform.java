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
        .prescriptionTemplate(prescriptionTemplate)
        .admissionId(pastHistoryTemplateDto.getAdmissionId())
        .pastHistoryId(pastHistoryTemplateDto.getPastHistoryId())
        .pastHistory(pastHistoryTemplateDto.getPastHistory())
        .opdLookupDetailNcId(pastHistoryTemplateDto.getOpdLookupDetailNcId())
        .duration(pastHistoryTemplateDto.getDuration())
        .durationUnitId(pastHistoryTemplateDto.getDurationUnitId())
        .durationUnitName(pastHistoryTemplateDto.getDurationUnitName())
        .build();
    if (Objects.nonNull(pastHistoryTemplateDto.getEnabled()) && pastHistoryTemplateDto.getEnabled() == false) {
      prescriptionTemplatePastHistory.setEnabled(false);
    }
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
        .prescriptionTemplateId(templatePastHistory.getPrescriptionTemplateId())
        .admissionId(templatePastHistory.getAdmissionId())
        .pastHistoryId(templatePastHistory.getPastHistoryId())
        .pastHistory(templatePastHistory.getPastHistory())
        .opdLookupDetailNcId(templatePastHistory.getOpdLookupDetailNcId())
        .duration(templatePastHistory.getDuration())
        .durationUnitId(templatePastHistory.getDurationUnitId())
        .durationUnitName(templatePastHistory.getDurationUnitName())
        .createdDate(templatePastHistory.getCreatedDate())
        .lastModifiedDate(templatePastHistory.getLastModifiedDate())
        .build();
  }
}
