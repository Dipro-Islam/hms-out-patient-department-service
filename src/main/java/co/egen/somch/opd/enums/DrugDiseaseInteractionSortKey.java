package co.egen.somch.opd.enums;

import java.util.HashMap;
import java.util.Map;

public enum DrugDiseaseInteractionSortKey {
  DRUG_NAME("drug_disease.drugName", "drugName"),
  DISEASE_NAME("drug_disease.diseaseName", "diseaseName"),
  INTERACTION_ALERT_MESSAGE("drug_disease.interactionAlertMessage", "interactionAlertMessage"),
  SEVERITY_INDICATOR("drug_disease.severityIndicator", "severityIndicator"),
  SEVERITY_TEXT("drug_disease.severityText", "severityText");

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
