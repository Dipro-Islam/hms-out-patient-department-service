package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;

public class PrescriptionTemplateTransform {
  public static PrescriptionTemplateDto mapPrescriptionTemplateDto(PrescriptionTemplate prescriptionTemplate) {
    return PrescriptionTemplateDto.builder()
        .id(prescriptionTemplate.getId())
        .templateLink(prescriptionTemplate.getTemplateLink())
        .name(prescriptionTemplate.getName())
        .templateTypeKey(prescriptionTemplate.getTemplateTypeKey())
        .templateTypeValue(prescriptionTemplate.getTemplateTypeValue())
        .doctorId(prescriptionTemplate.getDoctorId())
        .doctorName(prescriptionTemplate.getDoctorName())
        .departmentId(prescriptionTemplate.getDepartmentId())
        .departmentName(prescriptionTemplate.getDepartmentName())
        .disposalId(prescriptionTemplate.getDisposalId())
        .disposalName(prescriptionTemplate.getDisposalName())
        .disposalDuration(prescriptionTemplate.getDisposalDuration())
        .disposalDurationUnitId(prescriptionTemplate.getDisposalDurationUnitId())
        .disposalDurationUnitName(prescriptionTemplate.getDisposalDurationUnitName())
        .note(prescriptionTemplate.getNote())
        .doctorRoomLogId(prescriptionTemplate.getDoctorRoomLogId())
        .ipdIndicator(prescriptionTemplate.getIpdIndicator())
        .dentalTreatment(prescriptionTemplate.getDentalTreatment())
        .dischargeIndicator(prescriptionTemplate.getDischargeIndicator())
        .otNoteIndicator(prescriptionTemplate.getOtNoteIndicator())
        .dischargeNote(prescriptionTemplate.getDischargeNote())
        .preOtNote(prescriptionTemplate.getPreOtNote())
        .postOtNote(prescriptionTemplate.getPostOtNote())
        .globalIndicator(prescriptionTemplate.getGlobalIndicator())
        .createdDate(prescriptionTemplate.getCreatedDate())
        .lastModifiedDate(prescriptionTemplate.getLastModifiedDate())
        .build();
  }

  public static PrescriptionTemplate mapPrescriptionTemplate(PrescriptionTemplateDto prescriptionTemplateDto) {
    return PrescriptionTemplate.builder()
        .id(prescriptionTemplateDto.getId())
        .templateLink(prescriptionTemplateDto.getTemplateLink())
        .name(prescriptionTemplateDto.getName())
        .templateTypeKey(prescriptionTemplateDto.getTemplateTypeKey())
        .templateTypeValue(prescriptionTemplateDto.getTemplateTypeValue())
        .doctorId(prescriptionTemplateDto.getDoctorId())
        .doctorName(prescriptionTemplateDto.getDoctorName())
        .departmentId(prescriptionTemplateDto.getDepartmentId())
        .departmentName(prescriptionTemplateDto.getDepartmentName())
        .disposalId(prescriptionTemplateDto.getDisposalId())
        .disposalName(prescriptionTemplateDto.getDisposalName())
        .disposalDuration(prescriptionTemplateDto.getDisposalDuration())
        .disposalDurationUnitId(prescriptionTemplateDto.getDisposalDurationUnitId())
        .disposalDurationUnitName(prescriptionTemplateDto.getDisposalDurationUnitName())
        .note(prescriptionTemplateDto.getNote())
        .doctorRoomLogId(prescriptionTemplateDto.getDoctorRoomLogId())
        .ipdIndicator(prescriptionTemplateDto.getIpdIndicator())
        .dentalTreatment(prescriptionTemplateDto.getDentalTreatment())
        .dischargeIndicator(prescriptionTemplateDto.getDischargeIndicator())
        .otNoteIndicator(prescriptionTemplateDto.getOtNoteIndicator())
        .dischargeNote(prescriptionTemplateDto.getDischargeNote())
        .preOtNote(prescriptionTemplateDto.getPreOtNote())
        .postOtNote(prescriptionTemplateDto.getPostOtNote())
        .globalIndicator(prescriptionTemplateDto.getGlobalIndicator())
        .build();
  }

  public static void mapPrescriptionTemplate(PrescriptionTemplate prescriptionTemplate, PrescriptionTemplateDto prescriptionTemplateDto) {
    prescriptionTemplate.setTemplateLink(prescriptionTemplateDto.getTemplateLink());
    prescriptionTemplate.setName(prescriptionTemplateDto.getName());
    prescriptionTemplate.setTemplateTypeKey(prescriptionTemplateDto.getTemplateTypeKey());
    prescriptionTemplate.setTemplateTypeValue(prescriptionTemplateDto.getTemplateTypeValue());
    prescriptionTemplate.setDoctorName(prescriptionTemplateDto.getDoctorName());
    prescriptionTemplate.setDepartmentId(prescriptionTemplateDto.getDepartmentId());
    prescriptionTemplate.setDepartmentName(prescriptionTemplateDto.getDepartmentName());
    prescriptionTemplate.setDisposalId(prescriptionTemplateDto.getDisposalId());
    prescriptionTemplate.setDisposalName(prescriptionTemplateDto.getDisposalName());
    prescriptionTemplate.setDisposalDuration(prescriptionTemplateDto.getDisposalDuration());
    prescriptionTemplate.setDisposalDurationUnitId(prescriptionTemplateDto.getDisposalDurationUnitId());
    prescriptionTemplate.setDisposalDurationUnitName(prescriptionTemplateDto.getDisposalDurationUnitName());
    prescriptionTemplate.setNote(prescriptionTemplateDto.getNote());
    prescriptionTemplate.setDoctorRoomLogId(prescriptionTemplateDto.getDoctorRoomLogId());
    prescriptionTemplate.setIpdIndicator(prescriptionTemplateDto.getIpdIndicator());
    prescriptionTemplate.setDentalTreatment(prescriptionTemplateDto.getDentalTreatment());
    prescriptionTemplate.setDischargeIndicator(prescriptionTemplateDto.getDischargeIndicator());
    prescriptionTemplate.setOtNoteIndicator(prescriptionTemplateDto.getOtNoteIndicator());
    prescriptionTemplate.setDischargeNote(prescriptionTemplateDto.getDischargeNote());
    prescriptionTemplate.setPreOtNote(prescriptionTemplateDto.getPreOtNote());
    prescriptionTemplate.setPostOtNote(prescriptionTemplateDto.getPostOtNote());
    prescriptionTemplate.setGlobalIndicator(prescriptionTemplateDto.getGlobalIndicator());
  }
}
