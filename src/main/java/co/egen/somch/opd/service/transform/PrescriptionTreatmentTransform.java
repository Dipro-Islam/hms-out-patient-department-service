package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionTreatmentDto;
import co.egen.somch.common.dto.pharmacy_service.InventoryItemDto;
import co.egen.somch.common.dto.pharmacy_service.MedicineDeliveryDetailDto;
import co.egen.somch.common.dto.pharmacy_service.MedicineDeliveryDto;
import co.egen.somch.common.dto.pharmacy_service.StoreDto;
import co.egen.somch.common.enums.pharmacy_service.DeliveryStatusEnum;
import co.egen.somch.common.enums.pharmacy_service.PackTypeEnum;
import co.egen.somch.opd.entity.PrescriptionTreatment;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;


public class PrescriptionTreatmentTransform {


  public static PrescriptionTreatmentDto toPrescriptionTreatmentDto(PrescriptionTreatment prescriptionTreatment) {

    PrescriptionTreatmentDto prescriptionTreatmentDto = PrescriptionTreatmentDto.builder()
      .id(prescriptionTreatment.getId())
      .medicationTypeKey(prescriptionTreatment.getMedicationTypeKey())
      .multiMedicationRefId(prescriptionTreatment.getMultiMedicationRefId())
      .multiDoseRefId(prescriptionTreatment.getMultiDoseRefId())
      .prescriptionId(prescriptionTreatment.getPrescriptionId())
      .prescriptionNcId(prescriptionTreatment.getPrescriptionNcId())
      .prescribedById(prescriptionTreatment.getPrescribedById())
      .prescribedByName(prescriptionTreatment.getPrescribedByName())
      .patientId(prescriptionTreatment.getPatientId())
      .patientRegId(prescriptionTreatment.getPatientRegId())
      .admissionId(prescriptionTreatment.getAdmissionId())
      .packTypeEnumKey(prescriptionTreatment.getPackTypeEnumKey())
      .packTypeEnumValue(prescriptionTreatment.getPackTypeEnumValue())

      .genericId(prescriptionTreatment.getGenericId())
      .genericName(prescriptionTreatment.getGenericName())
      .medicineId(prescriptionTreatment.getMedicineId())
      .medicineName(prescriptionTreatment.getMedicineName())
      .routeId(prescriptionTreatment.getRouteId())
      .routeName(prescriptionTreatment.getRouteName())
      .detailNote(prescriptionTreatment.getDetailNote())
      .medicationSequence(prescriptionTreatment.getMedicationSequence())

      .doseId(prescriptionTreatment.getDoseId())
      .doseName(prescriptionTreatment.getDoseName())
      .numberOfDose(prescriptionTreatment.getNumberOfDose())
      .doseQuantity(prescriptionTreatment.getDoseQuantity())
      .duration(prescriptionTreatment.getDuration())
      .durationUnitId(prescriptionTreatment.getDurationUnitId())
      .durationUnitName(prescriptionTreatment.getDurationUnitName())
      .totalMedicine(prescriptionTreatment.getTotalMedicine())
      .instructionId(prescriptionTreatment.getInstructionId())
      .durationUnitName(prescriptionTreatment.getDurationUnitName())
      .strength(prescriptionTreatment.getStrength())
      .medicineNote(prescriptionTreatment.getMedicineNote())
      .doseSequence(prescriptionTreatment.getDoseSequence())
      .continueIndicator(prescriptionTreatment.getContinueIndicator())
      .replaceMedicineId(prescriptionTreatment.getReplaceMedicineId())
      .replaceMedicineName(prescriptionTreatment.getReplaceMedicineName())
      .givenTotalMedicine(prescriptionTreatment.getGivenTotalMedicine())
      .givenTotalMedicineForReplace(prescriptionTreatment.getGivenTotalMedicineForReplace())
      .replaceMedicineGivenBy(prescriptionTreatment.getReplaceMedicineGivenBy())
      .enabled(prescriptionTreatment.getEnabled())
      .build();

    return prescriptionTreatmentDto;
  }

  public static PrescriptionTreatment toPrescriptionTreatment(PrescriptionTreatmentDto prescriptionTreatmentDto) {

    PrescriptionTreatment prescriptionTreatment = PrescriptionTreatment.builder()
      .id(prescriptionTreatmentDto.getId())
      .medicationTypeKey(prescriptionTreatmentDto.getMedicationTypeKey())
      .multiMedicationRefId(prescriptionTreatmentDto.getMultiMedicationRefId())
      .multiDoseRefId(prescriptionTreatmentDto.getMultiDoseRefId())

      .prescriptionId(prescriptionTreatmentDto.getPrescriptionId())
      .prescriptionNcId(prescriptionTreatmentDto.getPrescriptionNcId())
      .prescribedById(prescriptionTreatmentDto.getPrescribedById())
      .prescribedByName(prescriptionTreatmentDto.getPrescribedByName())
      .patientId(prescriptionTreatmentDto.getPatientId())
      .patientRegId(prescriptionTreatmentDto.getPatientRegId())
      .admissionId(prescriptionTreatmentDto.getAdmissionId())
      .packTypeEnumKey(prescriptionTreatmentDto.getPackTypeEnumKey())
      .packTypeEnumValue(prescriptionTreatmentDto.getPackTypeEnumValue())

      .genericId(prescriptionTreatmentDto.getGenericId())
      .genericName(prescriptionTreatmentDto.getGenericName())
      .medicineId(prescriptionTreatmentDto.getMedicineId())
      .medicineName(prescriptionTreatmentDto.getMedicineName())
      .routeId(prescriptionTreatmentDto.getRouteId())
      .routeName(prescriptionTreatmentDto.getRouteName())
      .detailNote(prescriptionTreatmentDto.getDetailNote())
      .medicationSequence(prescriptionTreatmentDto.getMedicationSequence())

      .doseId(prescriptionTreatmentDto.getDoseId())
      .doseName(prescriptionTreatmentDto.getDoseName())
      .numberOfDose(prescriptionTreatmentDto.getNumberOfDose())
      .doseQuantity(prescriptionTreatmentDto.getDoseQuantity())
      .duration(prescriptionTreatmentDto.getDuration())
      .durationUnitId(prescriptionTreatmentDto.getDurationUnitId())
      .durationUnitName(prescriptionTreatmentDto.getDurationUnitName())
      .totalMedicine(prescriptionTreatmentDto.getTotalMedicine())
      .instructionId(prescriptionTreatmentDto.getInstructionId())
      .durationUnitName(prescriptionTreatmentDto.getDurationUnitName())
      .strength(prescriptionTreatmentDto.getStrength())
      .medicineNote(prescriptionTreatmentDto.getMedicineNote())
      .doseSequence(prescriptionTreatmentDto.getDoseSequence())
      .continueIndicator(prescriptionTreatmentDto.getContinueIndicator())

      .replaceMedicineId(prescriptionTreatmentDto.getReplaceMedicineId())
      .replaceMedicineName(prescriptionTreatmentDto.getReplaceMedicineName())
      .givenTotalMedicine(prescriptionTreatmentDto.getGivenTotalMedicine())
      .givenTotalMedicineForReplace(prescriptionTreatmentDto.getGivenTotalMedicineForReplace())
      .replaceMedicineGivenBy(prescriptionTreatmentDto.getReplaceMedicineGivenBy())
      .build();

    prescriptionTreatment.setEnabled(prescriptionTreatmentDto.getEnabled());

    return prescriptionTreatment;
  }

  public static List<PrescriptionTreatmentDto> toPrescriptionTreatmentDtoList(List<PrescriptionTreatment> prescriptionTreatmentList) {
    return prescriptionTreatmentList.parallelStream().map(PrescriptionTreatmentTransform::toPrescriptionTreatmentDto).collect(Collectors.toList());
  }

  public static List<PrescriptionTreatment> toPrescriptionTreatmentList(List<PrescriptionTreatmentDto> prescriptionTreatmentDtoList) {
    return prescriptionTreatmentDtoList.parallelStream().map(PrescriptionTreatmentTransform::toPrescriptionTreatment).collect(Collectors.toList());
  }

  public static MedicineDeliveryDetailDto toMedicineDeliveryDetailDto(PrescriptionTreatment prescriptionTreatment){
    return new MedicineDeliveryDetailDto()
      .setMedicationTypeKey(prescriptionTreatment.getMedicationTypeKey())
      .setPrescriptionId(prescriptionTreatment.getPrescriptionId())
      .setPrescriptionNcId(prescriptionTreatment.getPrescriptionNcId())
      .setPrescribedById(prescriptionTreatment.getPrescribedById())
      .setPrescribedByName(prescriptionTreatment.getPrescribedByName())
      .setPatientId(prescriptionTreatment.getPatientId())
      .setPatientRegId(prescriptionTreatment.getPatientRegId())
      .setAdmissionId(prescriptionTreatment.getAdmissionId())
      .setPackTypeEnumKey(prescriptionTreatment.getPackTypeEnumKey())
      .setPackTypeEnumValue(prescriptionTreatment.getPackTypeEnumValue())
      .setGenericId(prescriptionTreatment.getGenericId())
      .setGenericName(prescriptionTreatment.getGenericName())
      .setMedicineDto(new InventoryItemDto(prescriptionTreatment.getMedicineId()))
      .setMedicineId(prescriptionTreatment.getMedicineId())
      .setMedicineName(prescriptionTreatment.getMedicineName())
      .setRouteId(prescriptionTreatment.getRouteId())
      .setRouteName(prescriptionTreatment.getRouteName())
      .setDetailNote(prescriptionTreatment.getDetailNote())
      .setMedicationSequence(prescriptionTreatment.getMedicationSequence())
      .setDoseId(prescriptionTreatment.getDoseId())
      .setDoseName(prescriptionTreatment.getDoseName())
      .setNumberOfDose(prescriptionTreatment.getNumberOfDose())
      .setDoseQuantity(prescriptionTreatment.getDoseQuantity())
      .setDuration(prescriptionTreatment.getDuration())
      .setDurationUnitId(prescriptionTreatment.getDurationUnitId())
      .setDurationUnitName(prescriptionTreatment.getDurationUnitName())
      .setTotalMedicine(prescriptionTreatment.getTotalMedicine())
      .setInstructionId(prescriptionTreatment.getInstructionId())
      .setInstructionName(prescriptionTreatment.getInstructionName())
      .setStrength(prescriptionTreatment.getStrength())
      .setMedicineNote(prescriptionTreatment.getMedicineNote())
      .setDoseSequence(prescriptionTreatment.getDoseSequence())
      .setContinueIndicator(prescriptionTreatment.getContinueIndicator())
      ;
  }



}
