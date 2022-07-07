package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;

public class PrescriptionTemplateTransform {
  public static PrescriptionTemplateDto mapPrescriptionTemplateDto(PrescriptionTemplate prescriptionTemplate) {
    return PrescriptionTemplateDto.builder()
        .id(prescriptionTemplate.getId())
        .prescriptionTemplateNcId(prescriptionTemplate.getPrescriptionTemplateNcId())
        .templateLink(prescriptionTemplate.getTemplateLink())
        .name(prescriptionTemplate.getName())
        .templateType(prescriptionTemplate.getTemplateType())
        .doctorId(prescriptionTemplate.getDoctorId())
        .departmentId(prescriptionTemplate.getDepartmentId())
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
        .prescriptionTemplateNcId(prescriptionTemplateDto.getPrescriptionTemplateNcId())
        .templateLink(prescriptionTemplateDto.getTemplateLink())
        .name(prescriptionTemplateDto.getName())
        .templateType(prescriptionTemplateDto.getTemplateType())
        .doctorId(prescriptionTemplateDto.getDoctorId())
        .departmentId(prescriptionTemplateDto.getDepartmentId())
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
    prescriptionTemplate.setTemplateType(prescriptionTemplateDto.getTemplateType());
    prescriptionTemplate.setDepartmentId(prescriptionTemplateDto.getDepartmentId());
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
