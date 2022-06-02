package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PrescriptionPastHistorySearchDto;
import co.egen.somch.opd.entity.QPrescriptionPastHistory;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class PrescriptionPastHistoryPredicateService {
  private static final QPrescriptionPastHistory pastHistory = QPrescriptionPastHistory.prescriptionPastHistory;

  public static Predicate getPrescriptionPastHistoryPredicate(PrescriptionPastHistorySearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    if (!StringUtils.isEmpty(searchDto.getPrescriptionId())) {
      builder.and(pastHistory.prescriptionId.eq(searchDto.getPrescriptionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionNcId())) {
      builder.and(pastHistory.prescriptionNcId.eq(searchDto.getPrescriptionNcId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAdmissionId())) {
      builder.and(pastHistory.admissionId.eq(searchDto.getAdmissionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPastHistoryId())) {
      builder.and(pastHistory.pastHistoryId.eq(searchDto.getPastHistoryId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPastHistory())) {
      builder.and(pastHistory.pastHistory.containsIgnoreCase(searchDto.getPastHistory()));
    }

    if (Objects.nonNull(searchDto.getDuration())) {
      builder.and(pastHistory.duration.eq(searchDto.getDuration()));
    }
    if (!StringUtils.isEmpty(searchDto.getDurationUnitId())) {
      builder.and(pastHistory.durationUnitId.containsIgnoreCase(searchDto.getDurationUnitId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDurationUnitName())) {
      builder.and(pastHistory.durationUnitName.containsIgnoreCase(searchDto.getDurationUnitName()));
    }

    if (Objects.nonNull(searchDto.getCreatedDateFrom()) && Objects.nonNull(searchDto.getCreatedDateTo())) {
      builder.and(pastHistory.createdDate.between(searchDto.getCreatedDateFrom(), searchDto.getCreatedDateTo()));
    }
    if (Objects.nonNull(searchDto.getLastModifiedDateFrom()) && Objects.nonNull(searchDto.getLastModifiedDateTo())) {
      builder.and(pastHistory.lastModifiedDate.between(searchDto.getLastModifiedDateFrom(), searchDto.getLastModifiedDateTo()));
    }

    builder.and(pastHistory.enabled.eq(true));
    return builder;
  }
}
