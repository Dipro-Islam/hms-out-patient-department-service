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
            .id(prescriptionTemplateChiefComplaintDto.getId())
            .prescriptionTemplate(prescriptionTemplate)
            .prescriptionTemplateId(prescriptionTemplateChiefComplaintDto.getPrescriptionTemplateId())
            .userInput(prescriptionTemplateChiefComplaintDto.getUserInput())
            .opdLookupDetailId(prescriptionTemplateChiefComplaintDto.getOpdLookupDetailId())
            .opdLookupDetailName(prescriptionTemplateChiefComplaintDto.getOpdLookupDetailName())
            .opdLookupDetailNcId(prescriptionTemplateChiefComplaintDto.getOpdLookupDetailNcId())
            .duration(prescriptionTemplateChiefComplaintDto.getDuration())
            .durationUnitId(prescriptionTemplateChiefComplaintDto.getDurationUnitId())
            .durationUnitName(prescriptionTemplateChiefComplaintDto.getDurationUnitName())
            .build();
    prescriptionTemplateChiefComplaint.setEnabled(prescriptionTemplateChiefComplaintDto.getEnabled());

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
    PrescriptionTemplateChiefComplaintDto prescriptionTemplateChiefComplaintDto = PrescriptionTemplateChiefComplaintDto.builder()
            .id(prescriptionTemplateChiefComplaint.getId())
           // .prescriptionTemplate(prescriptionTemplate)
            .prescriptionTemplateId(prescriptionTemplateChiefComplaint.getPrescriptionTemplateId())
            .userInput(prescriptionTemplateChiefComplaint.getUserInput())
            .opdLookupDetailId(prescriptionTemplateChiefComplaint.getOpdLookupDetailId())
            .opdLookupDetailName(prescriptionTemplateChiefComplaint.getOpdLookupDetailName())
            .opdLookupDetailNcId(prescriptionTemplateChiefComplaint.getOpdLookupDetailNcId())
            .duration(prescriptionTemplateChiefComplaint.getDuration())
            .durationUnitId(prescriptionTemplateChiefComplaint.getDurationUnitId())
            .durationUnitName(prescriptionTemplateChiefComplaint.getDurationUnitName())
            .enabled(prescriptionTemplateChiefComplaint.getEnabled())
            .build();
    return prescriptionTemplateChiefComplaintDto;
  }
}
