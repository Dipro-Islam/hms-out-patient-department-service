package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PrescriptionDiagnosisSearchDto;
import co.egen.somch.opd.entity.QPrescriptionDiagnosis;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class PrescriptionDiagnosisPredicateService {
  private static final QPrescriptionDiagnosis diagnosis = QPrescriptionDiagnosis.prescriptionDiagnosis;

  public static Predicate getPrescriptionDiagnosisPredicate(PrescriptionDiagnosisSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    if (!StringUtils.isEmpty(searchDto.getPrescriptionId())) {
      builder.and(diagnosis.prescriptionId.eq(searchDto.getPrescriptionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionNcId())) {
      builder.and(diagnosis.prescriptionNcId.eq(searchDto.getPrescriptionNcId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAdmissionId())) {
      builder.and(diagnosis.admissionId.eq(searchDto.getAdmissionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDiagnosisId())) {
      builder.and(diagnosis.diagnosisId.eq(searchDto.getDiagnosisId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDiagnosis())) {
      builder.and(diagnosis.diagnosis.containsIgnoreCase(searchDto.getDiagnosis()));
    }
    if (Objects.nonNull(searchDto.getDiagnosisType())) {
      builder.and(diagnosis.diagnosisType.eq(searchDto.getDiagnosisType()));
    }
    if (Objects.nonNull(searchDto.getCreatedDateFrom()) && Objects.nonNull(searchDto.getCreatedDateTo())) {
      builder.and(diagnosis.createdDate.between(searchDto.getCreatedDateFrom(), searchDto.getCreatedDateTo()));
    }
    if (Objects.nonNull(searchDto.getLastModifiedDateFrom()) && Objects.nonNull(searchDto.getLastModifiedDateTo())) {
      builder.and(diagnosis.lastModifiedDate.between(searchDto.getLastModifiedDateFrom(), searchDto.getLastModifiedDateTo()));
    }

    builder.and(diagnosis.enabled.eq(true));
    return builder;
  }
}
