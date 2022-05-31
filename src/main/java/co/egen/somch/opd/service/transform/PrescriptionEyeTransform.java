package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.dto.PrescriptionEyeDto;
import co.egen.somch.opd.entity.PrescriptionEye;

import java.util.Objects;

import static co.egen.somch.opd.service.transform.PrescriptionTransform.preparePrescriptionDto;

public class PrescriptionEyeTransform {
  public static PrescriptionEyeDto preparePrescriptionEyeDto(PrescriptionEye prescriptionEye, PrescriptionEyeDto.PrescriptionEyeDtoBuilder builderDto) {
    return builderDto
        .id(prescriptionEye.getId())
        .prescriptionNcId(prescriptionEye.getPrescriptionNcId())
        .prescriptionDto(Objects.nonNull(prescriptionEye.getPrescription()) ?
            preparePrescriptionDto(prescriptionEye.getPrescription(), PrescriptionDto.builder()) : null)
        .prescriptionId(prescriptionEye.getPrescriptionId())
        .admissionId(prescriptionEye.getAdmissionId())
        .axisLeftDailyValue(prescriptionEye.getAxisLeftDailyValue())
        .axisRightDailyValue(prescriptionEye.getAxisRightDailyValue())
        .cylinderLensLeftDailyValue(prescriptionEye.getCylinderLensLeftDailyValue())
        .cylinderLensRightDailyValue(prescriptionEye.getCylinderLensRightDailyValue())
        .sphericLensLeftDailyValue(prescriptionEye.getSphericLensLeftDailyValue())
        .sphericLensRightDailyValue(prescriptionEye.getSphericLensRightDailyValue())
        .visualAcuityLeftDailyValue(prescriptionEye.getVisualAcuityLeftDailyValue())
        .visualAcuityRightDailyValue(prescriptionEye.getVisualAcuityRightDailyValue())
        .axisLeftNormalValue(prescriptionEye.getAxisLeftNormalValue())
        .axisRightNormalValue(prescriptionEye.getAxisRightNormalValue())
        .cylinderLensLeftNormalValue(prescriptionEye.getCylinderLensLeftNormalValue())
        .cylinderLensRightNormalValue(prescriptionEye.getCylinderLensRightNormalValue())
        .sphericLensLeftNormalValue(prescriptionEye.getSphericLensLeftNormalValue())
        .sphericLensRightNormalValue(prescriptionEye.getSphericLensRightNormalValue())
        .visualAcuityLeftNormalValue(prescriptionEye.getVisualAcuityLeftNormalValue())
        .visualAcuityRightNormalValue(prescriptionEye.getVisualAcuityRightNormalValue())
        .addLeft(prescriptionEye.getAddLeft())
        .addRight(prescriptionEye.getAddRight())
        .indicator(prescriptionEye.getIndicator())
        .remarksTxt(prescriptionEye.getRemarksTxt())
        .glassType(prescriptionEye.getGlassType())
        .usageType(prescriptionEye.getUsageType())
        .createdDate(prescriptionEye.getCreatedDate())
        .lastModifiedDate(prescriptionEye.getLastModifiedDate())
        .build();
  }

  public static PrescriptionEye preparePrescriptionEye(PrescriptionEye.PrescriptionEyeBuilder builder, PrescriptionEyeDto prescriptionEyeDto) {
    return builder
        .id(prescriptionEyeDto.getId())
        .prescriptionNcId(prescriptionEyeDto.getPrescriptionNcId())
        .prescriptionId(prescriptionEyeDto.getPrescriptionId())
        .admissionId(prescriptionEyeDto.getAdmissionId())
        .axisLeftDailyValue(prescriptionEyeDto.getAxisLeftDailyValue())
        .axisRightDailyValue(prescriptionEyeDto.getAxisRightDailyValue())
        .cylinderLensLeftDailyValue(prescriptionEyeDto.getCylinderLensLeftDailyValue())
        .cylinderLensRightDailyValue(prescriptionEyeDto.getCylinderLensRightDailyValue())
        .sphericLensLeftDailyValue(prescriptionEyeDto.getSphericLensLeftDailyValue())
        .sphericLensRightDailyValue(prescriptionEyeDto.getSphericLensRightDailyValue())
        .visualAcuityLeftDailyValue(prescriptionEyeDto.getVisualAcuityLeftDailyValue())
        .visualAcuityRightDailyValue(prescriptionEyeDto.getVisualAcuityRightDailyValue())
        .axisLeftNormalValue(prescriptionEyeDto.getAxisLeftNormalValue())
        .axisRightNormalValue(prescriptionEyeDto.getAxisRightNormalValue())
        .cylinderLensLeftNormalValue(prescriptionEyeDto.getCylinderLensLeftNormalValue())
        .cylinderLensRightNormalValue(prescriptionEyeDto.getCylinderLensRightNormalValue())
        .sphericLensLeftNormalValue(prescriptionEyeDto.getSphericLensLeftNormalValue())
        .sphericLensRightNormalValue(prescriptionEyeDto.getSphericLensRightNormalValue())
        .visualAcuityLeftNormalValue(prescriptionEyeDto.getVisualAcuityLeftNormalValue())
        .visualAcuityRightNormalValue(prescriptionEyeDto.getVisualAcuityRightNormalValue())
        .addLeft(prescriptionEyeDto.getAddLeft())
        .addRight(prescriptionEyeDto.getAddRight())
        .indicator(prescriptionEyeDto.getIndicator())
        .remarksTxt(prescriptionEyeDto.getRemarksTxt())
        .glassType(prescriptionEyeDto.getGlassType())
        .usageType(prescriptionEyeDto.getUsageType())
        .build();
  }

  public static void preparePrescriptionEye(PrescriptionEye prescriptionEye, PrescriptionEyeDto prescriptionEyeDto) {
    prescriptionEye.setPrescriptionNcId(prescriptionEyeDto.getPrescriptionNcId());
    prescriptionEye.setPrescriptionId(prescriptionEyeDto.getPrescriptionId());
    prescriptionEye.setAdmissionId(prescriptionEyeDto.getAdmissionId());
    prescriptionEye.setAxisLeftDailyValue(prescriptionEyeDto.getAxisLeftDailyValue());
    prescriptionEye.setAxisRightDailyValue(prescriptionEyeDto.getAxisRightDailyValue());
    prescriptionEye.setCylinderLensLeftDailyValue(prescriptionEyeDto.getCylinderLensLeftDailyValue());
    prescriptionEye.setCylinderLensRightDailyValue(prescriptionEyeDto.getCylinderLensRightDailyValue());
    prescriptionEye.setSphericLensLeftDailyValue(prescriptionEyeDto.getSphericLensLeftDailyValue());
    prescriptionEye.setSphericLensRightDailyValue(prescriptionEyeDto.getSphericLensRightDailyValue());
    prescriptionEye.setVisualAcuityLeftDailyValue(prescriptionEyeDto.getVisualAcuityLeftDailyValue());
    prescriptionEye.setVisualAcuityRightDailyValue(prescriptionEyeDto.getVisualAcuityRightDailyValue());
    prescriptionEye.setAxisLeftNormalValue(prescriptionEyeDto.getAxisLeftNormalValue());
    prescriptionEye.setAxisRightNormalValue(prescriptionEyeDto.getAxisRightNormalValue());
    prescriptionEye.setCylinderLensLeftNormalValue(prescriptionEyeDto.getCylinderLensLeftNormalValue());
    prescriptionEye.setCylinderLensRightNormalValue(prescriptionEyeDto.getCylinderLensRightNormalValue());
    prescriptionEye.setSphericLensLeftNormalValue(prescriptionEyeDto.getSphericLensLeftNormalValue());
    prescriptionEye.setSphericLensRightNormalValue(prescriptionEyeDto.getSphericLensRightNormalValue());
    prescriptionEye.setVisualAcuityLeftNormalValue(prescriptionEyeDto.getVisualAcuityLeftNormalValue());
    prescriptionEye.setVisualAcuityRightNormalValue(prescriptionEyeDto.getVisualAcuityRightNormalValue());
    prescriptionEye.setAddLeft(prescriptionEyeDto.getAddLeft());
    prescriptionEye.setAddRight(prescriptionEyeDto.getAddRight());
    prescriptionEye.setIndicator(prescriptionEyeDto.getIndicator());
    prescriptionEye.setRemarksTxt(prescriptionEyeDto.getRemarksTxt());
    prescriptionEye.setGlassType(prescriptionEyeDto.getGlassType());
    prescriptionEye.setUsageType(prescriptionEyeDto.getUsageType());
  }
}
