package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PrescriptionTemplateSearchDto;
import co.egen.somch.opd.entity.QPrescriptionTemplate;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class PrescriptionTemplatePredicateService {
  private static final QPrescriptionTemplate prescriptionTemplate = QPrescriptionTemplate.prescriptionTemplate;

  public static Predicate getPrescriptionTemplatePredicate(PrescriptionTemplateSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    if (!StringUtils.isEmpty(searchDto.getId())) {
      builder.and(prescriptionTemplate.id.eq(searchDto.getId()));
    }
    if (!StringUtils.isEmpty(searchDto.getTemplateLink())) {
      builder.and(prescriptionTemplate.templateLink.eq(searchDto.getTemplateLink()));
    }
    if (!StringUtils.isEmpty(searchDto.getName())) {
      builder.and(prescriptionTemplate.name.containsIgnoreCase(searchDto.getName()));
    }
    if (!StringUtils.isEmpty(searchDto.getMatchedName())) {
      builder.and(prescriptionTemplate.name.equalsIgnoreCase(searchDto.getMatchedName()));
    }
    if (Objects.nonNull(searchDto.getTemplateTypeKey())) {
      builder.and(prescriptionTemplate.templateTypeKey.eq(searchDto.getTemplateTypeKey()));
    }
    if (!StringUtils.isEmpty(searchDto.getTemplateTypeValue())) {
      builder.and(prescriptionTemplate.templateTypeValue.likeIgnoreCase("%" + searchDto.getTemplateTypeValue().toLowerCase() + "%"));
    }
    if (!StringUtils.isEmpty(searchDto.getDoctorId())) {
      builder.and(prescriptionTemplate.doctorId.eq(searchDto.getDoctorId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDoctorName())) {
      builder.and(prescriptionTemplate.doctorName.containsIgnoreCase(searchDto.getDoctorName()));
    }
    if (!StringUtils.isEmpty(searchDto.getDepartmentId())) {
      builder.and(prescriptionTemplate.departmentId.eq(searchDto.getDepartmentId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDepartmentName())) {
      builder.and(prescriptionTemplate.departmentName.containsIgnoreCase(searchDto.getDepartmentName()));
    }
    if (!StringUtils.isEmpty(searchDto.getDoctorRoomLogId())) {
      builder.and(prescriptionTemplate.doctorRoomLogId.eq(searchDto.getDoctorRoomLogId()));
    }
    if (Objects.nonNull(searchDto.getIpdIndicator())) {
      builder.and(prescriptionTemplate.ipdIndicator.eq(searchDto.getIpdIndicator()));
    }
    if (!StringUtils.isEmpty(searchDto.getDentalTreatment())) {
      builder.and(prescriptionTemplate.dentalTreatment.eq(searchDto.getDentalTreatment()));
    }
    if (Objects.nonNull(searchDto.getDischargeIndicator())) {
      builder.and(prescriptionTemplate.dischargeIndicator.eq(searchDto.getDischargeIndicator()));
    }
    if (Objects.nonNull(searchDto.getOtNoteIndicator())) {
      builder.and(prescriptionTemplate.otNoteIndicator.eq(searchDto.getOtNoteIndicator()));
    }
    if (!StringUtils.isEmpty(searchDto.getDischargeNote())) {
      builder.and(prescriptionTemplate.dischargeNote.eq(searchDto.getDischargeNote()));
    }
    if (!StringUtils.isEmpty(searchDto.getPreOtNote())) {
      builder.and(prescriptionTemplate.preOtNote.eq(searchDto.getPreOtNote()));
    }
    if (!StringUtils.isEmpty(searchDto.getPostOtNote())) {
      builder.and(prescriptionTemplate.postOtNote.eq(searchDto.getPostOtNote()));
    }
    if (Objects.nonNull(searchDto.getGlobalIndicator())) {
      builder.and(prescriptionTemplate.globalIndicator.eq(searchDto.getGlobalIndicator()));
    }

    builder.and(prescriptionTemplate.enabled.eq(true));
    return builder;
  }
}
