package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionChiefComplaintDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionChiefComplaint;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PrescriptionChiefComplaintTransform {
  public static List<PrescriptionChiefComplaint> mapPrescriptionChiefComplaintList(Prescription prescription, List<PrescriptionChiefComplaintDto> prescriptionChiefComplaintDtoList) {
    return prescriptionChiefComplaintDtoList.stream()
        .map(prescriptionChiefComplaintDto -> mapPrescriptionChiefComplaint(prescription, prescriptionChiefComplaintDto))
        .collect(Collectors.toList());
  }

  public static PrescriptionChiefComplaint mapPrescriptionChiefComplaint(Prescription prescription, PrescriptionChiefComplaintDto prescriptionChiefComplaintDto) {
    PrescriptionChiefComplaint prescriptionChiefComplaint = PrescriptionChiefComplaint.builder()
        .id(prescriptionChiefComplaintDto.getId())
        .prescriptionId(prescription.getId())
        .prescription(prescription)
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .admissionId(prescriptionChiefComplaintDto.getAdmissionId())
        .chiefComplaintId(prescriptionChiefComplaintDto.getChiefComplaintId())
        .chiefComplaint(prescriptionChiefComplaintDto.getChiefComplaint())
        .opdLookupDetailNcId(prescriptionChiefComplaintDto.getOpdLookupDetailNcId())
        .duration(prescriptionChiefComplaintDto.getDuration())
        .durationUnitId(prescriptionChiefComplaintDto.getDurationUnitId())
        .durationUnitName(prescriptionChiefComplaintDto.getDurationUnitName())
        .build();

    if (Objects.nonNull(prescriptionChiefComplaintDto.getEnabled()) && prescriptionChiefComplaintDto.getEnabled() == false) {
      prescriptionChiefComplaint.setEnabled(false);
    }
    return prescriptionChiefComplaint;
  }

  public static List<PrescriptionChiefComplaintDto> mapPrescriptionChiefComplaintDtoList(List<PrescriptionChiefComplaint> prescriptionChiefComplaintList) {
    return prescriptionChiefComplaintList.stream()
        .map(prescriptionChiefComplaint -> mapPrescriptionChiefComplaintDto(prescriptionChiefComplaint))
        .collect(Collectors.toList());
  }

  public static PrescriptionChiefComplaintDto mapPrescriptionChiefComplaintDto(PrescriptionChiefComplaint chiefComplaint) {
    PrescriptionChiefComplaintDto chiefComplaintDto = PrescriptionChiefComplaintDto.builder()
        .id(chiefComplaint.getId())
        .prescriptionId(chiefComplaint.getPrescriptionId())
//        .prescriptionDto(prescriptionDto)
        .prescriptionNcId(chiefComplaint.getPrescriptionNcId())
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
