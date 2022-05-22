package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.ItemDetailDto;
import co.egen.somch.opd.dto.TemplateSetupDto;
import co.egen.somch.opd.dto.TemplateSetupMedicineDto;
import co.egen.somch.opd.entity.TemplateSetupMedicine;

import java.util.Objects;

import static co.egen.somch.opd.service.transform.ItemDetailTransform.prepareItemDetailResponse;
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
        .itemDetailDto(Objects.nonNull(templateSetupMedicine.getItemDetail()) ?
            prepareItemDetailResponse(templateSetupMedicine.getItemDetail(), ItemDetailDto.builder()) : null)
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
}
