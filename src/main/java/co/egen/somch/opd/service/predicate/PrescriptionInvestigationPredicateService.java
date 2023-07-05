package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PrescriptionInvestigationSearchDto;
import co.egen.somch.opd.entity.QPrescriptionInvestigation;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;

public class PrescriptionInvestigationPredicateService {
  private static final QPrescriptionInvestigation investigation = QPrescriptionInvestigation.prescriptionInvestigation;

  public static Predicate getPrescriptionInvestigationPredicate(PrescriptionInvestigationSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    if (!CollectionUtils.isEmpty(searchDto.getPrescriptionIdList())) {
      builder.and(investigation.prescriptionId.in(searchDto.getPrescriptionIdList()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionId())) {
      builder.and(investigation.prescriptionId.eq(searchDto.getPrescriptionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionNcId())) {
      builder.and(investigation.prescriptionNcId.eq(searchDto.getPrescriptionNcId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionTypeValue())) {
      builder.and(investigation.prescription.prescriptionTypeValue.likeIgnoreCase("%" + searchDto.getPrescriptionTypeValue().toLowerCase() + "%"));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescribedById())) {
      builder.and(investigation.prescribedById.eq(searchDto.getPrescribedById()));
    }
    if (Objects.nonNull(searchDto.getInvestigationStatusEnumKey())) {
      builder.and(investigation.investigationStatusEnumKey.eq(searchDto.getInvestigationStatusEnumKey()));
    }
    if (Objects.nonNull(searchDto.getInvestigationStatusEnumKeyList())) {
      builder.and(investigation.investigationStatusEnumKey.in(searchDto.getInvestigationStatusEnumKeyList()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescribedByName())) {
      builder.and(investigation.prescribedByName.containsIgnoreCase(searchDto.getPrescribedByName()));
    }
    if (!StringUtils.isEmpty(searchDto.getPatientId())) {
      builder.and(investigation.patientId.eq(searchDto.getPatientId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPatientRegId())) {
      builder.and(investigation.patientRegId.eq(searchDto.getPatientRegId()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getPatientRegIdList())) {
      builder.and(investigation.patientRegId.in(searchDto.getPatientRegIdList()));
    }
    if (!StringUtils.isEmpty(searchDto.getAdmissionId())) {
      builder.and(investigation.admissionId.eq(searchDto.getAdmissionId()));
    }

    if (!StringUtils.isEmpty(searchDto.getInvestigationId())) {
      builder.and(investigation.investigationId.eq(searchDto.getInvestigationId()));
    }
    if (!StringUtils.isEmpty(searchDto.getInvestigationCode())) {
      builder.and(investigation.investigationCode.eq(searchDto.getInvestigationCode()));
    }
    if (!StringUtils.isEmpty(searchDto.getInvestigationName())) {
      builder.and(investigation.investigationName.containsIgnoreCase(searchDto.getInvestigationName()));
    }
    if (Objects.nonNull(searchDto.getDepartmentId())) {
      builder.and(investigation.departmentId.eq(searchDto.getDepartmentId()));
    }
    if (Objects.nonNull(searchDto.getDepartmentName())) {
      builder.and(investigation.departmentName.containsIgnoreCase(searchDto.getDepartmentName()));
    }
    if (Objects.nonNull(searchDto.getBranchId())) {
      builder.and(investigation.branchId.eq(searchDto.getBranchId()));
    }
    if (!StringUtils.isEmpty(searchDto.getInvestigationFindingNote())) {
      builder.and(investigation.investigationFindingNote.containsIgnoreCase(searchDto.getInvestigationFindingNote()));
    }
    if (!StringUtils.isEmpty(searchDto.getReportDeliveryStatus())) {
      builder.and(investigation.reportDeliveryStatus.eq(searchDto.getReportDeliveryStatus()));
    }
    if (!StringUtils.isEmpty(searchDto.getReportId())) {
      builder.and(investigation.reportId.eq(searchDto.getReportId()));
    }

    if (Objects.nonNull(searchDto.getCreatedDateFrom()) && Objects.nonNull(searchDto.getCreatedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getCreatedDateTo(), LocalTime.MAX);
      builder.and(investigation.createdDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getCreatedDateFrom()) && Objects.isNull(searchDto.getCreatedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MAX);
      builder.and(investigation.createdDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getCreatedDateTo()) && Objects.isNull(searchDto.getCreatedDateFrom())) {
      LocalDateTime endDay = LocalDateTime.of(searchDto.getCreatedDateTo(), LocalTime.now());
      builder.and(investigation.createdDate.lt(endDay));
    }

    if (Objects.nonNull(searchDto.getLastModifiedDateFrom()) && Objects.nonNull(searchDto.getLastModifiedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getLastModifiedDateTo(), LocalTime.MAX);
      builder.and(investigation.lastModifiedDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getLastModifiedDateFrom()) && Objects.isNull(searchDto.getLastModifiedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MAX);
      builder.and(investigation.lastModifiedDate.between(startOfDay, endOfDay));
    }

    builder.and(investigation.enabled.eq(true));
    return builder;
  }
}
