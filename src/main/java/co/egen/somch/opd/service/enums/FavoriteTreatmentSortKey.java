package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum FavoriteTreatmentSortKey {
  DOCTOR_ID("doctorId", "doctorId"),
  DEPARTMENT_ID("departmentId", "departmentId"),
  GENERIC_NAME("genericName", "genericName"),
  MEDICINE_NAME("medicineName", "medicineName");

  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  FavoriteTreatmentSortKey(String paramSortKey, String querySortKey) {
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
    FavoriteTreatmentSortKey[] sortKeys = FavoriteTreatmentSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
