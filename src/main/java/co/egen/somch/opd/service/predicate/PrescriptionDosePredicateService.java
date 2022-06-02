package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PrescriptionDoseSearchDto;
import co.egen.somch.opd.entity.QPrescriptionDose;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class PrescriptionDosePredicateService {
  private static final QPrescriptionDose dose = QPrescriptionDose.prescriptionDose;

  public static Predicate getPrescriptionDosePredicate(PrescriptionDoseSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    if (!StringUtils.isEmpty(searchDto.getPrescriptionId())) {
      builder.and(dose.prescriptionId.eq(searchDto.getPrescriptionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionNcId())) {
      builder.and(dose.prescriptionNcId.eq(searchDto.getPrescriptionNcId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAdmissionId())) {
      builder.and(dose.admissionId.eq(searchDto.getAdmissionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDosageId())) {
      builder.and(dose.dosageId.eq(searchDto.getDosageId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDosageName())) {
      builder.and(dose.dosageName.containsIgnoreCase(searchDto.getDosageName()));
    }
    if (!StringUtils.isEmpty(searchDto.getDosageQuantity())) {
      builder.and(dose.dosageQuantity.containsIgnoreCase(searchDto.getDosageQuantity()));
    }
    if (Objects.nonNull(searchDto.getDuration())) {
      builder.and(dose.duration.eq(searchDto.getDuration()));
    }
    if (!StringUtils.isEmpty(searchDto.getDurationUnitId())) {
      builder.and(dose.durationUnitId.containsIgnoreCase(searchDto.getDurationUnitId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDurationUnitName())) {
      builder.and(dose.durationUnitName.containsIgnoreCase(searchDto.getDurationUnitName()));
    }
    if (Objects.nonNull(searchDto.getItemQuantity())) {
      builder.and(dose.itemQuantity.eq(searchDto.getItemQuantity()));
    }
    if (!StringUtils.isEmpty(searchDto.getInstructionId())) {
      builder.and(dose.instructionId.eq(searchDto.getInstructionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getInstructionName())) {
      builder.and(dose.instructionName.containsIgnoreCase(searchDto.getInstructionName()));
    }
    if (!StringUtils.isEmpty(searchDto.getStrength())) {
      builder.and(dose.strength.eq(searchDto.getStrength()));
    }

    if (Objects.nonNull(searchDto.getCreatedDateFrom()) && Objects.nonNull(searchDto.getCreatedDateTo())) {
      builder.and(dose.createdDate.between(searchDto.getCreatedDateFrom(), searchDto.getCreatedDateTo()));
    }
    if (Objects.nonNull(searchDto.getLastModifiedDateFrom()) && Objects.nonNull(searchDto.getLastModifiedDateTo())) {
      builder.and(dose.lastModifiedDate.between(searchDto.getLastModifiedDateFrom(), searchDto.getLastModifiedDateTo()));
    }

    builder.and(dose.enabled.eq(true));
    return builder;
  }
}
