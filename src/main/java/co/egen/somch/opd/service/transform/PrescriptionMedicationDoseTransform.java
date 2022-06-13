package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.PrescriptionDoseDto;
import co.egen.somch.opd.dto.PrescriptionMedicationDoseDto;
import co.egen.somch.opd.dto.PrescriptionMedicationDto;
import co.egen.somch.opd.entity.PrescriptionDose;
import co.egen.somch.opd.entity.PrescriptionMedication;
import co.egen.somch.opd.entity.PrescriptionMedicationDose;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PrescriptionMedicationDoseTransform {
  private static List<PrescriptionMedicationDose> mapPrescriptionMedicationDoses(PrescriptionMedicationDto medicationDto) {
    List<PrescriptionMedicationDose> prescriptionMedicationDoseList = new ArrayList<>();
    if (Objects.nonNull(medicationDto.getPrescriptionMedicationDoseDtoList())) {
      for (PrescriptionMedicationDoseDto medicationDoseDto : medicationDto.getPrescriptionMedicationDoseDtoList()) {
        prescriptionMedicationDoseList.add(mapPrescriptionMedicationDose(medicationDoseDto));
      }
    }
    return prescriptionMedicationDoseList;
  }

  private static List<PrescriptionMedicationDoseDto> mapPrescriptionMedicationDoseDtos(PrescriptionMedication medication) {
    List<PrescriptionMedicationDoseDto> prescriptionMedicationDoseDtoList = new ArrayList<>();
    if (Objects.nonNull(medication.getPrescriptionMedicationDoseList())) {
      for (PrescriptionMedicationDose medicationDose : medication.getPrescriptionMedicationDoseList()) {
        prescriptionMedicationDoseDtoList.add(mapPrescriptionMedicationDoseDto(medication, medicationDose));
      }
    }
    return prescriptionMedicationDoseDtoList;
  }

  private static PrescriptionMedicationDoseDto mapPrescriptionMedicationDoseDto(PrescriptionMedication medication, PrescriptionMedicationDose medicationDose) {
    return PrescriptionMedicationDoseDto.builder()
        .id(medication.getId())
        .prescriptionMedicationId(medicationDose.getPrescriptionMedicationId())
        .prescriptionDoseId(medicationDose.getPrescriptionDoseId())
        .createdDate(medication.getCreatedDate())
        .lastModifiedDate(medication.getLastModifiedDate())
        .build();
  }

  private static List<PrescriptionMedicationDose> mapPrescriptionMedicationDoses(PrescriptionDoseDto doseDto) {
    List<PrescriptionMedicationDose> prescriptionMedicationDoseList = new ArrayList<>();
    if (Objects.nonNull(doseDto.getPrescriptionMedicationDoseDtoList())) {
      for (PrescriptionMedicationDoseDto medicationDoseDto : doseDto.getPrescriptionMedicationDoseDtoList()) {
        prescriptionMedicationDoseList.add(mapPrescriptionMedicationDose(medicationDoseDto));
      }
    }
    return prescriptionMedicationDoseList;
  }

  private static List<PrescriptionMedicationDoseDto> mapPrescriptionMedicationDoseDtos(PrescriptionDose dose) {
    List<PrescriptionMedicationDoseDto> prescriptionMedicationDoseDtoList = new ArrayList<>();
    if (Objects.nonNull(dose.getPrescriptionMedicationDoseList())) {
      for (PrescriptionMedicationDose medicationDose : dose.getPrescriptionMedicationDoseList()) {
        prescriptionMedicationDoseDtoList.add(mapPrescriptionMedicationDoseDto(dose, medicationDose));
      }
    }
    return prescriptionMedicationDoseDtoList;
  }

  private static PrescriptionMedicationDose mapPrescriptionMedicationDose(PrescriptionMedicationDoseDto medicationDoseDto) {
    return PrescriptionMedicationDose.builder()
        .prescriptionMedicationId(medicationDoseDto.getPrescriptionMedicationId())
        .prescriptionDoseId(medicationDoseDto.getPrescriptionDoseId())
        .build();
  }

  private static PrescriptionMedicationDoseDto mapPrescriptionMedicationDoseDto(PrescriptionDose dose, PrescriptionMedicationDose medicationDose) {
    return PrescriptionMedicationDoseDto.builder()
        .id(dose.getId())
        .prescriptionMedicationId(medicationDose.getPrescriptionMedicationId())
        .prescriptionDoseId(medicationDose.getPrescriptionDoseId())
        .createdDate(dose.getCreatedDate())
        .lastModifiedDate(dose.getLastModifiedDate())
        .build();
  }


  public static PrescriptionMedicationDose mapPrescriptionMedicationDose(PrescriptionMedication medication, PrescriptionDose dose) {
    return PrescriptionMedicationDose.builder()
        .prescriptionDose(dose)
        .prescriptionMedication(medication)
        .build();
  }

  public static PrescriptionMedicationDoseDto mapPrescriptionMedicationDoseDto(PrescriptionMedicationDose medicationDose) {
    return PrescriptionMedicationDoseDto.builder()
        .id(medicationDose.getId())
        .prescriptionDoseId(medicationDose.getPrescriptionDoseId())
        .prescriptionMedicationId(medicationDose.getPrescriptionMedicationId())
        .build();
  }

  public static List<PrescriptionMedicationDoseDto> mapPrescriptionMedicationDoseDtos(List<PrescriptionMedicationDose> prescriptionMedicationDoseList) {
    return prescriptionMedicationDoseList.stream().map(medicationDose -> PrescriptionMedicationDoseDto.builder()
        .id(medicationDose.getId())
        .prescriptionDoseId(medicationDose.getId())
        .prescriptionMedicationId(medicationDose.getId())
        .build()).collect(Collectors.toList());
  }

/*  public static List<PrescriptionMedicationRequestDto> mapPrescriptionMedicationRequestDtos(Prescription prescription, PrescriptionDto prescriptionDto) {
    //todo mapPrescriptionMedicationRequestDtos
    List<PrescriptionMedicationRequestDto> prescriptionMedicationRequestDtoList = new ArrayList<>();
    List<PrescriptionMedicationDto> prescriptionMedicationDtoList = new ArrayList<>();
    List<PrescriptionDoseDto> prescriptionDoseDtoList = new ArrayList<>();
    if (Objects.nonNull(prescription.getPrescriptionMedicationList())) {
      for (PrescriptionMedication medication : prescription.getPrescriptionMedicationList()) {
        prescriptionMedicationDtoList.add(mapPrescriptionMedicationDto(prescription, prescriptionDto, medication));



        if (Objects.nonNull(prescription.getPrescriptionDoseList())) {
          for (PrescriptionDose dose : prescription.getPrescriptionDoseList()) {
            prescriptionDoseDtoList.add(mapPrescriptionDoseDto(prescription, prescriptionDto, dose));
          }
        }
      }
    }

    return prescriptionMedicationRequestDtoList;
  }*/

  // todo need to check
/*  public static List<PrescriptionDoseDto> mapPrescriptionDoseDtos(Prescription prescription, PrescriptionDto prescriptionDto) {
    List<PrescriptionDoseDto> prescriptionDoseDtoList = new ArrayList<>();
    if (Objects.nonNull(prescription.getPrescriptionDoseList())) {
      for (PrescriptionDose dose : prescription.getPrescriptionDoseList()) {
        prescriptionDoseDtoList.add(mapPrescriptionDoseDto(prescription, prescriptionDto, dose));
      }
    }
    return prescriptionDoseDtoList;
  }

  public static List<PrescriptionMedicationDto> mapPrescriptionMedicationDtos(Prescription prescription, PrescriptionDto prescriptionDto) {
    List<PrescriptionMedicationDto> prescriptionMedicationDtoList = new ArrayList<>();
    if (Objects.nonNull(prescription.getPrescriptionMedicationList())) {
      for (PrescriptionMedication medication : prescription.getPrescriptionMedicationList()) {
        prescriptionMedicationDtoList.add(mapPrescriptionMedicationDto(prescription, prescriptionDto, medication));
      }
    }
    return prescriptionMedicationDtoList;
  }*/

/*  public static List<PrescriptionDose> mapPrescriptionDoses(Prescription prescription, PrescriptionDto prescriptionDto) {
    List<PrescriptionDose> prescriptionDoseList = new ArrayList<>();
    if (Objects.nonNull(prescriptionDto.getPrescriptionDoseDtoList())) {
      for (PrescriptionDoseDto doseDto : prescriptionDto.getPrescriptionDoseDtoList()) {
        PrescriptionDose diagnosis = mapPrescriptionDose(prescription, prescriptionDto, doseDto);
        prescriptionDoseList.add(diagnosis);
      }
    }
    return prescriptionDoseList;
  }*/

/*  public static List<PrescriptionMedication> mapPrescriptionMedications(Prescription prescription, PrescriptionDto prescriptionDto) {
    List<PrescriptionMedication> prescriptionMedicationList = new ArrayList<>();
    if (Objects.nonNull(prescriptionDto.getPrescriptionMedicationDtoList())) {
      for (PrescriptionMedicationDto medicationDto : prescriptionDto.getPrescriptionMedicationDtoList()) {
        PrescriptionMedication medication = mapPrescriptionMedication(prescription, prescriptionDto, medicationDto);
        prescriptionMedicationList.add(medication);
      }
    }
    return prescriptionMedicationList;
  }*/
}
