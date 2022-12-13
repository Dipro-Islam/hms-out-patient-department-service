package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateChiefComplaintDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplateChiefComplaint;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PrescriptionTemplateChiefComplaintTransform {

  public static List<PrescriptionTemplateChiefComplaint> mapPrescriptionTemplateChiefComplaintList(
    PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateChiefComplaintDto> prescriptionTemplateChiefComplaintDtoList) {
    return prescriptionTemplateChiefComplaintDtoList.stream()
        .map(prescriptionTemplateChiefComplaintDto -> mapPrescriptionTemplateChiefComplaint(prescriptionTemplate, prescriptionTemplateChiefComplaintDto))
        .collect(Collectors.toList());
  }

  public static PrescriptionTemplateChiefComplaint mapPrescriptionTemplateChiefComplaint(
    PrescriptionTemplate prescriptionTemplate, PrescriptionTemplateChiefComplaintDto prescriptionTemplateChiefComplaintDto) {
    PrescriptionTemplateChiefComplaint prescriptionTemplateChiefComplaint = PrescriptionTemplateChiefComplaint.builder()
        .prescriptionTemplate(prescriptionTemplate)
        .admissionId(prescriptionTemplateChiefComplaintDto.getAdmissionId())
        .chiefComplaintId(prescriptionTemplateChiefComplaintDto.getChiefComplaintId())
        .chiefComplaint(prescriptionTemplateChiefComplaintDto.getChiefComplaint())
        .opdLookupDetailNcId(prescriptionTemplateChiefComplaintDto.getOpdLookupDetailNcId())
        .duration(prescriptionTemplateChiefComplaintDto.getDuration())
        .durationUnitId(prescriptionTemplateChiefComplaintDto.getDurationUnitId())
        .durationUnitName(prescriptionTemplateChiefComplaintDto.getDurationUnitName())
        .build();
    if (Objects.nonNull(prescriptionTemplateChiefComplaintDto.getEnabled()) && prescriptionTemplateChiefComplaintDto.getEnabled() == false) {
      prescriptionTemplateChiefComplaint.setEnabled(false);
    }
    return prescriptionTemplateChiefComplaint;
  }

  public static List<PrescriptionTemplateChiefComplaintDto> mapPrescriptionTemplateChiefComplaintDtoList(
    List<PrescriptionTemplateChiefComplaint> prescriptionTemplateChiefComplaintList) {
    return prescriptionTemplateChiefComplaintList.stream()
        .map(prescriptionTemplateChiefComplaint -> mapPrescriptionTemplateChiefComplaintDto(prescriptionTemplateChiefComplaint))
        .collect(Collectors.toList());
  }

  public static PrescriptionTemplateChiefComplaintDto mapPrescriptionTemplateChiefComplaintDto(
    PrescriptionTemplateChiefComplaint prescriptionTemplateChiefComplaint) {
    PrescriptionTemplateChiefComplaintDto chiefComplaintDto = PrescriptionTemplateChiefComplaintDto.builder()
        .id(prescriptionTemplateChiefComplaint.getId())
        .prescriptionTemplateId(prescriptionTemplateChiefComplaint.getPrescriptionTemplateId())
        .prescriptionTemplateChiefComplaintId(prescriptionTemplateChiefComplaint.getChiefComplaintId())
        .prescriptionTemplateChiefComplaint(prescriptionTemplateChiefComplaint.getChiefComplaint())
        .opdLookupDetailNcId(prescriptionTemplateChiefComplaint.getOpdLookupDetailNcId())
        .duration(prescriptionTemplateChiefComplaint.getDuration())
        .durationUnitId(prescriptionTemplateChiefComplaint.getDurationUnitId())
        .durationUnitName(prescriptionTemplateChiefComplaint.getDurationUnitName())
        .createdDate(prescriptionTemplateChiefComplaint.getCreatedDate())
        .lastModifiedDate(prescriptionTemplateChiefComplaint.getLastModifiedDate())
        .build();
    return chiefComplaintDto;
  }
}
