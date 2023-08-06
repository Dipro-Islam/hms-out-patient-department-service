package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateProcedureDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplateProcedure;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PrescriptionTemplateProcedureTransform {
  public static List<PrescriptionTemplateProcedure> mapPrescriptionTemplateProcedureList(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateProcedureDto> prescriptionTemplateProcedureDtoList) {

    return prescriptionTemplateProcedureDtoList.stream()
      .map(procedureTemplateDto -> mapPrescriptionTemplateProcedure(prescriptionTemplate, procedureTemplateDto))
      .collect(Collectors.toList());
  }

  public static PrescriptionTemplateProcedure mapPrescriptionTemplateProcedure(
    PrescriptionTemplate prescriptionTemplate, PrescriptionTemplateProcedureDto procedureTemplateDto) {
    PrescriptionTemplateProcedure prescriptionTemplateProcedure = PrescriptionTemplateProcedure.builder()
      .id(procedureTemplateDto.getId())
      .prescriptionTemplate(prescriptionTemplate)
      .prescriptionTemplateId(procedureTemplateDto.getPrescriptionTemplateId())
      .userInput(procedureTemplateDto.getUserInput())
      .opdLookupDetailId(procedureTemplateDto.getOpdLookupDetailId())
      .opdLookupDetailName(procedureTemplateDto.getOpdLookupDetailName())
      .opdLookupDetailNcId(procedureTemplateDto.getOpdLookupDetailNcId())
      .opdLookupEnumKey(procedureTemplateDto.getOpdLookupEnumKey())
      .opdLookupEnumValue(procedureTemplateDto.getOpdLookupEnumValue())
      .build();
    prescriptionTemplateProcedure.setEnabled(procedureTemplateDto.getEnabled());

    return prescriptionTemplateProcedure;
  }

  public static List<PrescriptionTemplateProcedureDto> mapPrescriptionTemplateProcedureDtoList(List<PrescriptionTemplateProcedure> prescriptionTemplateProcedureList) {
    return prescriptionTemplateProcedureList.stream()
      .map(prescriptionTemplateProcedure -> mapPrescriptionTemplateProcedureDto(prescriptionTemplateProcedure))
      .collect(Collectors.toList());
  }

  public static PrescriptionTemplateProcedureDto mapPrescriptionTemplateProcedureDto(PrescriptionTemplateProcedure prescriptionTemplateProcedure) {
    return PrescriptionTemplateProcedureDto.builder()
      .id(prescriptionTemplateProcedure.getId())
      // .prescriptionTemplate(prescriptionTemplate)
      .prescriptionTemplateId(prescriptionTemplateProcedure.getPrescriptionTemplateId())
      .userInput(prescriptionTemplateProcedure.getUserInput())
      .opdLookupDetailId(prescriptionTemplateProcedure.getOpdLookupDetailId())
      .opdLookupDetailName(prescriptionTemplateProcedure.getOpdLookupDetailName())
      .opdLookupDetailNcId(prescriptionTemplateProcedure.getOpdLookupDetailNcId())
      .opdLookupEnumKey(prescriptionTemplateProcedure.getOpdLookupEnumKey())
      .opdLookupEnumValue(prescriptionTemplateProcedure.getOpdLookupEnumValue())
      .enabled(prescriptionTemplateProcedure.getEnabled())
      .build();
  }
}
