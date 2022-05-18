package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum PrescriptionEyeSortKey {
  PRESCRIPTION_ID("prescriptionEye.prescriptionId", "prescriptionId"),
  ADMISSION_ID("prescriptionEye.admissionId", "admissionId"),
  AXIS_LEFT_DAILY_VALUE("prescriptionEye.axisLeftDailyValue", "axisLeftDailyValue"),
  AXIS_RIGHT_DAILY_VALUE("prescriptionEye.axisRightDailyValue", "axisRightDailyValue"),
  CYLINDER_LENS_LEFT_DAILY_VALUE("prescriptionEye.cylinderLensLeftDailyValue", "cylinderLensLeftDailyValue"),
  CYLINDER_LENS_RIGHT_DAILY_VALUE("prescriptionEye.cylinderLensRightDailyValue", "cylinderLensRightDailyValue"),
  SPHERIC_LENS_LEFT_DAILY_VALUE("prescriptionEye.sphericLensLeftDailyValue", "sphericLensLeftDailyValue"),
  SPHERIC_LENS_RIGHT_DAILY_VALUE("prescriptionEye.sphericLensRightDailyValue", "sphericLensRightDailyValue"),
  VISUAL_ACUITY_LEFT_DAILY_VALUE("prescriptionEye.visualAcuityLeftDailyValue", "visualAcuityLeftDailyValue"),
  VISUAL_ACUITY_RIGHT_DAILY_VALUE("prescriptionEye.visualAcuityRightDailyValue", "visualAcuityRightDailyValue"),
  AXIS_LEFT_NORMAL_VALUE("prescriptionEye.axisLeftNormalValue", "axisLeftNormalValue"),
  AXIS_RIGHT_NORMAL_VALUE("prescriptionEye.axisRightNormalValue", "axisRightNormalValue"),
  CYLINDER_LENS_LEFT_NORMAL_VALUE("prescriptionEye.cylinderLensLeftNormalValue", "cylinderLensLeftNormalValue"),
  CYLINDER_LENS_RIGHT_NORMAL_VALUE("prescriptionEye.cylinderLensRightNormalValue", "cylinderLensRightNormalValue"),
  SPHERIC_LENS_LEFT_NORMAL_VALUE("prescriptionEye.sphericLensLeftNormalValue", "sphericLensLeftNormalValue"),
  SPHERIC_LENS_RIGHT_NORMAL_VALUE("prescriptionEye.sphericLensRightNormalValue", "sphericLensRightNormalValue"),
  VISUAL_ACUITY_LEFT_NORMAL_VALUE("prescriptionEye.visualAcuityLeftNormalValue", "visualAcuityLeftNormalValue"),
  VISUAL_ACUITY_RIGHT_NORMAL_VALUE("prescriptionEye.visualAcuityRightNormalValue", "visualAcuityRightNormalValue"),
  ADD_LEFT("prescriptionEye.addLeft", "addLeft"),
  ADD_RIGHT("prescriptionEye.addRight", "addRight"),
  INDICATOR("prescriptionEye.indicator", "indicator"),
  REMARKS_TXT("prescriptionEye.remarksTxt", "remarksTxt"),
  GLASS_TYPE("prescriptionEye.glassType", "glassType"),
  USAGE_TYPE("prescriptionEye.usageType", "usageType");

  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  PrescriptionEyeSortKey(String paramSortKey, String querySortKey) {
    this.paramSortKey = paramSortKey;
    this.querySortKey = querySortKey;
  }

  public String getParamSortKey() {
    return this.paramSortKey;
  }

  public String getQuerySortKey() {
    return this.querySortKey;
  }

  static {
    PrescriptionEyeSortKey[] sortKeys = PrescriptionEyeSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
