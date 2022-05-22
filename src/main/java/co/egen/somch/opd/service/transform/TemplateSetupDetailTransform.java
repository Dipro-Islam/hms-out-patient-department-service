package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.TemplateSetupDetailDto;
import co.egen.somch.opd.dto.TemplateSetupDto;
import co.egen.somch.opd.entity.TemplateSetupDetail;

import java.util.Objects;

public class TemplateSetupDetailTransform {
  public static TemplateSetupDetailDto prepareTemplateSetupDetailDto(TemplateSetupDetail templateSetupDetail, TemplateSetupDetailDto.TemplateSetupDetailDtoBuilder builderDto) {
    return builderDto
        .id(templateSetupDetail.getId())
        .duration(templateSetupDetail.getDuration())
        .followUpDate(templateSetupDetail.getFollowUpDate())
        .headId(templateSetupDetail.getHeadId())
        .inReportSerial(templateSetupDetail.getInReportSerial())
        .prescriptionData(templateSetupDetail.getPrescriptionData())
        .prescriptionDataType(templateSetupDetail.getPrescriptionDataType())
        .templateSetupDto(Objects.nonNull(templateSetupDetail.getTemplateSetup()) ?
            TemplateSetupTransform.prepareTemplateSetupDto(templateSetupDetail.getTemplateSetup(), TemplateSetupDto.builder()) : null)
        .templateSetupId(templateSetupDetail.getTemplateSetupId())
        .finding(templateSetupDetail.getFinding())
        .quantity(templateSetupDetail.getQuantity())
        .createdDate(templateSetupDetail.getCreatedDate())
        .lastModifiedDate(templateSetupDetail.getLastModifiedDate())
        .build();
  }

  public static TemplateSetupDetail prepareTemplateSetupDetail(TemplateSetupDetail.TemplateSetupDetailBuilder builder, TemplateSetupDetailDto templateSetupDetailDto) {
    return builder
        .id(templateSetupDetailDto.getId())
        .duration(templateSetupDetailDto.getDuration())
        .followUpDate(templateSetupDetailDto.getFollowUpDate())
        .headId(templateSetupDetailDto.getHeadId())
        .inReportSerial(templateSetupDetailDto.getInReportSerial())
        .prescriptionData(templateSetupDetailDto.getPrescriptionData())
        .prescriptionDataType(templateSetupDetailDto.getPrescriptionDataType())
        .templateSetupId(templateSetupDetailDto.getTemplateSetupId())
        .finding(templateSetupDetailDto.getFinding())
        .quantity(templateSetupDetailDto.getQuantity())
        .build();
  }
}
