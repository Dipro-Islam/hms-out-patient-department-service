package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.TemplateSetupDto;
import co.egen.somch.opd.entity.TemplateSetup;

public class TemplateSetupTransform {
  public static TemplateSetupDto prepareTemplateSetupDto(TemplateSetup templateSetup, TemplateSetupDto.TemplateSetupDtoBuilder builderDto) {
    return builderDto
        .id(templateSetup.getId())
        .templateLink(templateSetup.getTemplateLink())
        .name(templateSetup.getName())
        .templateType(templateSetup.getTemplateType())
        .departmentId(templateSetup.getDepartmentId())
        .doctorRoomLogId(templateSetup.getDoctorRoomLogId())
        .ipdIndicator(templateSetup.getIpdIndicator())
        .dentalTreatment(templateSetup.getDentalTreatment())
        .dischargeIndicator(templateSetup.getDischargeIndicator())
        .otNoteIndicator(templateSetup.getOtNoteIndicator())
        .dischargeNote(templateSetup.getDischargeNote())
        .preOtNote(templateSetup.getPreOtNote())
        .postOtNote(templateSetup.getPostOtNote())
        .globalIndicator(templateSetup.getGlobalIndicator())
        .createdDate(templateSetup.getCreatedDate())
        .lastModifiedDate(templateSetup.getLastModifiedDate())
        .build();
  }

  public static TemplateSetup prepareTemplateSetup(TemplateSetup.TemplateSetupBuilder builder, TemplateSetupDto templateSetupDto) {
    return builder
        .id(templateSetupDto.getId())
        .templateLink(templateSetupDto.getTemplateLink())
        .name(templateSetupDto.getName())
        .templateType(templateSetupDto.getTemplateType())
        .departmentId(templateSetupDto.getDepartmentId())
        .doctorRoomLogId(templateSetupDto.getDoctorRoomLogId())
        .ipdIndicator(templateSetupDto.getIpdIndicator())
        .dentalTreatment(templateSetupDto.getDentalTreatment())
        .dischargeIndicator(templateSetupDto.getDischargeIndicator())
        .otNoteIndicator(templateSetupDto.getOtNoteIndicator())
        .dischargeNote(templateSetupDto.getDischargeNote())
        .preOtNote(templateSetupDto.getPreOtNote())
        .postOtNote(templateSetupDto.getPostOtNote())
        .globalIndicator(templateSetupDto.getGlobalIndicator())
        .build();
  }

  public static void prepareTemplateSetup(TemplateSetup templateSetup, TemplateSetupDto templateSetupDto) {
    templateSetup.setTemplateLink(templateSetupDto.getTemplateLink());
    templateSetup.setName(templateSetupDto.getName());
    templateSetup.setTemplateType(templateSetupDto.getTemplateType());
    templateSetup.setDepartmentId(templateSetupDto.getDepartmentId());
    templateSetup.setDoctorRoomLogId(templateSetupDto.getDoctorRoomLogId());
    templateSetup.setIpdIndicator(templateSetupDto.getIpdIndicator());
    templateSetup.setDentalTreatment(templateSetupDto.getDentalTreatment());
    templateSetup.setDischargeIndicator(templateSetupDto.getDischargeIndicator());
    templateSetup.setOtNoteIndicator(templateSetupDto.getOtNoteIndicator());
    templateSetup.setDischargeNote(templateSetupDto.getDischargeNote());
    templateSetup.setPreOtNote(templateSetupDto.getPreOtNote());
    templateSetup.setPostOtNote(templateSetupDto.getPostOtNote());
    templateSetup.setGlobalIndicator(templateSetupDto.getGlobalIndicator());
  }
}
