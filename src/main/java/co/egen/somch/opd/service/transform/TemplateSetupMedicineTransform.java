package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.TemplateSetupMedicineDto;
import co.egen.somch.opd.entity.TemplateSetupMedicine;

import java.util.Objects;

import static co.egen.somch.opd.service.transform.PrescriptionTemplateTransform.mapPrescriptionTemplateDto;

public class TemplateSetupMedicineTransform {
  public static TemplateSetupMedicineDto mapTemplateSetupMedicineDto(TemplateSetupMedicine templateSetupMedicine) {
    return TemplateSetupMedicineDto.builder()
        .id(templateSetupMedicine.getId())
        .brandName(templateSetupMedicine.getBrandName())
        .dosage(templateSetupMedicine.getDosage())
        .duration(templateSetupMedicine.getDuration())
        .genericName(templateSetupMedicine.getGenericName())
        .inReportSerial(templateSetupMedicine.getInReportSerial())
        .itemDetailId(templateSetupMedicine.getItemDetailId())
        .itemQuantity(templateSetupMedicine.getItemQuantity())
        .medicineComment(templateSetupMedicine.getMedicineComment())
        .prescriptionDataType(templateSetupMedicine.getPrescriptionDataType())
        .relationWithMeal(templateSetupMedicine.getRelationWithMeal())
        .route(templateSetupMedicine.getRoute())
        .strength(templateSetupMedicine.getStrength())
        .prescriptionTemplateDto(Objects.nonNull(templateSetupMedicine.getPrescriptionTemplate()) ?
            mapPrescriptionTemplateDto(templateSetupMedicine.getPrescriptionTemplate()) : null)
        .templateSetupId(templateSetupMedicine.getPrescriptionTemplateSetupId())
        .continueIndicator(templateSetupMedicine.getContinueIndicator())
        .durationComment(templateSetupMedicine.getDurationComment())
        .durationMonitorUnit(templateSetupMedicine.getDurationMonitorUnit())
        .mixMedicineIndicator(templateSetupMedicine.getMixMedicineIndicator())
        .singleMedicineQuantityIndicator(templateSetupMedicine.getSingleMedicineQuantityIndicator())
        .packType(templateSetupMedicine.getPackType())
        .multiDoseIndicator(templateSetupMedicine.getMultiDoseIndicator())
        .brandNameUniqueId(templateSetupMedicine.getBrandNameUniqueId())
        .additionalNote(templateSetupMedicine.getAdditionalNote())
        .createdDate(templateSetupMedicine.getCreatedDate())
        .lastModifiedDate(templateSetupMedicine.getLastModifiedDate())
        .build();
  }

  public static TemplateSetupMedicine mapTemplateSetupMedicine(TemplateSetupMedicineDto templateSetupMedicineDto) {
    return TemplateSetupMedicine.builder()
        .id(templateSetupMedicineDto.getId())
        .brandName(templateSetupMedicineDto.getBrandName())
        .dosage(templateSetupMedicineDto.getDosage())
        .duration(templateSetupMedicineDto.getDuration())
        .genericName(templateSetupMedicineDto.getGenericName())
        .inReportSerial(templateSetupMedicineDto.getInReportSerial())
        .itemDetailId(templateSetupMedicineDto.getItemDetailId())
        .itemQuantity(templateSetupMedicineDto.getItemQuantity())
        .medicineComment(templateSetupMedicineDto.getMedicineComment())
        .prescriptionDataType(templateSetupMedicineDto.getPrescriptionDataType())
        .relationWithMeal(templateSetupMedicineDto.getRelationWithMeal())
        .route(templateSetupMedicineDto.getRoute())
        .strength(templateSetupMedicineDto.getStrength())
        .prescriptionTemplateSetupId(templateSetupMedicineDto.getTemplateSetupId())
        .continueIndicator(templateSetupMedicineDto.getContinueIndicator())
        .durationComment(templateSetupMedicineDto.getDurationComment())
        .durationMonitorUnit(templateSetupMedicineDto.getDurationMonitorUnit())
        .mixMedicineIndicator(templateSetupMedicineDto.getMixMedicineIndicator())
        .singleMedicineQuantityIndicator(templateSetupMedicineDto.getSingleMedicineQuantityIndicator())
        .packType(templateSetupMedicineDto.getPackType())
        .multiDoseIndicator(templateSetupMedicineDto.getMultiDoseIndicator())
        .brandNameUniqueId(templateSetupMedicineDto.getBrandNameUniqueId())
        .additionalNote(templateSetupMedicineDto.getAdditionalNote())
        .build();
  }

  public static void mapTemplateSetupMedicine(TemplateSetupMedicine templateSetupMedicine, TemplateSetupMedicineDto templateSetupMedicineDto) {
    templateSetupMedicine.setBrandName(templateSetupMedicineDto.getBrandName());
    templateSetupMedicine.setDosage(templateSetupMedicineDto.getDosage());
    templateSetupMedicine.setDuration(templateSetupMedicineDto.getDuration());
    templateSetupMedicine.setGenericName(templateSetupMedicineDto.getGenericName());
    templateSetupMedicine.setInReportSerial(templateSetupMedicineDto.getInReportSerial());
    templateSetupMedicine.setItemDetailId(templateSetupMedicineDto.getItemDetailId());
    templateSetupMedicine.setItemQuantity(templateSetupMedicineDto.getItemQuantity());
    templateSetupMedicine.setMedicineComment(templateSetupMedicineDto.getMedicineComment());
    templateSetupMedicine.setPrescriptionDataType(templateSetupMedicineDto.getPrescriptionDataType());
    templateSetupMedicine.setRelationWithMeal(templateSetupMedicineDto.getRelationWithMeal());
    templateSetupMedicine.setRoute(templateSetupMedicineDto.getRoute());
    templateSetupMedicine.setStrength(templateSetupMedicineDto.getStrength());
    templateSetupMedicine.setPrescriptionTemplateSetupId(templateSetupMedicineDto.getTemplateSetupId());
    templateSetupMedicine.setContinueIndicator(templateSetupMedicineDto.getContinueIndicator());
    templateSetupMedicine.setDurationComment(templateSetupMedicineDto.getDurationComment());
    templateSetupMedicine.setDurationMonitorUnit(templateSetupMedicineDto.getDurationMonitorUnit());
    templateSetupMedicine.setMixMedicineIndicator(templateSetupMedicineDto.getMixMedicineIndicator());
    templateSetupMedicine.setSingleMedicineQuantityIndicator(templateSetupMedicineDto.getSingleMedicineQuantityIndicator());
    templateSetupMedicine.setPackType(templateSetupMedicineDto.getPackType());
    templateSetupMedicine.setMultiDoseIndicator(templateSetupMedicineDto.getMultiDoseIndicator());
    templateSetupMedicine.setBrandNameUniqueId(templateSetupMedicineDto.getBrandNameUniqueId());
    templateSetupMedicine.setAdditionalNote(templateSetupMedicineDto.getAdditionalNote());
  }
}
