package co.egen.somch.opd.service.transform;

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

  public static void preparePrescriptionMedicine(PrescriptionMedicine prescriptionMedicine, PrescriptionMedicineDto prescriptionMedicineDto) {
    prescriptionMedicine.setPrescriptionNcId(prescriptionMedicineDto.getPrescriptionNcId());
    prescriptionMedicine.setPrescriptionId(prescriptionMedicineDto.getPrescriptionId());
    prescriptionMedicine.setAdmissionId(prescriptionMedicineDto.getAdmissionId());
    prescriptionMedicine.setItemDetailId(prescriptionMedicineDto.getItemDetailId());
    prescriptionMedicine.setItemName(prescriptionMedicineDto.getItemName());
    prescriptionMedicine.setPackType(prescriptionMedicineDto.getPackType());
    prescriptionMedicine.setDosage(prescriptionMedicineDto.getDosage());
    prescriptionMedicine.setDuration(prescriptionMedicineDto.getDuration());
    prescriptionMedicine.setBrandId(prescriptionMedicineDto.getBrandId());
    prescriptionMedicine.setBrandName(prescriptionMedicineDto.getBrandName());
    prescriptionMedicine.setInReportSerial(prescriptionMedicineDto.getInReportSerial());
    prescriptionMedicine.setQuantity(prescriptionMedicineDto.getQuantity());
    prescriptionMedicine.setMedicineComment(prescriptionMedicineDto.getMedicineComment());
    prescriptionMedicine.setRelationWithMeal(prescriptionMedicineDto.getRelationWithMeal());
    prescriptionMedicine.setRoute(prescriptionMedicineDto.getRoute());
    prescriptionMedicine.setStrength(prescriptionMedicineDto.getStrength());
    prescriptionMedicine.setContinueIndicator(prescriptionMedicineDto.getContinueIndicator());
    prescriptionMedicine.setDurationComment(prescriptionMedicineDto.getDurationComment());
    prescriptionMedicine.setDurationMeasurementUnit(prescriptionMedicineDto.getDurationMeasurementUnit());
    prescriptionMedicine.setMedicineDeliveryStatus(prescriptionMedicineDto.getMedicineDeliveryStatus());
    prescriptionMedicine.setMixMedicineIndicator(prescriptionMedicineDto.getMixMedicineIndicator());
    prescriptionMedicine.setMixMedicineGroup(prescriptionMedicineDto.getMixMedicineGroup());
    prescriptionMedicine.setDoctorId(prescriptionMedicineDto.getDoctorId());
    prescriptionMedicine.setDoctorName(prescriptionMedicineDto.getDoctorName());
    prescriptionMedicine.setNurseEntryIndicator(prescriptionMedicineDto.getNurseEntryIndicator());
    prescriptionMedicine.setNurseId(prescriptionMedicineDto.getNurseId());
    prescriptionMedicine.setNurseName(prescriptionMedicineDto.getNurseName());
    prescriptionMedicine.setSingleMedicineQuantityIndicator(prescriptionMedicineDto.getSingleMedicineQuantityIndicator());
    prescriptionMedicine.setMultiDoseIndicator(prescriptionMedicineDto.getMultiDoseIndicator());
    prescriptionMedicine.setAdditionalNote(prescriptionMedicineDto.getAdditionalNote());
    prescriptionMedicine.setMixMedGroupNo(prescriptionMedicineDto.getMixMedGroupNo());
    prescriptionMedicine.setMixMedGroupSequence(prescriptionMedicineDto.getMixMedGroupSequence());
    prescriptionMedicine.setOtNoteType(prescriptionMedicineDto.getOtNoteType());
    prescriptionMedicine.setOtRequestId(prescriptionMedicineDto.getOtRequestId());
  }
}
