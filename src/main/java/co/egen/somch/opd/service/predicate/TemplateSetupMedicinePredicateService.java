package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.TemplateSetupMedicineSearchDto;
import co.egen.somch.opd.entity.QTemplateSetupMedicine;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class TemplateSetupMedicinePredicateService {
  private static final QTemplateSetupMedicine templateSetupMedicine = QTemplateSetupMedicine.templateSetupMedicine;

  public static Predicate getTemplateSetupMedicinePredicate(TemplateSetupMedicineSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getBrandName())) {
      builder.and(templateSetupMedicine.brandName.containsIgnoreCase(searchDto.getBrandName()));
    }
    if (!StringUtils.isEmpty(searchDto.getDosage())) {
      builder.and(templateSetupMedicine.dosage.containsIgnoreCase(searchDto.getDosage()));
    }
    if (!StringUtils.isEmpty(searchDto.getDuration())) {
      builder.and(templateSetupMedicine.duration.eq(searchDto.getDuration()));
    }
    if (!StringUtils.isEmpty(searchDto.getGenericName())) {
      builder.and(templateSetupMedicine.genericName.containsIgnoreCase(searchDto.getGenericName()));
    }
    if (Objects.nonNull(searchDto.getInReportSerial())) {
      builder.and(templateSetupMedicine.inReportSerial.eq(searchDto.getInReportSerial()));
    }
    if (!StringUtils.isEmpty(searchDto.getItemDetailId())) {
      builder.and(templateSetupMedicine.itemDetailId.eq(searchDto.getItemDetailId()));
    }
    if (Objects.nonNull(searchDto.getItemQuantity())) {
      builder.and(templateSetupMedicine.itemQuantity.eq(searchDto.getItemQuantity()));
    }
    if (!StringUtils.isEmpty(searchDto.getMedicineComment())) {
      builder.and(templateSetupMedicine.medicineComment.containsIgnoreCase(searchDto.getMedicineComment()));
    }
    if (Objects.nonNull(searchDto.getPrescriptionDataType())) {
      builder.and(templateSetupMedicine.prescriptionDataType.eq(searchDto.getPrescriptionDataType()));
    }
    if (!StringUtils.isEmpty(searchDto.getRelationWithMeal())) {
      builder.and(templateSetupMedicine.relationWithMeal.eq(searchDto.getRelationWithMeal()));
    }
    if (!StringUtils.isEmpty(searchDto.getRoute())) {
      builder.and(templateSetupMedicine.route.eq(searchDto.getRoute()));
    }
    if (!StringUtils.isEmpty(searchDto.getStrength())) {
      builder.and(templateSetupMedicine.strength.eq(searchDto.getStrength()));
    }
    if (!StringUtils.isEmpty(searchDto.getTemplateSetupId())) {
      builder.and(templateSetupMedicine.prescriptionTemplateSetupId.eq(searchDto.getTemplateSetupId()));
    }
    if (Objects.nonNull(searchDto.getContinueIndicator())) {
      builder.and(templateSetupMedicine.continueIndicator.eq(searchDto.getContinueIndicator()));
    }
    if (!StringUtils.isEmpty(searchDto.getDurationComment())) {
      builder.and(templateSetupMedicine.durationComment.eq(searchDto.getDurationComment()));
    }
    if (!StringUtils.isEmpty(searchDto.getDurationMonitorUnit())) {
      builder.and(templateSetupMedicine.durationMonitorUnit.eq(searchDto.getDurationMonitorUnit()));
    }
    if (Objects.nonNull(searchDto.getMixMedicineIndicator())) {
      builder.and(templateSetupMedicine.mixMedicineIndicator.eq(searchDto.getMixMedicineIndicator()));
    }
    if (Objects.nonNull(searchDto.getSingleMedicineQuantityIndicator())) {
      builder.and(templateSetupMedicine.singleMedicineQuantityIndicator.eq(searchDto.getSingleMedicineQuantityIndicator()));
    }
    if (!StringUtils.isEmpty(searchDto.getPackType())) {
      builder.and(templateSetupMedicine.packType.eq(searchDto.getPackType()));
    }
    if (Objects.nonNull(searchDto.getMultiDoseIndicator())) {
      builder.and(templateSetupMedicine.multiDoseIndicator.eq(searchDto.getMultiDoseIndicator()));
    }
    if (Objects.nonNull(searchDto.getBrandNameUniqueId())) {
      builder.and(templateSetupMedicine.brandNameUniqueId.eq(searchDto.getBrandNameUniqueId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAdditionalNote())) {
      builder.and(templateSetupMedicine.additionalNote.eq(searchDto.getAdditionalNote()));
    }

    builder.and(templateSetupMedicine.enabled.eq(true));
    return builder;
  }
}
