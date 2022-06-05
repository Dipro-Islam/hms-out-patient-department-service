package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PrescriptionProcedureSearchDto;
import co.egen.somch.opd.entity.QPrescriptionProcedure;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class PrescriptionProcedurePredicateService {
  private static final QPrescriptionProcedure procedure = QPrescriptionProcedure.prescriptionProcedure;

  public static Predicate getPrescriptionProcedurePredicate(PrescriptionProcedureSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    if (!StringUtils.isEmpty(searchDto.getPrescriptionId())) {
      builder.and(procedure.prescriptionId.eq(searchDto.getPrescriptionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionNcId())) {
      builder.and(procedure.prescriptionNcId.eq(searchDto.getPrescriptionNcId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAdmissionId())) {
      builder.and(procedure.admissionId.eq(searchDto.getAdmissionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getProcedureId())) {
      builder.and(procedure.procedureId.eq(searchDto.getProcedureId()));
    }
    if (!StringUtils.isEmpty(searchDto.getProcedureName())) {
      builder.and(procedure.procedureName.containsIgnoreCase(searchDto.getProcedureName()));
    }
    if (Objects.nonNull(searchDto.getCreatedDateFrom()) && Objects.nonNull(searchDto.getCreatedDateTo())) {
      builder.and(procedure.createdDate.between(searchDto.getCreatedDateFrom(), searchDto.getCreatedDateTo()));
    }
    if (Objects.nonNull(searchDto.getLastModifiedDateFrom()) && Objects.nonNull(searchDto.getLastModifiedDateTo())) {
      builder.and(procedure.lastModifiedDate.between(searchDto.getLastModifiedDateFrom(), searchDto.getLastModifiedDateTo()));
    }

    builder.and(procedure.enabled.eq(true));
    return builder;
  }
}
