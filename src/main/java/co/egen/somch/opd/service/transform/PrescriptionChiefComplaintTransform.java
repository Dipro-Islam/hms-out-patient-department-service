package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.PrescriptionChiefComplaintDto;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionChiefComplaint;

import java.util.List;
import java.util.stream.Collectors;

public class PrescriptionChiefComplaintTransform {
  public static List<PrescriptionChiefComplaint> mapPrescriptionChiefComplaintList(Prescription prescription, PrescriptionDto prescriptionDto) {
    return prescriptionDto.getPrescriptionChiefComplaintDtoList().stream()
        .map(prescriptionChiefComplaintDto -> mapPrescriptionChiefComplaint(prescription, prescriptionChiefComplaintDto))
        .collect(Collectors.toList());
  }

  private static PrescriptionChiefComplaint mapPrescriptionChiefComplaint(Prescription prescription, PrescriptionChiefComplaintDto prescriptionChiefComplaintDto) {
    return PrescriptionChiefComplaint.builder()
        .prescription(prescription)
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .admissionId(prescriptionChiefComplaintDto.getAdmissionId())
        .chiefComplaintId(prescriptionChiefComplaintDto.getChiefComplaintId())
        .chiefComplaint(prescriptionChiefComplaintDto.getChiefComplaint())
        .duration(prescriptionChiefComplaintDto.getDuration())
        .durationUnitId(prescriptionChiefComplaintDto.getDurationUnitId())
        .durationUnitName(prescriptionChiefComplaintDto.getDurationUnitName())
        .build();
  }

  public static List<PrescriptionChiefComplaintDto> mapPrescriptionChiefComplaintDtoList(List<PrescriptionChiefComplaint> prescriptionChiefComplaintList, PrescriptionDto prescriptionDto) {
    return prescriptionChiefComplaintList.stream()
        .map(prescriptionChiefComplaint -> mapPrescriptionChiefComplaintDto(prescriptionDto, prescriptionChiefComplaint))
        .collect(Collectors.toList());
  }

  public static PrescriptionChiefComplaintDto mapPrescriptionChiefComplaintDto(PrescriptionDto prescriptionDto, PrescriptionChiefComplaint chiefComplaint) {
    PrescriptionChiefComplaintDto chiefComplaintDto = PrescriptionChiefComplaintDto.builder()
        .id(chiefComplaint.getId())
        .prescriptionId(prescriptionDto.getId())
        .prescriptionDto(prescriptionDto)
        .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
        .admissionId(chiefComplaint.getAdmissionId())
        .chiefComplaintId(chiefComplaint.getChiefComplaintId())
        .chiefComplaint(chiefComplaint.getChiefComplaint())
        .duration(chiefComplaint.getDuration())
        .durationUnitId(chiefComplaint.getDurationUnitId())
        .durationUnitName(chiefComplaint.getDurationUnitName())
        .createdDate(chiefComplaint.getCreatedDate())
        .lastModifiedDate(chiefComplaint.getLastModifiedDate())
        .build();
    return chiefComplaintDto;
  }
}
