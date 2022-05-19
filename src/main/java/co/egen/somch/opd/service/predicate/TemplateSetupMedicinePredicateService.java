package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.TemplateSetupMedicineSearchDto;
import co.egen.somch.opd.entity.QTemplateSetupMedicine;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class TemplateSetupMedicinePredicateService {
  private static final QTemplateSetupMedicine templateSetupMedicine = QTemplateSetupMedicine.templateSetupMedicine;

  public static Predicate getTemplateSetupMedicinePredicate(TemplateSetupMedicineSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getBrandName())) {
      builder.and(templateSetupMedicine.brandName.eq(searchDto.getBrandName()));
    }
//todo set properties
//    if (!StringUtils.isEmpty(searchDto.getDuration())) {
//      builder.and(templateSetupMedicine.duration.eq(searchDto.getDuration()));
//    }
//    if (Objects.nonNull(searchDto.getFollowUpDateFrom()) && Objects.nonNull(searchDto.getFollowUpDateTo())) {
//      builder.and(templateSetupMedicine.followUpDate.between(searchDto.getFollowUpDateFrom(), searchDto.getFollowUpDateTo()));
//    }
//    if (!StringUtils.isEmpty(searchDto.getHeadId())) {
//      builder.and(templateSetupMedicine.headId.eq(searchDto.getHeadId()));
//    }
//    if (!StringUtils.isEmpty(searchDto.getInReportSerial())) {
//      builder.and(templateSetupMedicine.inReportSerial.eq(searchDto.getInReportSerial()));
//    }
//    if (!StringUtils.isEmpty(searchDto.getPrescriptionData())) {
//      builder.and(templateSetupMedicine.prescriptionData.containsIgnoreCase(searchDto.getPrescriptionData()));
//    }
//    if (Objects.nonNull(searchDto.getPrescriptionDataType())) {
//      builder.and(templateSetupMedicine.prescriptionDataType.eq(searchDto.getPrescriptionDataType()));
//    }
//    if (Objects.nonNull(searchDto.getTemplateSetupId())) {
//      builder.and(templateSetupMedicine.templateSetupId.eq(searchDto.getTemplateSetupId()));
//    }
//    if (!StringUtils.isEmpty(searchDto.getFinding())) {
//      builder.and(templateSetupMedicine.finding.containsIgnoreCase(searchDto.getFinding()));
//    }
//    if (Objects.nonNull(searchDto.getQuantity())) {
//      builder.and(templateSetupMedicine.quantity.eq(searchDto.getQuantity()));
//    }

    builder.and(templateSetupMedicine.enabled.eq(true));
    return builder;
  }
}
