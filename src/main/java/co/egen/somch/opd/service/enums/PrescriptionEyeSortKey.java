package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum PrescriptionEyeSortKey {
  PRESCRIPTION_ID("prescriptionId", "prescriptionId"),
  ADMISSION_ID("admissionId", "admissionId"),
  AXIS_LEFT_DAILY_VALUE("axisLeftDailyValue", "axisLeftDailyValue"),
  AXIS_RIGHT_DAILY_VALUE("axisRightDailyValue", "axisRightDailyValue"),
  CYLINDER_LENS_LEFT_DAILY_VALUE("cylinderLensLeftDailyValue", "cylinderLensLeftDailyValue"),
  CYLINDER_LENS_RIGHT_DAILY_VALUE("cylinderLensRightDailyValue", "cylinderLensRightDailyValue"),
  SPHERIC_LENS_LEFT_DAILY_VALUE("sphericLensLeftDailyValue", "sphericLensLeftDailyValue"),
  SPHERIC_LENS_RIGHT_DAILY_VALUE("sphericLensRightDailyValue", "sphericLensRightDailyValue"),
  VISUAL_ACUITY_LEFT_DAILY_VALUE("visualAcuityLeftDailyValue", "visualAcuityLeftDailyValue"),
  VISUAL_ACUITY_RIGHT_DAILY_VALUE("visualAcuityRightDailyValue", "visualAcuityRightDailyValue"),
  AXIS_LEFT_NORMAL_VALUE("axisLeftNormalValue", "axisLeftNormalValue"),
  AXIS_RIGHT_NORMAL_VALUE("axisRightNormalValue", "axisRightNormalValue"),
  CYLINDER_LENS_LEFT_NORMAL_VALUE("cylinderLensLeftNormalValue", "cylinderLensLeftNormalValue"),
  CYLINDER_LENS_RIGHT_NORMAL_VALUE("cylinderLensRightNormalValue", "cylinderLensRightNormalValue"),
  SPHERIC_LENS_LEFT_NORMAL_VALUE("sphericLensLeftNormalValue", "sphericLensLeftNormalValue"),
  SPHERIC_LENS_RIGHT_NORMAL_VALUE("sphericLensRightNormalValue", "sphericLensRightNormalValue"),
  VISUAL_ACUITY_LEFT_NORMAL_VALUE("visualAcuityLeftNormalValue", "visualAcuityLeftNormalValue"),
  VISUAL_ACUITY_RIGHT_NORMAL_VALUE("visualAcuityRightNormalValue", "visualAcuityRightNormalValue"),
  ADD_LEFT("addLeft", "addLeft"),
  ADD_RIGHT("addRight", "addRight"),
  INDICATOR("indicator", "indicator"),
  REMARKS_TXT("remarksTxt", "remarksTxt"),
  GLASS_TYPE("glassType", "glassType"),
  USAGE_TYPE("usageType", "usageType"),
  CREATED_DATE("createdDate", "createdDate"),
  LAST_MODIFIED_DATE("lastModifiedDate", "lastModifiedDate");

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
