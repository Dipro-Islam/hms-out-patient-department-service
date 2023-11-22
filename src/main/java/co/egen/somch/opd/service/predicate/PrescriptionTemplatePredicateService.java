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

    if (!StringUtils.isEmpty(searchDto.getName())) {
      builder.and(prescriptionTemplate.name.containsIgnoreCase(searchDto.getName()));
    }
    if (!StringUtils.isEmpty(searchDto.getMatchedName())) {
      builder.and(prescriptionTemplate.name.equalsIgnoreCase(searchDto.getMatchedName()));
    }

    if (!StringUtils.isEmpty(searchDto.getDepartmentId())) {
      builder.and(prescriptionTemplate.departmentId.eq(searchDto.getDepartmentId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDepartmentName())) {
      builder.and(prescriptionTemplate.departmentName.containsIgnoreCase(searchDto.getDepartmentName()));
    }
    if (Objects.nonNull(searchDto.getPrescriptionTypeKey())) {
      builder.and(prescriptionTemplate.prescriptionTypeKey.eq(searchDto.getPrescriptionTypeKey()));
    }
    builder.and(prescriptionTemplate.enabled.eq(true));
    return builder;
  }
}
