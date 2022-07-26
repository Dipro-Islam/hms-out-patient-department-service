package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionDoseDto;
import co.egen.somch.common.dto.opd_service.PrescriptionTemplateDoseDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionDose;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplateDose;

public class PrescriptionTemplateDoseTransform {
  public static PrescriptionTemplateDose mapPrescriptionTemplateDose(PrescriptionTemplate prescription, PrescriptionTemplateDoseDto doseDto) {
    return PrescriptionDose.builder()
        .prescription(prescription)
        .prescriptionId(prescription.getId())
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .prescribedById(doseDto.getPrescribedById())
        .prescribedByName(doseDto.getPrescribedByName())
        .patientId(doseDto.getPatientId())
        .patientRegId(doseDto.getPatientRegId())
        .admissionId(doseDto.getAdmissionId())
        .dosageId(doseDto.getDosageId())
        .dosageName(doseDto.getDosageName())
        .opdLookupDetailNcId(doseDto.getOpdLookupDetailNcId())
        .dosageQuantity(doseDto.getDosageQuantity())
        .duration(doseDto.getDuration())
        .durationUnitId(doseDto.getDurationUnitId())
        .durationUnitName(doseDto.getDurationUnitName())
        .itemQuantity(doseDto.getItemQuantity())
        .instructionId(doseDto.getInstructionId())
        .instructionName(doseDto.getInstructionName())
        .strength(doseDto.getStrength())
        .medicineNote(doseDto.getMedicineNote())
        .doseSequence(doseDto.getDoseSequence())
        .referenceId(doseDto.getReferenceId())
        .continueIndicator(doseDto.getContinueIndicator())
        .build();
  }

  public static PrescriptionTemplateDoseDto mapPrescriptionTemplateDoseDto(PrescriptionTemplateDose dose) {
    return PrescriptionDoseDto.builder()
        .id(dose.getId())
        .prescriptionId(dose.getPrescriptionId())
        .prescriptionNcId(dose.getPrescriptionNcId())
        .prescribedById(dose.getPrescribedById())
        .prescribedByName(dose.getPrescribedByName())
        .patientId(dose.getPatientId())
        .patientRegId(dose.getPatientRegId())
        .admissionId(dose.getAdmissionId())
        .dosageId(dose.getDosageId())
        .dosageName(dose.getDosageName())
        .opdLookupDetailNcId(dose.getOpdLookupDetailNcId())
        .dosageQuantity(dose.getDosageQuantity())
        .duration(dose.getDuration())
        .durationUnitId(dose.getDurationUnitId())
        .durationUnitName(dose.getDurationUnitName())
        .itemQuantity(dose.getItemQuantity())
        .instructionId(dose.getInstructionId())
        .instructionName(dose.getInstructionName())
        .strength(dose.getStrength())
        .medicineNote(dose.getMedicineNote())
        .doseSequence(dose.getDoseSequence())
        .referenceId(dose.getReferenceId())
        .continueIndicator(dose.getContinueIndicator())
        .createdDate(dose.getCreatedDate())
        .lastModifiedDate(dose.getLastModifiedDate())
        .build();
  }
}
