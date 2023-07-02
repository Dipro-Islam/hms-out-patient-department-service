package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionAdviceDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionAdvice;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PrescriptionAdviceTransform {
  public static List<PrescriptionAdvice> mapPrescriptionAdviceList(
    Prescription prescription, List<PrescriptionAdviceDto> prescriptionAdviceDtoList) {

    return prescriptionAdviceDtoList.stream()
      .map(prescriptionAdviceDto -> mapPrescriptionAdvice(prescription, prescriptionAdviceDto))
      .collect(Collectors.toList());
  }

  public static PrescriptionAdvice mapPrescriptionAdvice(Prescription prescription, PrescriptionAdviceDto prescriptionAdviceDto) {
    PrescriptionAdvice prescriptionAdvice = PrescriptionAdvice.builder()
      .id(prescriptionAdviceDto.getId())
      .userInput(prescriptionAdviceDto.getUserInput())
      .opdLookupDetailId(prescriptionAdviceDto.getOpdLookupDetailId())
      .opdLookupDetailName(prescriptionAdviceDto.getOpdLookupDetailName())
      .opdLookupDetailNcId(prescriptionAdviceDto.getOpdLookupDetailNcId())
      .prescriptionId(prescription.getId())
      .prescription(prescription)
      .patientId(prescription.getPatientId())
      .patientRegId(prescription.getPatientRegId())
      .admissionId(prescription.getAdmissionId())
      .admissionNcId(prescription.getAdmissionNcId())
      .prescriptionNcId(prescription.getPrescriptionNcId())
      .opdLookupDetailNcId(prescriptionAdviceDto.getOpdLookupDetailNcId())
      .build();
    if (Objects.nonNull(prescriptionAdviceDto.getEnabled()) && prescriptionAdviceDto.getEnabled() == false) {
      prescriptionAdvice.setEnabled(false);
    }
    return prescriptionAdvice;
  }

  public static List<PrescriptionAdviceDto> mapPrescriptionAdviceDtoList(List<PrescriptionAdvice> prescriptionAdviceList) {
    return prescriptionAdviceList.stream()
      .map(prescriptionAdvice -> mapPrescriptionAdviceDto(prescriptionAdvice))
      .collect(Collectors.toList());
  }

  public static PrescriptionAdviceDto mapPrescriptionAdviceDto(PrescriptionAdvice prescriptionAdvice) {
    return PrescriptionAdviceDto.builder()
      .id(prescriptionAdvice.getId())
      .prescriptionId(prescriptionAdvice.getPrescriptionId())
      .prescriptionNcId(prescriptionAdvice.getPrescriptionNcId())
      .admissionId(prescriptionAdvice.getAdmissionId())
      .patientId(prescriptionAdvice.getPatientId())
      .patientRegId(prescriptionAdvice.getPatientRegId())
      .admissionId(prescriptionAdvice.getAdmissionId())
      .admissionNcId(prescriptionAdvice.getAdmissionNcId())
      .userInput(prescriptionAdvice.getUserInput())
      .opdLookupDetailId(prescriptionAdvice.getOpdLookupDetailId())
      .opdLookupDetailName(prescriptionAdvice.getOpdLookupDetailName())
      .opdLookupDetailNcId(prescriptionAdvice.getOpdLookupDetailNcId())
      .opdLookupDetailNcId(prescriptionAdvice.getOpdLookupDetailNcId())
      .createdDate(prescriptionAdvice.getCreatedDate())
      .lastModifiedDate(prescriptionAdvice.getLastModifiedDate())
      .enabled(prescriptionAdvice.getEnabled())
      .build();
  }
}
