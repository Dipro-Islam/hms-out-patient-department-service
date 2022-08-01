package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateMedicationDoseDto;
import co.egen.somch.common.enums.opd_service.MedicationType;
import co.egen.somch.opd.entity.PrescriptionTemplateDose;
import co.egen.somch.opd.entity.PrescriptionTemplateMedication;
import co.egen.somch.opd.entity.PrescriptionTemplateMedicationDose;

import java.util.List;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.transform.PrescriptionTemplateDoseTransform.mapPrescriptionTemplateDoseDto;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateMedicationTransform.mapPrescriptionTemplateMedicationDto;

public class PrescriptionTemplateMedicationDoseTransform {
  public static PrescriptionTemplateMedicationDose mapPrescriptionTemplateMedicationDose(PrescriptionTemplateMedication medication, PrescriptionTemplateDose dose, MedicationType medicationType) {
    return PrescriptionTemplateMedicationDose.builder()
        .prescriptionTemplateDose(dose)
        .prescriptionTemplateMedication(medication)
        .referenceId(medication.getReferenceId())
        .prescriptionTemplateId(medication.getPrescriptionTemplateId())
        .medicationType(medicationType)
        .build();
  }

  public static PrescriptionTemplateMedicationDoseDto mapPrescriptionTemplateMedicationDoseDto(PrescriptionTemplateMedicationDose medicationDose) {
    return PrescriptionTemplateMedicationDoseDto.builder()
        .id(medicationDose.getId())
        .prescriptionTemplateDoseId(medicationDose.getPrescriptionTemplateDoseId())
        .prescriptionTemplateMedicationDto(mapPrescriptionTemplateMedicationDto(medicationDose.getPrescriptionTemplateMedication()))
        .prescriptionTemplateMedicationId(medicationDose.getPrescriptionTemplateMedicationId())
        .prescriptionTemplateDoseDto(mapPrescriptionTemplateDoseDto(medicationDose.getPrescriptionTemplateDose()))
        .referenceId(medicationDose.getReferenceId())
        .prescriptionTemplateId(medicationDose.getPrescriptionTemplateId())
        .medicationType(medicationDose.getMedicationType())
        .build();
  }

  public static List<PrescriptionTemplateMedicationDoseDto> mapPrescriptionTemplateMedicationDoseDtoList(List<PrescriptionTemplateMedicationDose> prescriptionTemplateMedicationDoseList) {
    return prescriptionTemplateMedicationDoseList.stream().map(medicationDose -> mapPrescriptionTemplateMedicationDoseDto(medicationDose)).collect(Collectors.toList());
  }
}
