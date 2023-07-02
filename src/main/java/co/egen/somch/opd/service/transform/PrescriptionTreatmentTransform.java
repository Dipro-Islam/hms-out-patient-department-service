package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionTreatmentDto;
import co.egen.somch.common.dto.pharmacy_service.InventoryItemDto;
import co.egen.somch.common.dto.pharmacy_service.MedicineDeliveryDetailDto;
import co.egen.somch.common.dto.pharmacy_service.MedicineDeliveryDto;
import co.egen.somch.common.dto.pharmacy_service.StoreDto;
import co.egen.somch.common.enums.pharmacy_service.DeliveryStatusEnum;
import co.egen.somch.common.enums.pharmacy_service.PackTypeEnum;
import co.egen.somch.opd.entity.Prescription;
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
            .treatmentSerial(prescriptionTreatment.getTreatmentSerial())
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
            .admissionNcId(prescriptionTreatment.getAdmissionNcId())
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
            .instructionName(prescriptionTreatment.getInstructionName())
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
            .createdDate(prescriptionTreatment.getCreatedDate())
            .build();

    return prescriptionTreatmentDto;
  }

  public static PrescriptionTreatment toPrescriptionTreatment(Prescription prescription,PrescriptionTreatmentDto prescriptionTreatmentDto) {

    PrescriptionTreatment prescriptionTreatment = PrescriptionTreatment.builder()
            .id(prescriptionTreatmentDto.getId())
            .treatmentSerial(prescriptionTreatmentDto.getTreatmentSerial())
            .medicationTypeKey(prescriptionTreatmentDto.getMedicationTypeKey())
            .multiMedicationRefId(prescriptionTreatmentDto.getMultiMedicationRefId())
            .multiDoseRefId(prescriptionTreatmentDto.getMultiDoseRefId())

            .prescription(new Prescription().setId(prescription.getId()))
            //.prescriptionId(prescription.getId())
            .prescriptionNcId(prescription.getPrescriptionNcId())
            .prescribedById(prescription.getPrescribedById())
            .prescribedByName(prescription.getPrescribedByName())
            .patientId(prescription.getPatientId())
            .patientRegId(prescription.getPatientRegId())
            .admissionId(prescriptionTreatmentDto.getAdmissionId())
            .admissionNcId(prescriptionTreatmentDto.getAdmissionNcId())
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
            .instructionName(prescriptionTreatmentDto.getInstructionName())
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
    return prescriptionTreatmentList.stream()
            .map(prescriptionTreatment -> toPrescriptionTreatmentDto(prescriptionTreatment))
            .collect(Collectors.toList());
  }

  public static List<PrescriptionTreatment> toPrescriptionTreatmentList(Prescription prescription,List<PrescriptionTreatmentDto> prescriptionTreatmentDtoList) {
    return prescriptionTreatmentDtoList.parallelStream().map(e-> toPrescriptionTreatment(prescription,e)).collect(Collectors.toList());
  }

  public static MedicineDeliveryDetailDto toMedicineDeliveryDetailDto(Prescription prescription,PrescriptionTreatmentDto prescriptionTreatmentDto){
    return new MedicineDeliveryDetailDto()
            .setMedicationTypeEnumKey(prescriptionTreatmentDto.getMedicationTypeKey())
            .setPrescriptionId(prescription.getId())
            .setPrescriptionNcId(prescription.getPrescriptionNcId())
            .setPrescribedById(prescription.getPrescribedById())
            .setPrescribedByName(prescription.getPrescribedByName())
            .setPatientId(prescription.getPatientId())
            .setPatientRegId(prescription.getPatientRegId())
            .setAdmissionId(prescriptionTreatmentDto.getAdmissionId())
            .setPackTypeEnumKey(prescriptionTreatmentDto.getPackTypeEnumKey())
            .setPackTypeEnumValue(prescriptionTreatmentDto.getPackTypeEnumValue())
            .setGenericId(prescriptionTreatmentDto.getGenericId())
            .setGenericName(prescriptionTreatmentDto.getGenericName())
            .setMedicineDto(new InventoryItemDto(prescriptionTreatmentDto.getMedicineId()))
            .setMedicineId(prescriptionTreatmentDto.getMedicineId())
            .setMedicineName(prescriptionTreatmentDto.getMedicineName())
            .setRouteId(prescriptionTreatmentDto.getRouteId())
            .setRouteName(prescriptionTreatmentDto.getRouteName())
            .setDetailNote(prescriptionTreatmentDto.getDetailNote())
            .setMedicationSequence(prescriptionTreatmentDto.getMedicationSequence())
            .setDoseId(prescriptionTreatmentDto.getDoseId())
            .setDoseName(prescriptionTreatmentDto.getDoseName())
            .setNumberOfDose(prescriptionTreatmentDto.getNumberOfDose())
            .setDoseQuantity(prescriptionTreatmentDto.getDoseQuantity())
            .setDuration(prescriptionTreatmentDto.getDuration())
            .setDurationUnitId(prescriptionTreatmentDto.getDurationUnitId())
            .setDurationUnitName(prescriptionTreatmentDto.getDurationUnitName())
            .setTotalMedicine(prescriptionTreatmentDto.getTotalMedicine())
            .setInstructionId(prescriptionTreatmentDto.getInstructionId())
            .setInstructionName(prescriptionTreatmentDto.getInstructionName())
            .setStrength(prescriptionTreatmentDto.getStrength())
            .setMedicineNote(prescriptionTreatmentDto.getMedicineNote())
            .setDoseSequence(prescriptionTreatmentDto.getDoseSequence())
            .setContinueIndicator(prescriptionTreatmentDto.getContinueIndicator())
            ;
  }



}
