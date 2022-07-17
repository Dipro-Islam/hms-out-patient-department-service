package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum PatientDrugDiseasesInteractionSortKey {
  IDENTIFIED_DOCTOR("identifiedDoctor", "identifiedDoctor"),
  DRUG_NAME("drugName", "drugName"),
  DISEASES_NAME("diseasesName", "diseasesName"),
  SEVERITY_TEXT("severityText", "severityText"),
  INTERACTION_ALERT_MESSAGE("interactionAlertMessage", "interactionAlertMessage"),
  SEVERITY_INDICATOR("severityIndicator", "severityIndicator"),
  CREATED_DATE("createdDate", "createdDate"),
  LAST_MODIFIED_DATE("lastModifiedDate", "lastModifiedDate");

  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  PatientDrugDiseasesInteractionSortKey(String paramSortKey, String querySortKey) {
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
    PatientDrugDiseasesInteractionSortKey[] sortKeys = PatientDrugDiseasesInteractionSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
