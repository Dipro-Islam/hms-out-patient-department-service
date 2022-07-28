package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionMedicationDto;
import co.egen.somch.common.dto.opd_service.request_response.PrescriptionMedicationReplaceDto;
import co.egen.somch.common.dto.opd_service.request_response.PrescriptionMedicationReplaceRequestResponseDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionMedication;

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
}
