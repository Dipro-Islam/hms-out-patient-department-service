package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PrescriptionEyeSearchDto;
import co.egen.somch.opd.entity.QPrescriptionEye;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class PrescriptionEyePredicateService {
  private static final QPrescriptionEye prescriptionEye = QPrescriptionEye.prescriptionEye;

  public static Predicate getPrescriptionEyePredicate(PrescriptionEyeSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getPrescriptionNcId())) {
      builder.and(prescriptionEye.prescriptionNcId.eq(searchDto.getPrescriptionNcId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionId())) {
      builder.and(prescriptionEye.prescriptionId.eq(searchDto.getPrescriptionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAdmissionId())) {
      builder.and(prescriptionEye.admissionId.eq(searchDto.getAdmissionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAxisLeftDailyValue())) {
      builder.and(prescriptionEye.axisLeftDailyValue.eq(searchDto.getAxisLeftDailyValue()));
    }
    if (!StringUtils.isEmpty(searchDto.getAxisRightDailyValue())) {
      builder.and(prescriptionEye.axisRightDailyValue.eq(searchDto.getAxisRightDailyValue()));
    }
    if (!StringUtils.isEmpty(searchDto.getCylinderLensLeftDailyValue())) {
      builder.and(prescriptionEye.cylinderLensLeftDailyValue.containsIgnoreCase(searchDto.getCylinderLensLeftDailyValue()));
    }
    if (!StringUtils.isEmpty(searchDto.getCylinderLensRightDailyValue())) {
      builder.and(prescriptionEye.cylinderLensRightDailyValue.eq(searchDto.getCylinderLensRightDailyValue()));
    }
    if (!StringUtils.isEmpty(searchDto.getSphericLensLeftDailyValue())) {
      builder.and(prescriptionEye.sphericLensLeftDailyValue.eq(searchDto.getSphericLensLeftDailyValue()));
    }
    if (!StringUtils.isEmpty(searchDto.getSphericLensRightDailyValue())) {
      builder.and(prescriptionEye.sphericLensRightDailyValue.eq(searchDto.getSphericLensRightDailyValue()));
    }
    if (!StringUtils.isEmpty(searchDto.getVisualAcuityLeftDailyValue())) {
      builder.and(prescriptionEye.visualAcuityLeftDailyValue.eq(searchDto.getVisualAcuityLeftDailyValue()));
    }
    if (!StringUtils.isEmpty(searchDto.getVisualAcuityRightDailyValue())) {
      builder.and(prescriptionEye.visualAcuityRightDailyValue.eq(searchDto.getVisualAcuityRightDailyValue()));
    }
    if (!StringUtils.isEmpty(searchDto.getAxisLeftNormalValue())) {
      builder.and(prescriptionEye.axisLeftNormalValue.eq(searchDto.getAxisLeftNormalValue()));
    }
    if (!StringUtils.isEmpty(searchDto.getAxisRightNormalValue())) {
      builder.and(prescriptionEye.axisRightNormalValue.eq(searchDto.getAxisRightNormalValue()));
    }
    if (!StringUtils.isEmpty(searchDto.getCylinderLensLeftNormalValue())) {
      builder.and(prescriptionEye.cylinderLensLeftNormalValue.eq(searchDto.getCylinderLensLeftNormalValue()));
    }
    if (!StringUtils.isEmpty(searchDto.getCylinderLensRightNormalValue())) {
      builder.and(prescriptionEye.cylinderLensRightNormalValue.eq(searchDto.getCylinderLensRightNormalValue()));
    }
    if (!StringUtils.isEmpty(searchDto.getSphericLensLeftNormalValue())) {
      builder.and(prescriptionEye.sphericLensLeftNormalValue.eq(searchDto.getSphericLensLeftNormalValue()));
    }
    if (!StringUtils.isEmpty(searchDto.getSphericLensRightNormalValue())) {
      builder.and(prescriptionEye.sphericLensRightNormalValue.eq(searchDto.getSphericLensRightNormalValue()));
    }

    if (!StringUtils.isEmpty(searchDto.getVisualAcuityLeftNormalValue())) {
      builder.and(prescriptionEye.visualAcuityLeftNormalValue.eq(searchDto.getVisualAcuityLeftNormalValue()));
    }
    if (!StringUtils.isEmpty(searchDto.getVisualAcuityRightNormalValue())) {
      builder.and(prescriptionEye.visualAcuityRightNormalValue.eq(searchDto.getVisualAcuityRightNormalValue()));
    }
    if (!StringUtils.isEmpty(searchDto.getAddLeft())) {
      builder.and(prescriptionEye.addLeft.eq(searchDto.getAddLeft()));
    }
    if (!StringUtils.isEmpty(searchDto.getAddRight())) {
      builder.and(prescriptionEye.addRight.eq(searchDto.getAddRight()));
    }
    if (Objects.nonNull(searchDto.getIndicator())) {
      builder.and(prescriptionEye.indicator.eq(searchDto.getIndicator()));
    }
    if (!StringUtils.isEmpty(searchDto.getRemarksTxt())) {
      builder.and(prescriptionEye.remarksTxt.eq(searchDto.getRemarksTxt()));
    }
    if (!StringUtils.isEmpty(searchDto.getGlassType())) {
      builder.and(prescriptionEye.glassType.eq(searchDto.getGlassType()));
    }
    if (!StringUtils.isEmpty(searchDto.getUsageType())) {
      builder.and(prescriptionEye.usageType.eq(searchDto.getUsageType()));
    }
    
    builder.and(prescriptionEye.enabled.eq(true));
    return builder;
  }
}
