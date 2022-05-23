package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.ItemDetailDto;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.dto.PrescriptionMedicineDto;
import co.egen.somch.opd.entity.PrescriptionMedicine;

import java.util.Objects;

public class PrescriptionMedicineTransform {
  public static PrescriptionMedicineDto preparePrescriptionMedicineDto(PrescriptionMedicine prescriptionMedicine, PrescriptionMedicineDto.PrescriptionMedicineDtoBuilder builderDto) {
    return builderDto
        .id(prescriptionMedicine.getId())
        .prescriptionNcId(prescriptionMedicine.getPrescriptionNcId())
        .prescriptionDto(Objects.nonNull(prescriptionMedicine.getPrescription()) ?
            PrescriptionTransform.preparePrescriptionDto(prescriptionMedicine.getPrescription(), PrescriptionDto.builder()) : null)
        .prescriptionId(prescriptionMedicine.getPrescriptionId())
        .admissionId(prescriptionMedicine.getAdmissionId())
        .itemDetailId(prescriptionMedicine.getItemDetailId())
        .itemDetailDto(Objects.nonNull(prescriptionMedicine.getItemDetail()) ?
            ItemDetailTransform.prepareItemDetailResponse(prescriptionMedicine.getItemDetail(), ItemDetailDto.builder()) : null)
        .itemName(prescriptionMedicine.getItemName())
        .packType(prescriptionMedicine.getPackType())
        .dosage(prescriptionMedicine.getDosage())
        .duration(prescriptionMedicine.getDuration())
        .brandId(prescriptionMedicine.getBrandId())
        .brandName(prescriptionMedicine.getBrandName())
        .inReportSerial(prescriptionMedicine.getInReportSerial())
        .quantity(prescriptionMedicine.getQuantity())
        .medicineComment(prescriptionMedicine.getMedicineComment())
        .relationWithMeal(prescriptionMedicine.getRelationWithMeal())
        .route(prescriptionMedicine.getRoute())
        .strength(prescriptionMedicine.getStrength())
        .continueIndicator(prescriptionMedicine.getContinueIndicator())
        .durationComment(prescriptionMedicine.getDurationComment())
        .durationMeasurementUnit(prescriptionMedicine.getDurationMeasurementUnit())
        .medicineDeliveryStatus(prescriptionMedicine.getMedicineDeliveryStatus())
        .mixMedicineIndicator(prescriptionMedicine.getMixMedicineIndicator())
        .mixMedicineGroup(prescriptionMedicine.getMixMedicineGroup())
        .doctorId(prescriptionMedicine.getDoctorId())
        .doctorName(prescriptionMedicine.getDoctorName())
        .nurseEntryIndicator(prescriptionMedicine.getNurseEntryIndicator())
        .nurseId(prescriptionMedicine.getNurseId())
        .nurseName(prescriptionMedicine.getNurseName())
        .singleMedicineQuantityIndicator(prescriptionMedicine.getSingleMedicineQuantityIndicator())
        .multiDoseIndicator(prescriptionMedicine.getMultiDoseIndicator())
        .additionalNote(prescriptionMedicine.getAdditionalNote())
        .mixMedGroupNo(prescriptionMedicine.getMixMedGroupNo())
        .mixMedGroupSequence(prescriptionMedicine.getMixMedGroupSequence())
        .otNoteType(prescriptionMedicine.getOtNoteType())
        .otRequestId(prescriptionMedicine.getOtRequestId())
        .createdDate(prescriptionMedicine.getCreatedDate())
        .lastModifiedDate(prescriptionMedicine.getLastModifiedDate())
        .build();
  }

  public static PrescriptionMedicine preparePrescriptionMedicine(PrescriptionMedicine.PrescriptionMedicineBuilder builder, PrescriptionMedicineDto prescriptionMedicineDto) {
    return builder
        .id(prescriptionMedicineDto.getId())
        .prescriptionNcId(prescriptionMedicineDto.getPrescriptionNcId())
        .prescriptionId(prescriptionMedicineDto.getPrescriptionId())
        .admissionId(prescriptionMedicineDto.getAdmissionId())
        .itemDetailId(prescriptionMedicineDto.getItemDetailId())
        .itemName(prescriptionMedicineDto.getItemName())
        .packType(prescriptionMedicineDto.getPackType())
        .dosage(prescriptionMedicineDto.getDosage())
        .duration(prescriptionMedicineDto.getDuration())
        .brandId(prescriptionMedicineDto.getBrandId())
        .brandName(prescriptionMedicineDto.getBrandName())
        .inReportSerial(prescriptionMedicineDto.getInReportSerial())
        .quantity(prescriptionMedicineDto.getQuantity())
        .medicineComment(prescriptionMedicineDto.getMedicineComment())
        .relationWithMeal(prescriptionMedicineDto.getRelationWithMeal())
        .route(prescriptionMedicineDto.getRoute())
        .strength(prescriptionMedicineDto.getStrength())
        .continueIndicator(prescriptionMedicineDto.getContinueIndicator())
        .durationComment(prescriptionMedicineDto.getDurationComment())
        .durationMeasurementUnit(prescriptionMedicineDto.getDurationMeasurementUnit())
        .medicineDeliveryStatus(prescriptionMedicineDto.getMedicineDeliveryStatus())
        .mixMedicineIndicator(prescriptionMedicineDto.getMixMedicineIndicator())
        .mixMedicineGroup(prescriptionMedicineDto.getMixMedicineGroup())
        .doctorId(prescriptionMedicineDto.getDoctorId())
        .doctorName(prescriptionMedicineDto.getDoctorName())
        .nurseEntryIndicator(prescriptionMedicineDto.getNurseEntryIndicator())
        .nurseId(prescriptionMedicineDto.getNurseId())
        .nurseName(prescriptionMedicineDto.getNurseName())
        .singleMedicineQuantityIndicator(prescriptionMedicineDto.getSingleMedicineQuantityIndicator())
        .multiDoseIndicator(prescriptionMedicineDto.getMultiDoseIndicator())
        .additionalNote(prescriptionMedicineDto.getAdditionalNote())
        .mixMedGroupNo(prescriptionMedicineDto.getMixMedGroupNo())
        .mixMedGroupSequence(prescriptionMedicineDto.getMixMedGroupSequence())
        .otNoteType(prescriptionMedicineDto.getOtNoteType())
        .otRequestId(prescriptionMedicineDto.getOtRequestId())
        .build();
  }
}
