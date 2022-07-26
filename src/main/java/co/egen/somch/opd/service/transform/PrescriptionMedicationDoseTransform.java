package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.dto.opd_service.PrescriptionMedicationDoseDto;
import co.egen.somch.opd.entity.PrescriptionDose;
import co.egen.somch.opd.entity.PrescriptionMedication;
import co.egen.somch.opd.entity.PrescriptionMedicationDose;

import java.util.List;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.transform.PrescriptionDoseTransform.mapPrescriptionDoseDto;
import static co.egen.somch.opd.service.transform.PrescriptionMedicationTransform.mapPrescriptionMedicationDto;

public class PrescriptionMedicationDoseTransform {
//  private static List<PrescriptionMedicationDose> mapPrescriptionMedicationDoses(PrescriptionMedicationDto medicationDto) {
//    List<PrescriptionMedicationDose> prescriptionMedicationDoseList = new ArrayList<>();
//    if (Objects.nonNull(medicationDto.getPrescriptionMedicationDoseDtoList())) {
//      for (PrescriptionMedicationDoseDto medicationDoseDto : medicationDto.getPrescriptionMedicationDoseDtoList()) {
//        prescriptionMedicationDoseList.add(mapPrescriptionMedicationDose(medicationDoseDto));
//      }
//    }
//    return prescriptionMedicationDoseList;
//  }
//
//  private static List<PrescriptionMedicationDoseDto> mapPrescriptionMedicationDoseDtos(PrescriptionMedication medication) {
//    List<PrescriptionMedicationDoseDto> prescriptionMedicationDoseDtoList = new ArrayList<>();
//    if (Objects.nonNull(medication.getPrescriptionMedicationDoseList())) {
//      for (PrescriptionMedicationDose medicationDose : medication.getPrescriptionMedicationDoseList()) {
//        prescriptionMedicationDoseDtoList.add(mapPrescriptionMedicationDoseDto(medication, medicationDose));
//      }
//    }
//    return prescriptionMedicationDoseDtoList;
//  }
//
//  private static PrescriptionMedicationDoseDto mapPrescriptionMedicationDoseDto(PrescriptionMedication medication, PrescriptionMedicationDose medicationDose) {
//    return PrescriptionMedicationDoseDto.builder()
//        .id(medication.getId())
//        .prescriptionMedicationId(medicationDose.getPrescriptionMedicationId())
//        .prescriptionDoseId(medicationDose.getPrescriptionDoseId())
//        .createdDate(medication.getCreatedDate())
//        .lastModifiedDate(medication.getLastModifiedDate())
//        .build();
//  }
//
//  private static List<PrescriptionMedicationDose> mapPrescriptionMedicationDoses(PrescriptionDoseDto doseDto) {
//    List<PrescriptionMedicationDose> prescriptionMedicationDoseList = new ArrayList<>();
//    if (Objects.nonNull(doseDto.getPrescriptionMedicationDoseDtoList())) {
//      for (PrescriptionMedicationDoseDto medicationDoseDto : doseDto.getPrescriptionMedicationDoseDtoList()) {
//        prescriptionMedicationDoseList.add(mapPrescriptionMedicationDose(medicationDoseDto));
//      }
//    }
//    return prescriptionMedicationDoseList;
//  }
//
//  private static List<PrescriptionMedicationDoseDto> mapPrescriptionMedicationDoseDtos(PrescriptionDose dose) {
//    List<PrescriptionMedicationDoseDto> prescriptionMedicationDoseDtoList = new ArrayList<>();
//    if (Objects.nonNull(dose.getPrescriptionMedicationDoseList())) {
//      for (PrescriptionMedicationDose medicationDose : dose.getPrescriptionMedicationDoseList()) {
//        prescriptionMedicationDoseDtoList.add(mapPrescriptionMedicationDoseDto(dose, medicationDose));
//      }
//    }
//    return prescriptionMedicationDoseDtoList;
//  }
//
//  private static PrescriptionMedicationDose mapPrescriptionMedicationDose(PrescriptionMedicationDoseDto medicationDoseDto) {
//    return PrescriptionMedicationDose.builder()
//        .prescriptionMedicationId(medicationDoseDto.getPrescriptionMedicationId())
//        .prescriptionDoseId(medicationDoseDto.getPrescriptionDoseId())
//        .build();
//  }
//
//  private static PrescriptionMedicationDoseDto mapPrescriptionMedicationDoseDto(PrescriptionDose dose, PrescriptionMedicationDose medicationDose) {
//    return PrescriptionMedicationDoseDto.builder()
//        .id(dose.getId())
//        .prescriptionMedicationId(medicationDose.getPrescriptionMedicationId())
//        .prescriptionDoseId(medicationDose.getPrescriptionDoseId())
//        .createdDate(dose.getCreatedDate())
//        .lastModifiedDate(dose.getLastModifiedDate())
//        .build();
//  }


  public static PrescriptionMedicationDose mapPrescriptionMedicationDose(PrescriptionMedication medication, PrescriptionDose dose) {
    return PrescriptionMedicationDose.builder()
        .prescriptionDose(dose)
        .prescriptionMedication(medication)
        .referenceId(medication.getReferenceId())
        .build();
  }

  public static PrescriptionMedicationDoseDto mapPrescriptionMedicationDoseDto(PrescriptionMedicationDose medicationDose) {
    return PrescriptionMedicationDoseDto.builder()
        .id(medicationDose.getId())
        .prescriptionDoseId(medicationDose.getPrescriptionDoseId())
        .prescriptionMedicationDto(mapPrescriptionMedicationDto(medicationDose.getPrescriptionMedication()))
        .prescriptionMedicationId(medicationDose.getPrescriptionMedicationId())
        .prescriptionDoseDto(mapPrescriptionDoseDto(medicationDose.getPrescriptionDose()))
        .referenceId(medicationDose.getReferenceId())
        .build();
  }

  public static List<PrescriptionMedicationDoseDto> mapPrescriptionMedicationDoseDtoList(List<PrescriptionMedicationDose> prescriptionMedicationDoseList, PrescriptionDto prescriptionDto) {
    return prescriptionMedicationDoseList.stream().map(medicationDose -> mapPrescriptionMedicationDoseDto(medicationDose)).collect(Collectors.toList());
  }
}
