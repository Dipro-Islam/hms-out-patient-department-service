package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PrescriptionChiefComplaintSearchDto;
import co.egen.somch.opd.entity.QPrescriptionChiefComplaint;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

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
    if (!StringUtils.isEmpty(searchDto.getChiefComplaintId())) {
      builder.and(chiefComplaint.chiefComplaintId.eq(searchDto.getChiefComplaintId()));
    }
    if (!StringUtils.isEmpty(searchDto.getChiefComplaint())) {
      builder.and(chiefComplaint.chiefComplaint.containsIgnoreCase(searchDto.getChiefComplaint()));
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
      builder.and(chiefComplaint.createdDate.between(searchDto.getCreatedDateFrom(), searchDto.getCreatedDateTo()));
    }
    if (Objects.nonNull(searchDto.getLastModifiedDateFrom()) && Objects.nonNull(searchDto.getLastModifiedDateTo())) {
      builder.and(chiefComplaint.lastModifiedDate.between(searchDto.getLastModifiedDateFrom(), searchDto.getLastModifiedDateTo()));
    }

    builder.and(chiefComplaint.enabled.eq(true));
    return builder;
  }
}
