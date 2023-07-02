package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionDiagnosisDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionDiagnosis;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PrescriptionDiagnosisTransform {
  public static List<PrescriptionDiagnosis> mapPrescriptionDiagnosisList(Prescription prescription, List<PrescriptionDiagnosisDto> prescriptionDiagnosisDtoList) {
    return prescriptionDiagnosisDtoList.stream()
      .map(diagnosisDto -> mapPrescriptionDiagnosis(prescription, diagnosisDto))
      .collect(Collectors.toList());
  }

  public static PrescriptionDiagnosis mapPrescriptionDiagnosis(Prescription prescription, PrescriptionDiagnosisDto diagnosisDto) {
    PrescriptionDiagnosis prescriptionDiagnosis = PrescriptionDiagnosis.builder()
      .id(diagnosisDto.getId())
      .userInput(diagnosisDto.getUserInput())
      .opdLookupDetailId(diagnosisDto.getOpdLookupDetailId())
      .opdLookupDetailName(diagnosisDto.getOpdLookupDetailName())
      .opdLookupDetailNcId(diagnosisDto.getOpdLookupDetailNcId())
      .prescriptionId(prescription.getId())
      .prescription(prescription)
      .prescriptionNcId(prescription.getPrescriptionNcId())
      .patientId(prescription.getPatientId())
      .patientRegId(prescription.getPatientRegId())
      .admissionId(diagnosisDto.getAdmissionId())
      .admissionNcId(diagnosisDto.getAdmissionNcId())

      .diagnosisType(diagnosisDto.getDiagnosisType())
      .build();
    if (Objects.nonNull(diagnosisDto.getEnabled()) && diagnosisDto.getEnabled() == false) {
      prescriptionDiagnosis.setEnabled(false);
    }
    return prescriptionDiagnosis;
  }

  public static List<PrescriptionDiagnosisDto> mapPrescriptionDiagnosisDtoList(List<PrescriptionDiagnosis> prescriptionDiagnosisList) {
    return prescriptionDiagnosisList.stream()
      .map(prescriptionDiagnosis -> mapPrescriptionDiagnosisDto(prescriptionDiagnosis))
      .collect(Collectors.toList());
  }

  public static PrescriptionDiagnosisDto mapPrescriptionDiagnosisDto(PrescriptionDiagnosis diagnosis) {
    return PrescriptionDiagnosisDto.builder()
      .id(diagnosis.getId())

      .userInput(diagnosis.getUserInput())
      .opdLookupDetailId(diagnosis.getOpdLookupDetailId())
      .opdLookupDetailName(diagnosis.getOpdLookupDetailName())
      .opdLookupDetailNcId(diagnosis.getOpdLookupDetailNcId())

      .prescriptionId(diagnosis.getPrescriptionId())
//        .prescriptionDto(prescriptionDto)
      .prescriptionNcId(diagnosis.getPrescriptionNcId())
      .admissionId(diagnosis.getAdmissionId())
      .patientId(diagnosis.getPatientId())
      .patientRegId(diagnosis.getPatientRegId())
      .admissionId(diagnosis.getAdmissionId())
      .admissionNcId(diagnosis.getAdmissionNcId())
      .diagnosisType(diagnosis.getDiagnosisType())
      .createdDate(diagnosis.getCreatedDate())
      .lastModifiedDate(diagnosis.getLastModifiedDate())
      .enabled(diagnosis.getEnabled())
      .build();
  }
}
