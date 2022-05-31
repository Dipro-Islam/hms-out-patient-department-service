package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.TemplateSetupSearchDto;
import co.egen.somch.opd.entity.QTemplateSetup;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class TemplateSetupPredicateService {
  private static final QTemplateSetup templateSetup = QTemplateSetup.templateSetup;

  public static Predicate getTemplateSetupPredicate(TemplateSetupSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getTemplateLink())) {
      builder.and(templateSetup.templateLink.eq(searchDto.getTemplateLink()));
    }
    if (!StringUtils.isEmpty(searchDto.getName())) {
      builder.and(templateSetup.name.containsIgnoreCase(searchDto.getName()));
    }
    if (!StringUtils.isEmpty(searchDto.getTemplateType())) {
      builder.and(templateSetup.templateType.eq(searchDto.getTemplateType()));
    }
    if (!StringUtils.isEmpty(searchDto.getDepartmentId())) {
      builder.and(templateSetup.departmentId.eq(searchDto.getDepartmentId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDoctorRoomLogId())) {
      builder.and(templateSetup.doctorRoomLogId.eq(searchDto.getDoctorRoomLogId()));
    }
    if (Objects.nonNull(searchDto.getIpdIndicator())) {
      builder.and(templateSetup.ipdIndicator.eq(searchDto.getIpdIndicator()));
    }
    if (!StringUtils.isEmpty(searchDto.getDentalTreatment())) {
      builder.and(templateSetup.dentalTreatment.eq(searchDto.getDentalTreatment()));
    }
    if (Objects.nonNull(searchDto.getDischargeIndicator())) {
      builder.and(templateSetup.dischargeIndicator.eq(searchDto.getDischargeIndicator()));
    }
    if (Objects.nonNull(searchDto.getOtNoteIndicator())) {
      builder.and(templateSetup.otNoteIndicator.eq(searchDto.getOtNoteIndicator()));
    }
    if (!StringUtils.isEmpty(searchDto.getDischargeNote())) {
      builder.and(templateSetup.dischargeNote.eq(searchDto.getDischargeNote()));
    }
    if (!StringUtils.isEmpty(searchDto.getPreOtNote())) {
      builder.and(templateSetup.preOtNote.eq(searchDto.getPreOtNote()));
    }
    if (!StringUtils.isEmpty(searchDto.getPostOtNote())) {
      builder.and(templateSetup.postOtNote.eq(searchDto.getPostOtNote()));
    }
    if (Objects.nonNull(searchDto.getGlobalIndicator())) {
      builder.and(templateSetup.globalIndicator.eq(searchDto.getGlobalIndicator()));
    }

    builder.and(templateSetup.enabled.eq(true));
    return builder;
  }
}
