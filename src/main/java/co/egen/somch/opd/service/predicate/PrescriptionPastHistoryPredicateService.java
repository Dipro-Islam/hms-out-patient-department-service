package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PrescriptionPastHistorySearchDto;
import co.egen.somch.opd.entity.QPrescriptionPastHistory;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;

public class PrescriptionPastHistoryPredicateService {
  private static final QPrescriptionPastHistory pastHistory = QPrescriptionPastHistory.prescriptionPastHistory;

  public static Predicate getPrescriptionPastHistoryPredicate(PrescriptionPastHistorySearchDto searchDto) {

    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getUserInput())) {
      builder.and(pastHistory.userInput.eq(searchDto.getUserInput()));
    }
    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailId())) {
      builder.and(pastHistory.opdLookupDetailId.eq(searchDto.getOpdLookupDetailId()));
    }
    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailName())) {
      builder.and(pastHistory.opdLookupDetailName.eq(searchDto.getOpdLookupDetailName()));
    }
    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailNcId())) {
      builder.and(pastHistory.opdLookupDetailNcId.eq(searchDto.getOpdLookupDetailNcId()));
    }

    if (!StringUtils.isEmpty(searchDto.getPrescriptionId())) {
      builder.and(pastHistory.prescriptionId.eq(searchDto.getPrescriptionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionNcId())) {
      builder.and(pastHistory.prescriptionNcId.eq(searchDto.getPrescriptionNcId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAdmissionId())) {
      builder.and(pastHistory.admissionId.eq(searchDto.getAdmissionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPatientId())) {
      builder.and(pastHistory.prescription.patientId.eq(searchDto.getPatientId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPatientRegId())) {
      builder.and(pastHistory.prescription.patientRegId.eq(searchDto.getPatientRegId()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getPatientRegIdList())) {
      builder.and(pastHistory.prescription.patientRegId.in(searchDto.getPatientRegIdList()));
    }

    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailNcId())) {
      builder.and(pastHistory.opdLookupDetailNcId.eq(searchDto.getOpdLookupDetailNcId()));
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
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getCreatedDateTo(), LocalTime.MAX);
      builder.and(pastHistory.createdDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getCreatedDateFrom()) && Objects.isNull(searchDto.getCreatedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MAX);
      builder.and(pastHistory.createdDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getLastModifiedDateFrom()) && Objects.nonNull(searchDto.getLastModifiedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getLastModifiedDateTo(), LocalTime.MAX);
      builder.and(pastHistory.lastModifiedDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getLastModifiedDateFrom()) && Objects.isNull(searchDto.getLastModifiedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MAX);
      builder.and(pastHistory.lastModifiedDate.between(startOfDay, endOfDay));
    }

    builder.and(pastHistory.enabled.eq(true));
    return builder;
  }
}
