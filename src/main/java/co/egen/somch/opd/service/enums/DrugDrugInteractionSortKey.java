package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum DrugDrugInteractionSortKey {
  DRUG_NAME("drugDrug.drugName", "drugName"),
  DISEASE_NAME("drugDrug.interactDrugName", "interactDrugName"),
  INTERACTION_ALERT_MESSAGE("drugDrug.interactionAlertMsg", "interactionAlertMsg"),
  SEVERITY_INDICATOR("drugDrug.severityInd", "severityInd"),
  SEVERITY_TEXT("drugDrug.severityText", "severityText");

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
