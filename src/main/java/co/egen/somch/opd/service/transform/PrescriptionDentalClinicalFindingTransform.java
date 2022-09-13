package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionDentalClinicalFindingDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionDentalClinicalFinding;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PrescriptionDentalClinicalFindingTransform {
  public static List<PrescriptionDentalClinicalFinding> mapPrescriptionDentalClinicalFindingList(Prescription prescription, List<PrescriptionDentalClinicalFindingDto> prescriptionDentalClinicalFindingDtoList) {
    return prescriptionDentalClinicalFindingDtoList.stream()
            .map(prescriptionDentalClinicalFindingDto -> mapPrescriptionDentalClinicalFinding(prescription, prescriptionDentalClinicalFindingDto))
            .collect(Collectors.toList());
  }

  public static PrescriptionDentalClinicalFinding mapPrescriptionDentalClinicalFinding(Prescription prescription, PrescriptionDentalClinicalFindingDto prescriptionDentalClinicalFindingDto) {
    PrescriptionDentalClinicalFinding prescriptionDentalClinicalFinding = PrescriptionDentalClinicalFinding.builder()
            .id(prescriptionDentalClinicalFindingDto.getId())
            .prescriptionId(prescription.getId())
            .prescription(prescription)
            .prescriptionNcId(prescription.getPrescriptionNcId())
//            .admissionId(prescription.getAdmissionId())
            .teethId(prescriptionDentalClinicalFindingDto.getTeethId())
            .teethName(prescriptionDentalClinicalFindingDto.getTeethName())
            .teethNcId(prescriptionDentalClinicalFindingDto.getTeethNcId())
            .clinicalFindingId(prescriptionDentalClinicalFindingDto.getClinicalFindingId())
            .clinicalFindingName(prescriptionDentalClinicalFindingDto.getClinicalFindingName())
            .build();
    if (Objects.nonNull(prescriptionDentalClinicalFindingDto.getEnabled()) && prescriptionDentalClinicalFindingDto.getEnabled() == false) {
      prescriptionDentalClinicalFinding.setEnabled(false);
    }
    return prescriptionDentalClinicalFinding;
  }

  public static List<PrescriptionDentalClinicalFindingDto> mapPrescriptionDentalClinicalFindingDtoList(List<PrescriptionDentalClinicalFinding> prescriptionDentalClinicalFindingList) {
    return prescriptionDentalClinicalFindingList.stream().map(prescriptionDentalClinicalFinding -> mapPrescriptionDentalClinicalFindingDto(prescriptionDentalClinicalFinding)).collect(Collectors.toList());
  }

  public static PrescriptionDentalClinicalFindingDto mapPrescriptionDentalClinicalFindingDto(PrescriptionDentalClinicalFinding prescriptionDentalClinicalFinding) {
    return PrescriptionDentalClinicalFindingDto.builder()
            .id(prescriptionDentalClinicalFinding.getId())
            .prescriptionId(prescriptionDentalClinicalFinding.getPrescriptionId())
            .prescriptionNcId(prescriptionDentalClinicalFinding.getPrescriptionNcId())
//            .admissionId(prescriptionDentalClinicalFinding.getAdmissionId())
            .teethId(prescriptionDentalClinicalFinding.getTeethId())
            .teethName(prescriptionDentalClinicalFinding.getTeethName())
            .teethNcId(prescriptionDentalClinicalFinding.getTeethNcId())
            .clinicalFindingId(prescriptionDentalClinicalFinding.getClinicalFindingId())
            .clinicalFindingName(prescriptionDentalClinicalFinding.getClinicalFindingName())
            .createdDate(prescriptionDentalClinicalFinding.getCreatedDate())
            .lastModifiedDate(prescriptionDentalClinicalFinding.getLastModifiedDate())
            .build();
  }
}
