package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateChiefComplaintDto;
import co.egen.somch.common.dto.opd_service.PrescriptionTemplateDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplateChiefComplaint;

import java.util.List;
import java.util.stream.Collectors;

public class PrescriptionTemplateChiefComplaintTransform {
  public static List<PrescriptionTemplateChiefComplaint> mapPrescriptionTemplateChiefComplaintList(PrescriptionTemplate prescriptionTemplate, PrescriptionTemplateDto prescriptionDto) {
    return prescriptionDto.getPrescriptionTemplateChiefComplaintDtoList().stream()
        .map(prescriptionTemplateChiefComplaintDto -> mapPrescriptionTemplateChiefComplaint(prescriptionTemplate, prescriptionTemplateChiefComplaintDto))
        .collect(Collectors.toList());
  }

  private static PrescriptionTemplateChiefComplaint mapPrescriptionTemplateChiefComplaint(PrescriptionTemplate prescriptionTemplate, PrescriptionTemplateChiefComplaintDto prescriptionTemplateChiefComplaintDto) {
    return PrescriptionTemplateChiefComplaint.builder()
        .prescriptionTemplate(prescriptionTemplate)
        .admissionId(prescriptionTemplateChiefComplaintDto.getAdmissionId())
        .chiefComplaintId(prescriptionTemplateChiefComplaintDto.getChiefComplaintId())
        .chiefComplaint(prescriptionTemplateChiefComplaintDto.getChiefComplaint())
        .opdLookupDetailNcId(prescriptionTemplateChiefComplaintDto.getOpdLookupDetailNcId())
        .duration(prescriptionTemplateChiefComplaintDto.getDuration())
        .durationUnitId(prescriptionTemplateChiefComplaintDto.getDurationUnitId())
        .durationUnitName(prescriptionTemplateChiefComplaintDto.getDurationUnitName())
        .build();
  }

  public static List<PrescriptionTemplateChiefComplaintDto> mapPrescriptionTemplateChiefComplaintDtoList(List<PrescriptionTemplateChiefComplaint> prescriptionTemplateChiefComplaintList) {
    return prescriptionTemplateChiefComplaintList.stream()
        .map(prescriptionTemplateChiefComplaint -> mapPrescriptionTemplateChiefComplaintDto(prescriptionTemplateChiefComplaint))
        .collect(Collectors.toList());
  }

  public static PrescriptionTemplateChiefComplaintDto mapPrescriptionTemplateChiefComplaintDto(PrescriptionTemplateChiefComplaint chiefComplaint) {
    PrescriptionTemplateChiefComplaintDto chiefComplaintDto = PrescriptionTemplateChiefComplaintDto.builder()
        .id(chiefComplaint.getId())
        .prescriptionTemplateId(chiefComplaint.getPrescriptionTemplateId())
        .admissionId(chiefComplaint.getAdmissionId())
        .chiefComplaintId(chiefComplaint.getChiefComplaintId())
        .chiefComplaint(chiefComplaint.getChiefComplaint())
        .opdLookupDetailNcId(chiefComplaint.getOpdLookupDetailNcId())
        .duration(chiefComplaint.getDuration())
        .durationUnitId(chiefComplaint.getDurationUnitId())
        .durationUnitName(chiefComplaint.getDurationUnitName())
        .createdDate(chiefComplaint.getCreatedDate())
        .lastModifiedDate(chiefComplaint.getLastModifiedDate())
        .build();
    return chiefComplaintDto;
  }
}
