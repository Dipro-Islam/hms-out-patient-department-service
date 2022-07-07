package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.TemplateSetupDetailSearchDto;
import co.egen.somch.opd.entity.QTemplateSetupDetail;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class TemplateSetupDetailPredicateService {
  private static final QTemplateSetupDetail templateSetupDetail = QTemplateSetupDetail.templateSetupDetail;

  public static Predicate getTemplateSetupDetailPredicate(TemplateSetupDetailSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getDuration())) {
      builder.and(templateSetupDetail.duration.eq(searchDto.getDuration()));
    }
    if (Objects.nonNull(searchDto.getFollowUpDateFrom()) && Objects.nonNull(searchDto.getFollowUpDateTo())) {
      builder.and(templateSetupDetail.followUpDate.between(searchDto.getFollowUpDateFrom(), searchDto.getFollowUpDateTo()));
    }
    if (!StringUtils.isEmpty(searchDto.getHeadId())) {
      builder.and(templateSetupDetail.headId.eq(searchDto.getHeadId()));
    }
    if (!StringUtils.isEmpty(searchDto.getInReportSerial())) {
      builder.and(templateSetupDetail.inReportSerial.eq(searchDto.getInReportSerial()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionData())) {
      builder.and(templateSetupDetail.prescriptionData.containsIgnoreCase(searchDto.getPrescriptionData()));
    }
    if (Objects.nonNull(searchDto.getPrescriptionDataType())) {
      builder.and(templateSetupDetail.prescriptionDataType.eq(searchDto.getPrescriptionDataType()));
    }
    if (Objects.nonNull(searchDto.getTemplateSetupId())) {
      builder.and(templateSetupDetail.prescriptionTemplateSetupId.eq(searchDto.getTemplateSetupId()));
    }
    if (!StringUtils.isEmpty(searchDto.getFinding())) {
      builder.and(templateSetupDetail.finding.containsIgnoreCase(searchDto.getFinding()));
    }
    if (Objects.nonNull(searchDto.getQuantity())) {
      builder.and(templateSetupDetail.quantity.eq(searchDto.getQuantity()));
    }

    builder.and(templateSetupDetail.enabled.eq(true));
    return builder;
  }
}
