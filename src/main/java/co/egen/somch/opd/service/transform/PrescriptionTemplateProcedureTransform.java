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

  public static PrescriptionTemplateProcedure mapPrescriptionTemplateProcedure(PrescriptionTemplate prescriptionTemplate, PrescriptionTemplateProcedureDto procedureTemplateDto) {
    PrescriptionTemplateProcedure prescriptionTemplateProcedure = PrescriptionTemplateProcedure.builder()
        .prescriptionTemplate(prescriptionTemplate)
        .admissionId(procedureTemplateDto.getAdmissionId())
        .procedureId(procedureTemplateDto.getProcedureId())
        .procedureName(procedureTemplateDto.getProcedureName())
        .opdLookupDetailNcId(procedureTemplateDto.getOpdLookupDetailNcId())
        .build();
    if (Objects.nonNull(procedureTemplateDto.getEnabled()) && procedureTemplateDto.getEnabled() == false) {
      prescriptionTemplateProcedure.setEnabled(false);
    }
    return prescriptionTemplateProcedure;
  }

  public static List<PrescriptionTemplateProcedureDto> mapPrescriptionTemplateProcedureDtoList(List<PrescriptionTemplateProcedure> prescriptionTemplateProcedureList) {
    return prescriptionTemplateProcedureList.stream()
        .map(prescriptionTemplateProcedure -> mapPrescriptionTemplateProcedureDto(prescriptionTemplateProcedure))
        .collect(Collectors.toList());
  }

  public static PrescriptionTemplateProcedureDto mapPrescriptionTemplateProcedureDto(PrescriptionTemplateProcedure procedureTemplate) {
    return PrescriptionTemplateProcedureDto.builder()
        .id(procedureTemplate.getId())
        .prescriptionTemplateId(procedureTemplate.getPrescriptionTemplateId())
        .admissionId(procedureTemplate.getAdmissionId())
        .procedureId(procedureTemplate.getProcedureId())
        .procedureName(procedureTemplate.getProcedureName())
        .opdLookupDetailNcId(procedureTemplate.getOpdLookupDetailNcId())
        .createdDate(procedureTemplate.getCreatedDate())
        .lastModifiedDate(procedureTemplate.getLastModifiedDate())
        .build();
  }
}
