package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionDoseDto;
import co.egen.somch.common.dto.opd_service.PrescriptionMedicationDto;
import co.egen.somch.common.dto.opd_service.request_response.PrescriptionMedicationReplaceDto;
import co.egen.somch.common.dto.opd_service.request_response.PrescriptionMedicationReplaceRequestResponseDto;
import co.egen.somch.opd.controller.response_dto.PrescriptionMedicationQuantityDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionMedication;

import java.util.List;

public class PrescriptionMedicationTransform {
  public static PrescriptionMedication mapPrescriptionMedication(Prescription prescription, PrescriptionMedicationDto medicationDto) {
    return PrescriptionMedication.builder()
        .prescription(prescription)
        .prescriptionId(prescription.getId())
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .prescribedById(medicationDto.getPrescribedById())
        .prescribedByName(medicationDto.getPrescribedByName())
        .patientId(medicationDto.getPatientId())
        .patientRegId(medicationDto.getPatientRegId())
        .admissionId(medicationDto.getAdmissionId())
        .medicationType(medicationDto.getMedicationType())
        .medicinePackTypeId(medicationDto.getMedicinePackTypeId())
        .medicinePackTypeName(medicationDto.getMedicinePackTypeName())
        .genericId(medicationDto.getGenericId())
        .genericName(medicationDto.getGenericName())
        .medicineId(medicationDto.getMedicineId())
        .medicineName(medicationDto.getMedicineName())
            .totalMedicineQuantity(medicationDto.getTotalMedicineQuantity())
            .givenMedicineQuantity(medicationDto.getGivenMedicineQuantity())
            .replaceMedicineId(medicationDto.getReplaceMedicineId())
            .replaceMedicineName(medicationDto.getReplaceMedicineName())
            .givenReplaceMedicineQuantity(medicationDto.getGivenReplaceMedicineQuantity())
        .routeId(medicationDto.getRouteId())
        .routeName(medicationDto.getRouteName())
        .detailNote(medicationDto.getDetailNote())
        .medicationSequence(medicationDto.getMedicationSequence())
        .referenceId(medicationDto.getReferenceId())
        .replaceMedicineId(medicationDto.getReplaceMedicineId())
        .replaceMedicineName(medicationDto.getReplaceMedicineName())
        .build();
  }

  public static PrescriptionMedicationDto mapPrescriptionMedicationDto(PrescriptionMedication medication) {
    return PrescriptionMedicationDto.builder()
        .id(medication.getId())
        .prescriptionId(medication.getPrescriptionId())
        .prescriptionNcId(medication.getPrescriptionNcId())
        .prescribedById(medication.getPrescribedById())
        .prescribedByName(medication.getPrescribedByName())
        .patientId(medication.getPatientId())
        .patientRegId(medication.getPatientRegId())
        .admissionId(medication.getAdmissionId())
        .medicationType(medication.getMedicationType())
        .medicinePackTypeId(medication.getMedicinePackTypeId())
        .medicinePackTypeName(medication.getMedicinePackTypeName())
        .genericId(medication.getGenericId())
        .genericName(medication.getGenericName())
        .medicineId(medication.getMedicineId())
        .medicineName(medication.getMedicineName())
        .totalMedicineQuantity(medication.getTotalMedicineQuantity())
        .givenMedicineQuantity(medication.getGivenMedicineQuantity())
        .routeId(medication.getRouteId())
        .routeName(medication.getRouteName())
        .detailNote(medication.getDetailNote())
        .medicationSequence(medication.getMedicationSequence())
        .referenceId(medication.getReferenceId())
        .replaceMedicineId(medication.getReplaceMedicineId())
        .replaceMedicineName(medication.getReplaceMedicineName())
        .givenReplaceMedicineQuantity(medication.getGivenReplaceMedicineQuantity())
        .createdDate(medication.getCreatedDate())
        .lastModifiedDate(medication.getLastModifiedDate())
        .build();
  }

  public static PrescriptionMedicationReplaceDto mapPrescriptionMedicationReplaceRequestResponseDto(PrescriptionMedication medication) {
    return PrescriptionMedicationReplaceDto.builder()
            .medicationId(medication.getId())
            .prescriptionId(medication.getPrescriptionId())
            .prescriptionNcId(medication.getPrescriptionNcId())
            .replaceMedicineId(medication.getReplaceMedicineId())
            .replaceMedicineName(medication.getReplaceMedicineName())
            .givenReplaceMedicineQuantity(medication.getGivenReplaceMedicineQuantity())
            .givenMedicineQuantity(medication.getGivenMedicineQuantity())
            .replaceMedicineGivenBy(medication.getReplaceMedicineGivenBy())
            .build();
  }

  public static void mapPrescriptionMedicationQuantityDto(PrescriptionMedication medication, PrescriptionMedicationQuantityDto prescriptionMedicationQuantityDto, List<PrescriptionDoseDto> prescriptionDoseDtoList){
    prescriptionMedicationQuantityDto.setId(medication.getId());
    prescriptionMedicationQuantityDto.setPrescriptionId(medication.getPrescriptionId());
    prescriptionMedicationQuantityDto.setPrescriptionNcId(medication.getPrescriptionNcId());
    prescriptionMedicationQuantityDto.setPrescribedById(medication.getPrescribedById());
    prescriptionMedicationQuantityDto.setPrescribedByName(medication.getPrescribedByName());
    prescriptionMedicationQuantityDto.setPatientId(medication.getPatientId());
    prescriptionMedicationQuantityDto.setPatientRegId(medication.getPatientRegId());
    prescriptionMedicationQuantityDto.setAdmissionId(medication.getAdmissionId());
    prescriptionMedicationQuantityDto.setMedicationType(medication.getMedicationType());
    prescriptionMedicationQuantityDto.setMedicinePackTypeId(medication.getMedicinePackTypeId());
    prescriptionMedicationQuantityDto.setMedicinePackTypeName(medication.getMedicinePackTypeName());
    prescriptionMedicationQuantityDto.setGenericId(medication.getGenericId());
    prescriptionMedicationQuantityDto.setGenericName(medication.getGenericName());
    prescriptionMedicationQuantityDto.setMedicineId(medication.getMedicineId());
    prescriptionMedicationQuantityDto.setMedicineName(medication.getMedicineName());
    prescriptionMedicationQuantityDto.setTotalMedicineQuantity(medication.getTotalMedicineQuantity());
    prescriptionMedicationQuantityDto.setGivenMedicineQuantity(medication.getGivenMedicineQuantity());
    prescriptionMedicationQuantityDto.setReplaceMedicineId(medication.getReplaceMedicineId());
    prescriptionMedicationQuantityDto.setReplaceMedicineName(medication.getReplaceMedicineName());
    prescriptionMedicationQuantityDto.setGivenReplaceMedicineQuantity(medication.getGivenReplaceMedicineQuantity());
    prescriptionMedicationQuantityDto.setRouteId(medication.getRouteId());
    prescriptionMedicationQuantityDto.setRouteName(medication.getRouteName());
    prescriptionMedicationQuantityDto.setDetailNote(medication.getDetailNote());
    prescriptionMedicationQuantityDto.setMedicationSequence(medication.getMedicationSequence());
    prescriptionMedicationQuantityDto.setReferenceId(medication.getReferenceId());
    prescriptionMedicationQuantityDto.setPrescriptionDoseDtoList(prescriptionDoseDtoList);
  }
}
