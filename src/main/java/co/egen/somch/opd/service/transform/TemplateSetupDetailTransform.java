package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.TemplateSetupDetailDto;
import co.egen.somch.opd.entity.TemplateSetupDetail;

import java.util.Objects;

import static co.egen.somch.opd.service.transform.PrescriptionTemplateTransform.mapPrescriptionTemplateDto;

public class TemplateSetupDetailTransform {
  public static TemplateSetupDetailDto mapTemplateSetupDetailDto(TemplateSetupDetail templateSetupDetail) {
    return TemplateSetupDetailDto.builder()
        .id(templateSetupDetail.getId())
        .duration(templateSetupDetail.getDuration())
        .followUpDate(templateSetupDetail.getFollowUpDate())
        .headId(templateSetupDetail.getHeadId())
        .inReportSerial(templateSetupDetail.getInReportSerial())
        .prescriptionData(templateSetupDetail.getPrescriptionData())
        .prescriptionDataType(templateSetupDetail.getPrescriptionDataType())
        .prescriptionTemplateDto(Objects.nonNull(templateSetupDetail.getPrescriptionTemplate()) ?
            mapPrescriptionTemplateDto(templateSetupDetail.getPrescriptionTemplate()) : null)
        .templateSetupId(templateSetupDetail.getPrescriptionTemplateSetupId())
        .finding(templateSetupDetail.getFinding())
        .quantity(templateSetupDetail.getQuantity())
        .createdDate(templateSetupDetail.getCreatedDate())
        .lastModifiedDate(templateSetupDetail.getLastModifiedDate())
        .build();
  }

  public static TemplateSetupDetail mapTemplateSetupDetail(TemplateSetupDetailDto templateSetupDetailDto) {
    return TemplateSetupDetail.builder()
        .id(templateSetupDetailDto.getId())
        .duration(templateSetupDetailDto.getDuration())
        .followUpDate(templateSetupDetailDto.getFollowUpDate())
        .headId(templateSetupDetailDto.getHeadId())
        .inReportSerial(templateSetupDetailDto.getInReportSerial())
        .prescriptionData(templateSetupDetailDto.getPrescriptionData())
        .prescriptionDataType(templateSetupDetailDto.getPrescriptionDataType())
        .prescriptionTemplateSetupId(templateSetupDetailDto.getTemplateSetupId())
        .finding(templateSetupDetailDto.getFinding())
        .quantity(templateSetupDetailDto.getQuantity())
        .build();
  }

  public static void mapTemplateSetupDetail(TemplateSetupDetail templateSetupDetail, TemplateSetupDetailDto templateSetupDetailDto) {
    templateSetupDetail.setDuration(templateSetupDetailDto.getDuration());
    templateSetupDetail.setFollowUpDate(templateSetupDetailDto.getFollowUpDate());
    templateSetupDetail.setHeadId(templateSetupDetailDto.getHeadId());
    templateSetupDetail.setInReportSerial(templateSetupDetailDto.getInReportSerial());
    templateSetupDetail.setPrescriptionData(templateSetupDetailDto.getPrescriptionData());
    templateSetupDetail.setPrescriptionDataType(templateSetupDetailDto.getPrescriptionDataType());
    templateSetupDetail.setPrescriptionTemplateSetupId(templateSetupDetailDto.getTemplateSetupId());
    templateSetupDetail.setFinding(templateSetupDetailDto.getFinding());
    templateSetupDetail.setQuantity(templateSetupDetailDto.getQuantity());
  }
}
