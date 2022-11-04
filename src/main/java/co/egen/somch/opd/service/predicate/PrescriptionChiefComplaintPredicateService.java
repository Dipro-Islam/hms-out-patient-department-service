package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PrescriptionChiefComplaintSearchDto;
import co.egen.somch.opd.entity.QPrescriptionChiefComplaint;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;

public class PrescriptionChiefComplaintPredicateService {
  private static final QPrescriptionChiefComplaint chiefComplaint = QPrescriptionChiefComplaint.prescriptionChiefComplaint;

  public static Predicate getPrescriptionChiefComplaintPredicate(PrescriptionChiefComplaintSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    if (!StringUtils.isEmpty(searchDto.getPrescriptionId())) {
      builder.and(chiefComplaint.prescriptionId.eq(searchDto.getPrescriptionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionNcId())) {
      builder.and(chiefComplaint.prescriptionNcId.eq(searchDto.getPrescriptionNcId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAdmissionId())) {
      builder.and(chiefComplaint.admissionId.eq(searchDto.getAdmissionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPatientId())) {
      builder.and(chiefComplaint.prescription.patientId.eq(searchDto.getPatientId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPatientRegId())) {
      builder.and(chiefComplaint.prescription.patientRegId.eq(searchDto.getPatientRegId()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getPatientRegIdList())) {
      builder.and(chiefComplaint.prescription.patientRegId.in(searchDto.getPatientRegIdList()));
    }
   /* if (!StringUtils.isEmpty(searchDto.getChiefComplaintId())) {
      builder.and(chiefComplaint.chiefComplaintId.eq(searchDto.getChiefComplaintId()));
    }
    if (!StringUtils.isEmpty(searchDto.getChiefComplaint())) {
      builder.and(chiefComplaint.chiefComplaint.containsIgnoreCase(searchDto.getChiefComplaint()));
    }*/
    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailNcId())) {
      builder.and(chiefComplaint.opdLookupDetailNcId.eq(searchDto.getOpdLookupDetailNcId()));
    }
    if (Objects.nonNull(searchDto.getDuration())) {
      builder.and(chiefComplaint.duration.eq(searchDto.getDuration()));
    }
    if (!StringUtils.isEmpty(searchDto.getDurationUnitId())) {
      builder.and(chiefComplaint.durationUnitId.eq(searchDto.getDurationUnitId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDurationUnitName())) {
      builder.and(chiefComplaint.durationUnitName.eq(searchDto.getDurationUnitName()));
    }
    if (Objects.nonNull(searchDto.getCreatedDateFrom()) && Objects.nonNull(searchDto.getCreatedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getCreatedDateTo(), LocalTime.MAX);
      builder.and(chiefComplaint.createdDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getCreatedDateFrom()) && Objects.isNull(searchDto.getCreatedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MAX);
      builder.and(chiefComplaint.createdDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getLastModifiedDateFrom()) && Objects.nonNull(searchDto.getLastModifiedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getLastModifiedDateTo(), LocalTime.MAX);
      builder.and(chiefComplaint.lastModifiedDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getLastModifiedDateFrom()) && Objects.isNull(searchDto.getLastModifiedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MAX);
      builder.and(chiefComplaint.lastModifiedDate.between(startOfDay, endOfDay));
    }

    builder.and(chiefComplaint.enabled.eq(true));
    return builder;
  }
}
