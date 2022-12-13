package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;

public class PrescriptionTemplateTransform {

  public static PrescriptionTemplateDto mapPrescriptionTemplateDto(PrescriptionTemplate prescriptionTemplate) {
    return PrescriptionTemplateDto.builder()
        .id(prescriptionTemplate.getId())
        .name(prescriptionTemplate.getName())
        .departmentId(prescriptionTemplate.getDepartmentId())
        .departmentName(prescriptionTemplate.getDepartmentName())
        .disposalId(prescriptionTemplate.getDisposalId())
        .disposalName(prescriptionTemplate.getDisposalName())
        .disposalDuration(prescriptionTemplate.getDisposalDuration())
        .disposalDurationUnitId(prescriptionTemplate.getDisposalDurationUnitId())
        .disposalDurationUnitName(prescriptionTemplate.getDisposalDurationUnitName())
        .note(prescriptionTemplate.getNote())
        .createdDate(prescriptionTemplate.getCreatedDate())
        .lastModifiedDate(prescriptionTemplate.getLastModifiedDate())
        .build();
  }

  public static PrescriptionTemplate mapPrescriptionTemplate(PrescriptionTemplateDto prescriptionTemplateDto) {
    return PrescriptionTemplate.builder()
        .id(prescriptionTemplateDto.getId())

        .name(prescriptionTemplateDto.getName())


        .departmentId(prescriptionTemplateDto.getDepartmentId())
        .departmentName(prescriptionTemplateDto.getDepartmentName())
        .disposalId(prescriptionTemplateDto.getDisposalId())
        .disposalName(prescriptionTemplateDto.getDisposalName())
        .disposalDuration(prescriptionTemplateDto.getDisposalDuration())
        .disposalDurationUnitId(prescriptionTemplateDto.getDisposalDurationUnitId())
        .disposalDurationUnitName(prescriptionTemplateDto.getDisposalDurationUnitName())
        .note(prescriptionTemplateDto.getNote())
        .build();
  }

  public static void mapPrescriptionTemplate(PrescriptionTemplate prescriptionTemplate, PrescriptionTemplateDto prescriptionTemplateDto) {
    prescriptionTemplate.setName(prescriptionTemplateDto.getName());
    prescriptionTemplate.setDepartmentId(prescriptionTemplateDto.getDepartmentId());
    prescriptionTemplate.setDepartmentName(prescriptionTemplateDto.getDepartmentName());
    prescriptionTemplate.setDisposalId(prescriptionTemplateDto.getDisposalId());
    prescriptionTemplate.setDisposalName(prescriptionTemplateDto.getDisposalName());
    prescriptionTemplate.setDisposalDuration(prescriptionTemplateDto.getDisposalDuration());
    prescriptionTemplate.setDisposalDurationUnitId(prescriptionTemplateDto.getDisposalDurationUnitId());
    prescriptionTemplate.setDisposalDurationUnitName(prescriptionTemplateDto.getDisposalDurationUnitName());
    prescriptionTemplate.setNote(prescriptionTemplateDto.getNote());
  }
}
