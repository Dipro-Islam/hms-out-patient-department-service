package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateMedicationDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplateMedication;

public class PrescriptionTemplateMedicationTransform {
  public static PrescriptionTemplateMedication mapPrescriptionTemplateMedication(PrescriptionTemplate prescription, PrescriptionTemplateMedicationDto medicationDto) {
    return PrescriptionTemplateMedication.builder()
        .prescription(prescription)
        .prescriptionId(prescription.getId())
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .prescribedById(medicationDto.getPrescribedById())
        .prescribedByName(medicationDto.getPrescribedByName())
        .patientId(medicationDto.getPatientId())
        .patientRegId(medicationDto.getPatientRegId())
        .admissionId(medicationDto.getAdmissionId())
        .medicationType(medicationDto.getMedicationType())
        .itemId(medicationDto.getItemId())
        .itemName(medicationDto.getItemName())
        .opdLookupDetailNcId(medicationDto.getOpdLookupDetailNcId())
        .medicinePackTypeId(medicationDto.getMedicinePackTypeId())
        .medicinePackTypeName(medicationDto.getMedicinePackTypeName())
        .genericId(medicationDto.getGenericId())
        .genericName(medicationDto.getGenericName())
        .brandId(medicationDto.getBrandId())
        .brandName(medicationDto.getBrandName())
        .routeId(medicationDto.getRouteId())
        .routeName(medicationDto.getRouteName())
        .detailNote(medicationDto.getDetailNote())
        .medicationSequence(medicationDto.getMedicationSequence())
        .referenceId(medicationDto.getReferenceId())
        .alternateBrandId(medicationDto.getAlternateBrandId())
        .alternateBrandName(medicationDto.getAlternateBrandName())
        .build();
  }

  public static PrescriptionTemplateMedicationDto mapPrescriptionTemplateMedicationDto(PrescriptionTemplateMedication medication) {
    return PrescriptionTemplateMedicationDto.builder()
        .id(medication.getId())
        .prescriptionId(medication.getPrescriptionId())
        .prescriptionNcId(medication.getPrescriptionNcId())
        .prescribedById(medication.getPrescribedById())
        .prescribedByName(medication.getPrescribedByName())
        .patientId(medication.getPatientId())
        .patientRegId(medication.getPatientRegId())
        .admissionId(medication.getAdmissionId())
        .medicationType(medication.getMedicationType())
        .itemId(medication.getItemId())
        .itemName(medication.getItemName())
        .opdLookupDetailNcId(medication.getOpdLookupDetailNcId())
        .medicinePackTypeId(medication.getMedicinePackTypeId())
        .medicinePackTypeName(medication.getMedicinePackTypeName())
        .genericId(medication.getGenericId())
        .genericName(medication.getGenericName())
        .brandId(medication.getBrandId())
        .brandName(medication.getBrandName())
        .routeId(medication.getRouteId())
        .routeName(medication.getRouteName())
        .detailNote(medication.getDetailNote())
        .medicationSequence(medication.getMedicationSequence())
        .referenceId(medication.getReferenceId())
        .alternateBrandId(medication.getAlternateBrandId())
        .alternateBrandName(medication.getAlternateBrandName())
        .createdDate(medication.getCreatedDate())
        .lastModifiedDate(medication.getLastModifiedDate())
        .build();
  }
}
