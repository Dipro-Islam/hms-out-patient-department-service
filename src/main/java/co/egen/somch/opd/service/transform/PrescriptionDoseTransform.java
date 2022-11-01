package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionDoseDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionDose;

import java.util.Objects;

public class PrescriptionDoseTransform {
  public static PrescriptionDose mapPrescriptionDose(Prescription prescription, PrescriptionDoseDto doseDto) {
    PrescriptionDose prescriptionDose = PrescriptionDose.builder()
        .id(doseDto.getId())
        .prescription(prescription)
        .prescriptionId(prescription.getId())
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .prescribedById(prescription.getPrescribedById())
        .prescribedByName(prescription.getPrescribedByName())
        .patientId(prescription.getPatientId())
        .patientRegId(prescription.getPatientRegId())
//        .admissionId(prescription.getAdmissionId())
        .numberOfDosage(doseDto.getNumberOfDosage())
        .dosageId(doseDto.getDosageId())
        .dosageName(doseDto.getDosageName())
        .dosageQuantity(doseDto.getDosageQuantity())
        .duration(doseDto.getDuration())
        .durationUnitId(doseDto.getDurationUnitId())
        .durationUnitName(doseDto.getDurationUnitName())
        .totalMedicineQuantity(doseDto.getTotalMedicineQuantity())
        .instructionId(doseDto.getInstructionId())
        .instructionName(doseDto.getInstructionName())
        .strength(doseDto.getStrength())
        .medicineNote(doseDto.getMedicineNote())
        .doseSequence(doseDto.getDoseSequence())
        .referenceId(doseDto.getReferenceId())
        .continueIndicator(doseDto.getContinueIndicator())
        .build();
    if (Objects.nonNull(doseDto.getEnabled()) && doseDto.getEnabled().equals(false)) {
      prescriptionDose.setEnabled(false);
    }
    return prescriptionDose;
  }

  public static PrescriptionDoseDto mapPrescriptionDoseDto(PrescriptionDose dose) {
    return PrescriptionDoseDto.builder()
        .id(dose.getId())
        .prescriptionId(dose.getPrescriptionId())
        .prescriptionNcId(dose.getPrescriptionNcId())
        .prescribedById(dose.getPrescribedById())
        .prescribedByName(dose.getPrescribedByName())
        .patientId(dose.getPatientId())
        .patientRegId(dose.getPatientRegId())
        .numberOfDosage(dose.getNumberOfDosage())
        .admissionId(dose.getAdmissionId())
        .dosageId(dose.getDosageId())
        .dosageName(dose.getDosageName())
        .dosageQuantity(dose.getDosageQuantity())
        .duration(dose.getDuration())
        .durationUnitId(dose.getDurationUnitId())
        .durationUnitName(dose.getDurationUnitName())
        .totalMedicineQuantity(dose.getTotalMedicineQuantity())
        .instructionId(dose.getInstructionId())
        .instructionName(dose.getInstructionName())
        .strength(dose.getStrength())
        .medicineNote(dose.getMedicineNote())
        .doseSequence(dose.getDoseSequence())
        .referenceId(dose.getReferenceId())
        .continueIndicator(dose.getContinueIndicator())
        .createdDate(dose.getCreatedDate())
        .lastModifiedDate(dose.getLastModifiedDate())
        .enabled(dose.getEnabled())
        .build();
  }
}
