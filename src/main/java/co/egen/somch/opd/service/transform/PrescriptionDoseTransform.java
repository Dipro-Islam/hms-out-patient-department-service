package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.PrescriptionDoseDto;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionDose;

public class PrescriptionDoseTransform {
  public static PrescriptionDose mapPrescriptionDose(Prescription prescription, PrescriptionDoseDto doseDto) {
    return PrescriptionDose.builder()
        .prescription(prescription)
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .admissionId(doseDto.getAdmissionId())
        .dosageQuantity(doseDto.getDosageQuantity())
        .dosageId(doseDto.getDosageId())
        .dosageName(doseDto.getDosageName())
        .duration(doseDto.getDuration())
        .durationUnitId(doseDto.getDurationUnitId())
        .durationUnitName(doseDto.getDurationUnitName())
        .itemQuantity(doseDto.getItemQuantity())
        .instructionId(doseDto.getInstructionId())
        .instructionName(doseDto.getInstructionName())
        .strength(doseDto.getStrength())
        .medicineNote(doseDto.getMedicineNote())
        .doseSequence(doseDto.getDoseSequence())
        .doseReferenceId(doseDto.getDoseReferenceId())
        .continueIndicator(doseDto.getContinueIndicator())
        .build();
  }

  public static PrescriptionDoseDto mapPrescriptionDoseDto(Prescription prescription, PrescriptionDto prescriptionDto, PrescriptionDose dose) {
    return PrescriptionDoseDto.builder()
        .id(dose.getId())
        .prescriptionId(prescription.getId())
        .prescriptionDto(prescriptionDto)
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .admissionId(dose.getAdmissionId())
        .dosageId(dose.getDosageId())
        .dosageName(dose.getDosageName())
        .dosageQuantity(dose.getDosageQuantity())
        .duration(dose.getDuration())
        .durationUnitId(dose.getDurationUnitId())
        .durationUnitName(dose.getDurationUnitName())
        .itemQuantity(dose.getItemQuantity())
        .instructionId(dose.getInstructionId())
        .instructionName(dose.getInstructionName())
        .strength(dose.getStrength())
        .medicineNote(dose.getMedicineNote())
        .doseReferenceId(dose.getDoseReferenceId())
//        .prescriptionMedicationDoseDtoList(mapPrescriptionMedicationDoseDtos(dose))
        .createdDate(dose.getCreatedDate())
        .lastModifiedDate(dose.getLastModifiedDate())
        .build();
  }
}
