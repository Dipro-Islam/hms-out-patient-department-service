package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum PatientAllergySortKey {
  ALLERGY_NAME("patientAllergy.allergyName", "allergyName"),
  ALLERGY_SEVERITY_TEXT("patientAllergy.allergySeverityText", "allergySeverityText"),
  SEVERITY_TEXT("patientAllergy.severityText", "severityText"),
  REMARKS("patientAllergy.remarks", "remarks");

  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  PatientAllergySortKey(String paramSortKey, String querySortKey) {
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
    PatientAllergySortKey[] sortKeys = PatientAllergySortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
