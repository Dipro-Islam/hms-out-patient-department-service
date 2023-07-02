package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionChiefComplaintDto;
import co.egen.somch.common.dto.opd_service.PrescriptionMedicalHistoryDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionChiefComplaint;
import co.egen.somch.opd.entity.PrescriptionMedicalHistory;

import java.util.List;
import java.util.stream.Collectors;

public class PrescriptionMedicalHistoryTransform {

  public static List<PrescriptionMedicalHistory> mapPrescriptionMedicalHistoryList(
    Prescription prescription, List<PrescriptionMedicalHistoryDto> prescriptionMedicalHistoryDtoList) {
    return prescriptionMedicalHistoryDtoList.stream()
      .map(prescriptionMedicalHistoryDto -> mapPrescriptionMedicalHistory(prescription, prescriptionMedicalHistoryDto))
      .collect(Collectors.toList());
  }

  public static PrescriptionMedicalHistory mapPrescriptionMedicalHistory(
    Prescription prescription, PrescriptionMedicalHistoryDto prescriptionMedicalHistoryDto) {
    PrescriptionMedicalHistory prescriptionMedicalHistory = PrescriptionMedicalHistory.builder()
      .id(prescriptionMedicalHistoryDto.getId())
      .patientId(prescription.getPatientId())
      .patientRegId(prescription.getPatientRegId())
      .admissionId(prescription.getAdmissionId())
      .admissionNcId(prescription.getAdmissionNcId())
      .userInput(prescriptionMedicalHistoryDto.getUserInput())
      .opdLookupDetailId(prescriptionMedicalHistoryDto.getOpdLookupDetailId())
      .opdLookupDetailName(prescriptionMedicalHistoryDto.getOpdLookupDetailName())
      .opdLookupDetailNcId(prescriptionMedicalHistoryDto.getOpdLookupDetailNcId())
      .prescriptionId(prescription.getId())
      .prescription(prescription)
      .prescriptionNcId(prescription.getPrescriptionNcId())
      .admissionId(prescriptionMedicalHistoryDto.getAdmissionId())
      .opdLookupDetailNcId(prescriptionMedicalHistoryDto.getOpdLookupDetailNcId())
      .note(prescriptionMedicalHistoryDto.getNote())
      .build();
    prescriptionMedicalHistory.setEnabled(prescriptionMedicalHistoryDto.getEnabled());

    return prescriptionMedicalHistory;
  }

  public static List<PrescriptionMedicalHistoryDto> mapPrescriptionMedicalHistoryDtoList(Prescription prescription,
                                                                                         List<PrescriptionMedicalHistory> prescriptionMedicalHistoryList) {
    return prescriptionMedicalHistoryList.stream()
      .map(prescriptionMedicalHistory -> mapPrescriptionMedicalHistoryDto(prescription, prescriptionMedicalHistory))
      .collect(Collectors.toList());
  }

  public static PrescriptionMedicalHistoryDto mapPrescriptionMedicalHistoryDto(Prescription prescription,
       PrescriptionMedicalHistory prescriptionMedicalHistory) {
    PrescriptionMedicalHistoryDto prescriptionMedicalHistoryDto = PrescriptionMedicalHistoryDto.builder()
      .id(prescriptionMedicalHistory.getId())
      .patientId(prescription.getPatientId())
      .patientRegId(prescription.getPatientRegId())
      .admissionId(prescription.getAdmissionId())
      .admissionNcId(prescription.getAdmissionNcId())
      .userInput(prescriptionMedicalHistory.getUserInput())
      .opdLookupDetailId(prescriptionMedicalHistory.getOpdLookupDetailId())
      .opdLookupDetailName(prescriptionMedicalHistory.getOpdLookupDetailName())
      .opdLookupDetailNcId(prescriptionMedicalHistory.getOpdLookupDetailNcId())
      .prescriptionId(prescriptionMedicalHistory.getPrescriptionId())
      .prescriptionNcId(prescriptionMedicalHistory.getPrescriptionNcId())
      .admissionId(prescriptionMedicalHistory.getAdmissionId())
      .opdLookupDetailNcId(prescriptionMedicalHistory.getOpdLookupDetailNcId())
      .note(prescriptionMedicalHistory.getNote())
      .createdDate(prescriptionMedicalHistory.getCreatedDate())
      .lastModifiedDate(prescriptionMedicalHistory.getLastModifiedDate())
      .enabled(prescriptionMedicalHistory.getEnabled())
      .build();
    return prescriptionMedicalHistoryDto;
  }
}
