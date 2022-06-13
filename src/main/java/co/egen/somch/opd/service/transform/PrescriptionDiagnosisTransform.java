package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.PrescriptionDiagnosisDto;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionDiagnosis;

import java.util.List;
import java.util.stream.Collectors;

public class PrescriptionDiagnosisTransform {
  public static List<PrescriptionDiagnosis> mapPrescriptionDiagnosisList(Prescription prescription, PrescriptionDto prescriptionDto) {
    return prescriptionDto.getPrescriptionDiagnosisDtoList().stream()
        .map(diagnosisDto -> mapPrescriptionDiagnosis(prescription, diagnosisDto))
        .collect(Collectors.toList());
  }

  private static PrescriptionDiagnosis mapPrescriptionDiagnosis(Prescription prescription, PrescriptionDiagnosisDto diagnosisDto) {

    return PrescriptionDiagnosis.builder()
        .prescription(prescription)
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .admissionId(diagnosisDto.getAdmissionId())
        .diagnosisId(diagnosisDto.getDiagnosisId())
        .diagnosis(diagnosisDto.getDiagnosis())
        .diagnosisType(diagnosisDto.getDiagnosisType())
        .build();
  }

  public static List<PrescriptionDiagnosisDto> mapPrescriptionDiagnosisDtoList(List<PrescriptionDiagnosis> prescriptionDiagnosisList, PrescriptionDto prescriptionDto) {
    return prescriptionDiagnosisList.stream()
        .map(prescriptionDiagnosis -> mapPrescriptionDiagnosisDto(prescriptionDto, prescriptionDiagnosis))
        .collect(Collectors.toList());
  }

  public static PrescriptionDiagnosisDto mapPrescriptionDiagnosisDto(PrescriptionDto prescriptionDto, PrescriptionDiagnosis diagnosis) {
    return PrescriptionDiagnosisDto.builder()
        .id(diagnosis.getId())
        .prescriptionId(prescriptionDto.getId())
        .prescriptionDto(prescriptionDto)
        .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
        .admissionId(diagnosis.getAdmissionId())
        .diagnosisId(diagnosis.getDiagnosisId())
        .diagnosis(diagnosis.getDiagnosis())
        .diagnosisType(diagnosis.getDiagnosisType())
        .createdDate(diagnosis.getCreatedDate())
        .lastModifiedDate(diagnosis.getLastModifiedDate())
        .build();
  }
}
