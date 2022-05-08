package co.egen.somch.opd.enums;

import java.util.HashMap;
import java.util.Map;

public enum DrugDrugInteractionSortKey {
  DRUG_NAME("drug_drug.drugName", "drugName"),
  DISEASE_NAME("drug_drug.interactDrugName", "interactDrugName"),
  INTERACTION_ALERT_MESSAGE("drug_drug.interactionAlertMsg", "interactionAlertMsg"),
  SEVERITY_INDICATOR("drug_drug.severityInd", "severityInd"),
  SEVERITY_TEXT("drug_drug.severityText", "severityText");

  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  DrugDrugInteractionSortKey(String paramSortKey, String querySortKey) {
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
    DrugDrugInteractionSortKey[] sortKeys = DrugDrugInteractionSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
