package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.TemplateSetupDetailDto;
import co.egen.somch.opd.dto.TemplateSetupDto;
import co.egen.somch.opd.entity.TemplateSetupDetail;

import java.util.Objects;

import static co.egen.somch.opd.service.transform.TemplateSetupTransform.prepareTemplateSetupDto;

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
            prepareTemplateSetupDto(templateSetupDetail.getTemplateSetup(), TemplateSetupDto.builder()) : null)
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

  public static void prepareTemplateSetupDetail(TemplateSetupDetail templateSetupDetail, TemplateSetupDetailDto templateSetupDetailDto) {
    templateSetupDetail.setDuration(templateSetupDetailDto.getDuration());
    templateSetupDetail.setFollowUpDate(templateSetupDetailDto.getFollowUpDate());
    templateSetupDetail.setHeadId(templateSetupDetailDto.getHeadId());
    templateSetupDetail.setInReportSerial(templateSetupDetailDto.getInReportSerial());
    templateSetupDetail.setPrescriptionData(templateSetupDetailDto.getPrescriptionData());
    templateSetupDetail.setPrescriptionDataType(templateSetupDetailDto.getPrescriptionDataType());
    templateSetupDetail.setTemplateSetupId(templateSetupDetailDto.getTemplateSetupId());
    templateSetupDetail.setFinding(templateSetupDetailDto.getFinding());
    templateSetupDetail.setQuantity(templateSetupDetailDto.getQuantity());
  }
}
