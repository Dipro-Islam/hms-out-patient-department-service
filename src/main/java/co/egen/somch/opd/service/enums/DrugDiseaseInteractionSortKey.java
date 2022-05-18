package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum DrugDiseaseInteractionSortKey {
  DRUG_NAME("drugDisease.drugName", "drugName"),
  DISEASE_NAME("drugDisease.diseaseName", "diseaseName"),
  INTERACTION_ALERT_MESSAGE("drugDisease.interactionAlertMessage", "interactionAlertMessage"),
  SEVERITY_INDICATOR("drugDisease.severityIndicator", "severityIndicator"),
  SEVERITY_TEXT("drugDisease.severityText", "severityText");

  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  DrugDiseaseInteractionSortKey(String paramSortKey, String querySortKey) {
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
    DrugDiseaseInteractionSortKey[] sortKeys = DrugDiseaseInteractionSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
