package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PrescriptionProcedureSearchDto;
import co.egen.somch.opd.entity.QPrescriptionProcedure;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;

public class PrescriptionProcedurePredicateService {
  private static final QPrescriptionProcedure procedure = QPrescriptionProcedure.prescriptionProcedure;

  public static Predicate getPrescriptionProcedurePredicate(PrescriptionProcedureSearchDto searchDto) {

    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getUserInput())) {
      builder.and(procedure.userInput.eq(searchDto.getUserInput()));
    }
    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailId())) {
      builder.and(procedure.opdLookupDetailId.eq(searchDto.getOpdLookupDetailId()));
    }
    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailName())) {
      builder.and(procedure.opdLookupDetailName.containsIgnoreCase(searchDto.getOpdLookupDetailName()));
    }

    if (!StringUtils.isEmpty(searchDto.getPrescriptionId())) {
      builder.and(procedure.prescriptionId.eq(searchDto.getPrescriptionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionNcId())) {
      builder.and(procedure.prescriptionNcId.eq(searchDto.getPrescriptionNcId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAdmissionId())) {
      builder.and(procedure.admissionId.eq(searchDto.getAdmissionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailNcId())) {
      builder.and(procedure.opdLookupDetailNcId.eq(searchDto.getOpdLookupDetailNcId()));
    }
    if (Objects.nonNull(searchDto.getCreatedDateFrom()) && Objects.nonNull(searchDto.getCreatedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getCreatedDateTo(), LocalTime.MAX);
      builder.and(procedure.createdDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getCreatedDateFrom()) && Objects.isNull(searchDto.getCreatedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MAX);
      builder.and(procedure.createdDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getLastModifiedDateFrom()) && Objects.nonNull(searchDto.getLastModifiedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getLastModifiedDateTo(), LocalTime.MAX);
      builder.and(procedure.lastModifiedDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getLastModifiedDateFrom()) && Objects.isNull(searchDto.getLastModifiedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MAX);
      builder.and(procedure.lastModifiedDate.between(startOfDay, endOfDay));
    }
    builder.and(procedure.enabled.eq(true));
    return builder;
  }
}
