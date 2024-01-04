package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateProcedureDto;
import co.egen.somch.common.dto.opd_service.PrescriptionTemplateTreatmentDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplateProcedure;
import co.egen.somch.opd.entity.PrescriptionTemplateTreatment;

import java.util.List;
import java.util.stream.Collectors;

public class PrescriptionTemplateTreatmentTransform {


  public static List<PrescriptionTemplateTreatment> mapPrescriptionTemplateTreatmentList(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateTreatmentDto> prescriptionTemplateTreatmentDtoList) {

    return prescriptionTemplateTreatmentDtoList.stream()
            .map(prescriptionTemplateTreatmentDto -> mapPrescriptionTemplateTreatment(prescriptionTemplate, prescriptionTemplateTreatmentDto))
            .collect(Collectors.toList());
  }

  public static PrescriptionTemplateTreatment mapPrescriptionTemplateTreatment(PrescriptionTemplate prescriptionTemplate, PrescriptionTemplateTreatmentDto prescriptionTemplateTreatmentDto) {
    PrescriptionTemplateTreatment prescriptionTemplateTreatment = PrescriptionTemplateTreatment.builder()
            .id(prescriptionTemplateTreatmentDto.getId())
            .treatmentSerial(prescriptionTemplateTreatmentDto.getTreatmentSerial())
            .prescriptionTemplate(prescriptionTemplate)
            .prescriptionTemplateId(prescriptionTemplateTreatmentDto.getPrescriptionTemplateId())
            .medicationTypeKey(prescriptionTemplateTreatmentDto.getMedicationTypeKey())
            .multiMedicationRefId(prescriptionTemplateTreatmentDto.getMultiMedicationRefId())
            .multiDoseRefId(prescriptionTemplateTreatmentDto.getMultiDoseRefId())
            .packTypeEnumKey(prescriptionTemplateTreatmentDto.getPackTypeEnumKey())
            .packTypeEnumValue(prescriptionTemplateTreatmentDto.getPackTypeEnumValue())
            .genericId(prescriptionTemplateTreatmentDto.getGenericId())
            .genericName(prescriptionTemplateTreatmentDto.getGenericName())
            .medicineId(prescriptionTemplateTreatmentDto.getMedicineId())
            .medicineName(prescriptionTemplateTreatmentDto.getMedicineName())
            .routeId(prescriptionTemplateTreatmentDto.getRouteId())
            .routeName(prescriptionTemplateTreatmentDto.getRouteName())

            .medicationSequence(prescriptionTemplateTreatmentDto.getMedicationSequence())
            .doseId(prescriptionTemplateTreatmentDto.getDoseId())
            .doseName(prescriptionTemplateTreatmentDto.getDoseName())
            .numberOfDose(prescriptionTemplateTreatmentDto.getNumberOfDose())
            .doseQuantity(prescriptionTemplateTreatmentDto.getDoseQuantity())
            .duration(prescriptionTemplateTreatmentDto.getDuration())
            .durationUnitId(prescriptionTemplateTreatmentDto.getDurationUnitId())
            .durationUnitName(prescriptionTemplateTreatmentDto.getDurationUnitName())
            .totalMedicine(prescriptionTemplateTreatmentDto.getTotalMedicine())
            .instructionId(prescriptionTemplateTreatmentDto.getInstructionId())
            .instructionName(prescriptionTemplateTreatmentDto.getInstructionName())
            .strength(prescriptionTemplateTreatmentDto.getStrength())
            .medicineNote(prescriptionTemplateTreatmentDto.getMedicineNote())
            .doseSequence(prescriptionTemplateTreatmentDto.getDoseSequence())
            .continueIndicator(prescriptionTemplateTreatmentDto.getContinueIndicator())
            .build();
    prescriptionTemplateTreatment.setEnabled(prescriptionTemplateTreatmentDto.getEnabled());

    return prescriptionTemplateTreatment;
  }

  public static List<PrescriptionTemplateTreatmentDto> mapPrescriptionTemplateTreatmentDtoList(List<PrescriptionTemplateTreatment> prescriptionTemplateTreatmentList) {
    return prescriptionTemplateTreatmentList.stream()
            .map(prescriptionTemplateTreatment -> mapPrescriptionTemplateTreatmentDto(prescriptionTemplateTreatment))
            .collect(Collectors.toList());
  }

  public static PrescriptionTemplateTreatmentDto mapPrescriptionTemplateTreatmentDto(PrescriptionTemplateTreatment prescriptionTemplateTreatment) {
    PrescriptionTemplateTreatmentDto prescriptionTemplateTreatmentDto = PrescriptionTemplateTreatmentDto.builder()
            .id(prescriptionTemplateTreatment.getId())
            .treatmentSerial(prescriptionTemplateTreatment.getTreatmentSerial())
           // .prescriptionTemplate(prescriptionTemplate)
            .prescriptionTemplateId(prescriptionTemplateTreatment.getPrescriptionTemplateId())
            .medicationTypeKey(prescriptionTemplateTreatment.getMedicationTypeKey())
            .multiMedicationRefId(prescriptionTemplateTreatment.getMultiMedicationRefId())
            .multiDoseRefId(prescriptionTemplateTreatment.getMultiDoseRefId())
            .packTypeEnumKey(prescriptionTemplateTreatment.getPackTypeEnumKey())
            .packTypeEnumValue(prescriptionTemplateTreatment.getPackTypeEnumValue())
            .genericId(prescriptionTemplateTreatment.getGenericId())
            .genericName(prescriptionTemplateTreatment.getGenericName())
            .medicineId(prescriptionTemplateTreatment.getMedicineId())
            .medicineName(prescriptionTemplateTreatment.getMedicineName())
            .routeId(prescriptionTemplateTreatment.getRouteId())
            .routeName(prescriptionTemplateTreatment.getRouteName())

            .medicationSequence(prescriptionTemplateTreatment.getMedicationSequence())
            .doseId(prescriptionTemplateTreatment.getDoseId())
            .doseName(prescriptionTemplateTreatment.getDoseName())
            .numberOfDose(prescriptionTemplateTreatment.getNumberOfDose())
            .doseQuantity(prescriptionTemplateTreatment.getDoseQuantity())
            .duration(prescriptionTemplateTreatment.getDuration())
            .durationUnitId(prescriptionTemplateTreatment.getDurationUnitId())
            .durationUnitName(prescriptionTemplateTreatment.getDurationUnitName())
            .totalMedicine(prescriptionTemplateTreatment.getTotalMedicine())
            .instructionId(prescriptionTemplateTreatment.getInstructionId())
            .instructionName(prescriptionTemplateTreatment.getInstructionName())
            .strength(prescriptionTemplateTreatment.getStrength())
            .medicineNote(prescriptionTemplateTreatment.getMedicineNote())
            .doseSequence(prescriptionTemplateTreatment.getDoseSequence())
            .continueIndicator(prescriptionTemplateTreatment.getContinueIndicator())
            .build();
    prescriptionTemplateTreatmentDto.setEnabled(prescriptionTemplateTreatment.getEnabled());

    return prescriptionTemplateTreatmentDto;
  }


}
