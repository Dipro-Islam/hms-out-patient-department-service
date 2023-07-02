package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionChiefComplaintDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionChiefComplaint;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PrescriptionChiefComplaintTransform {
  public static List<PrescriptionChiefComplaint> mapPrescriptionChiefComplaintList(
    Prescription prescription, List<PrescriptionChiefComplaintDto> prescriptionChiefComplaintDtoList) {
    return prescriptionChiefComplaintDtoList.stream()
      .map(prescriptionChiefComplaintDto -> mapPrescriptionChiefComplaint(prescription, prescriptionChiefComplaintDto))
      .collect(Collectors.toList());
  }

  public static PrescriptionChiefComplaint mapPrescriptionChiefComplaint(
    Prescription prescription, PrescriptionChiefComplaintDto prescriptionChiefComplaintDto) {
    PrescriptionChiefComplaint prescriptionChiefComplaint = PrescriptionChiefComplaint.builder()
      .id(prescriptionChiefComplaintDto.getId())
      .patientId(prescription.getPatientId())
      .patientRegId(prescription.getPatientRegId())
      .admissionId(prescription.getAdmissionId())
      .admissionNcId(prescription.getAdmissionNcId())
      .userInput(prescriptionChiefComplaintDto.getUserInput())
      .opdLookupDetailId(prescriptionChiefComplaintDto.getOpdLookupDetailId())
      .opdLookupDetailName(prescriptionChiefComplaintDto.getOpdLookupDetailName())
      .opdLookupDetailNcId(prescriptionChiefComplaintDto.getOpdLookupDetailNcId())
      .prescriptionId(prescription.getId())
      .prescription(prescription)
      .prescriptionNcId(prescription.getPrescriptionNcId())
      .admissionId(prescription.getAdmissionId())
      .opdLookupDetailNcId(prescriptionChiefComplaintDto.getOpdLookupDetailNcId())
      .duration(prescriptionChiefComplaintDto.getDuration())
      .durationUnitId(prescriptionChiefComplaintDto.getDurationUnitId())
      .durationUnitName(prescriptionChiefComplaintDto.getDurationUnitName())
      .build();
    prescriptionChiefComplaint.setEnabled(prescriptionChiefComplaintDto.getEnabled());

    return prescriptionChiefComplaint;
  }

  public static List<PrescriptionChiefComplaintDto> mapPrescriptionChiefComplaintDtoList(Prescription prescription,
                                                                                         List<PrescriptionChiefComplaint> prescriptionChiefComplaintList) {
    return prescriptionChiefComplaintList.stream()
      .map(prescriptionChiefComplaint -> mapPrescriptionChiefComplaintDto(prescription, prescriptionChiefComplaint))
      .collect(Collectors.toList());
  }

  public static PrescriptionChiefComplaintDto mapPrescriptionChiefComplaintDto(Prescription prescription,
                                                                               PrescriptionChiefComplaint prescriptionChiefComplaint) {
    PrescriptionChiefComplaintDto chiefComplaintDto = PrescriptionChiefComplaintDto.builder()
      .id(prescriptionChiefComplaint.getId())
      .patientId(prescription.getPatientId())
      .patientRegId(prescription.getPatientRegId())
      .admissionId(prescription.getAdmissionId())
      .admissionNcId(prescription.getAdmissionNcId())
      .userInput(prescriptionChiefComplaint.getUserInput())
      .opdLookupDetailId(prescriptionChiefComplaint.getOpdLookupDetailId())
      .opdLookupDetailName(prescriptionChiefComplaint.getOpdLookupDetailName())
      .opdLookupDetailNcId(prescriptionChiefComplaint.getOpdLookupDetailNcId())
      .prescriptionId(prescriptionChiefComplaint.getPrescriptionId())
      .prescriptionNcId(prescriptionChiefComplaint.getPrescriptionNcId())
      .admissionId(prescriptionChiefComplaint.getAdmissionId())
      .opdLookupDetailNcId(prescriptionChiefComplaint.getOpdLookupDetailNcId())
      .duration(prescriptionChiefComplaint.getDuration())
      .durationUnitId(prescriptionChiefComplaint.getDurationUnitId())
      .durationUnitName(prescriptionChiefComplaint.getDurationUnitName())
      .createdDate(prescriptionChiefComplaint.getCreatedDate())
      .lastModifiedDate(prescriptionChiefComplaint.getLastModifiedDate())
      .enabled(prescriptionChiefComplaint.getEnabled())
      .build();
    return chiefComplaintDto;
  }
}
