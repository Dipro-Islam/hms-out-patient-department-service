package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionMedicationDoseDto;
import co.egen.somch.common.enums.opd_service.MedicationType;
import co.egen.somch.opd.entity.PrescriptionDose;
import co.egen.somch.opd.entity.PrescriptionMedication;
import co.egen.somch.opd.entity.PrescriptionMedicationDose;

import java.util.List;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.transform.PrescriptionDoseTransform.mapPrescriptionDoseDto;
import static co.egen.somch.opd.service.transform.PrescriptionMedicationTransform.mapPrescriptionMedicationDto;

public class PrescriptionMedicationDoseTransform {
  public static PrescriptionMedicationDose mapPrescriptionMedicationDose(PrescriptionMedication medication, PrescriptionDose dose, MedicationType medicationType) {
    PrescriptionMedicationDose prescriptionMedicationDose = PrescriptionMedicationDose.builder()
        .prescriptionDose(dose)
        .prescriptionMedication(medication)
        .referenceId(medication.getReferenceId())
        .prescriptionId(medication.getPrescriptionId())
        .prescriptionNcId(medication.getPrescriptionNcId())
        .medicationType(medicationType)
        .build();
    if (medication.getEnabled().equals(false) || dose.getEnabled().equals(false)) {
      prescriptionMedicationDose.setEnabled(false);
    }
    return prescriptionMedicationDose;
  }

  public static PrescriptionMedicationDoseDto mapPrescriptionMedicationDoseDto(PrescriptionMedicationDose medicationDose) {
    return PrescriptionMedicationDoseDto.builder()
        .id(medicationDose.getId())
        .prescriptionDoseId(medicationDose.getPrescriptionDoseId())
        .prescriptionMedicationDto(mapPrescriptionMedicationDto(medicationDose.getPrescriptionMedication()))
        .prescriptionMedicationId(medicationDose.getPrescriptionMedicationId())
        .prescriptionDoseDto(mapPrescriptionDoseDto(medicationDose.getPrescriptionDose()))
        .referenceId(medicationDose.getReferenceId())
        .prescriptionId(medicationDose.getPrescriptionId())
        .prescriptionNcId(medicationDose.getPrescriptionNcId())
        .medicationType(medicationDose.getMedicationType())
        .enabled(medicationDose.getEnabled())
        .build();
  }

  public static List<PrescriptionMedicationDoseDto> mapPrescriptionMedicationDoseDtoList(List<PrescriptionMedicationDose> prescriptionMedicationDoseList) {
    return prescriptionMedicationDoseList.stream().map(medicationDose -> mapPrescriptionMedicationDoseDto(medicationDose)).collect(Collectors.toList());
  }
}
