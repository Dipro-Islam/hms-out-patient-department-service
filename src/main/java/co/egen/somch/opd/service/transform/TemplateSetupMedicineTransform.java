package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.TemplateSetupDto;
import co.egen.somch.opd.dto.TemplateSetupMedicineDto;
import co.egen.somch.opd.entity.TemplateSetupMedicine;

import java.util.Objects;

import static co.egen.somch.opd.service.transform.TemplateSetupTransform.prepareTemplateSetupDto;

public class TemplateSetupMedicineTransform {
  public static TemplateSetupMedicineDto prepareTemplateSetupMedicineDto(TemplateSetupMedicine templateSetupMedicine, TemplateSetupMedicineDto.TemplateSetupMedicineDtoBuilder builderDto) {
    return builderDto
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
        .templateSetupDto(Objects.nonNull(templateSetupMedicine.getTemplateSetup()) ?
            prepareTemplateSetupDto(templateSetupMedicine.getTemplateSetup(), TemplateSetupDto.builder()) : null)
        .templateSetupId(templateSetupMedicine.getTemplateSetupId())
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

  public static TemplateSetupMedicine prepareTemplateSetupMedicine(TemplateSetupMedicine.TemplateSetupMedicineBuilder builder, TemplateSetupMedicineDto templateSetupMedicineDto) {
    return builder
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
        .templateSetupId(templateSetupMedicineDto.getTemplateSetupId())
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

  public static void prepareTemplateSetupMedicine(TemplateSetupMedicine templateSetupMedicine, TemplateSetupMedicineDto templateSetupMedicineDto) {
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
    templateSetupMedicine.setTemplateSetupId(templateSetupMedicineDto.getTemplateSetupId());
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
