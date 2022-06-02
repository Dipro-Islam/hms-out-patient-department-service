package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PrescriptionAdviceSearchDto;
import co.egen.somch.opd.entity.QPrescriptionAdvice;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class PrescriptionAdvicePredicateService {
  private static final QPrescriptionAdvice prescriptionAdvice = QPrescriptionAdvice.prescriptionAdvice;

  public static Predicate getPrescriptionAdvicePredicate(PrescriptionAdviceSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    if (!StringUtils.isEmpty(searchDto.getPrescriptionId())) {
      builder.and(prescriptionAdvice.prescriptionId.eq(searchDto.getPrescriptionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionNcId())) {
      builder.and(prescriptionAdvice.prescriptionNcId.eq(searchDto.getPrescriptionNcId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAdmissionId())) {
      builder.and(prescriptionAdvice.admissionId.eq(searchDto.getAdmissionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAdviceId())) {
      builder.and(prescriptionAdvice.adviceId.eq(searchDto.getAdviceId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAdviceName())) {
      builder.and(prescriptionAdvice.adviceName.containsIgnoreCase(searchDto.getAdviceName()));
    }
    if (Objects.nonNull(searchDto.getCreatedDateFrom()) && Objects.nonNull(searchDto.getCreatedDateTo())) {
      builder.and(prescriptionAdvice.createdDate.between(searchDto.getCreatedDateFrom(), searchDto.getCreatedDateTo()));
    }
    if (Objects.nonNull(searchDto.getLastModifiedDateFrom()) && Objects.nonNull(searchDto.getLastModifiedDateTo())) {
      builder.and(prescriptionAdvice.lastModifiedDate.between(searchDto.getLastModifiedDateFrom(), searchDto.getLastModifiedDateTo()));
    }

    builder.and(prescriptionAdvice.enabled.eq(true));
    return builder;
  }
}
