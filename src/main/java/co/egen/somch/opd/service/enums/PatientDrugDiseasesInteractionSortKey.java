package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum PatientDrugDiseasesInteractionSortKey {
  IDENTIFIED_DOCTOR("patientDrugDiseases.identifiedDoctor", "identifiedDoctor"),
  DRUG_NAME("patientDrugDiseases.drugName", "drugName"),
  DISEASES_NAME("patientDrugDiseases.diseasesName", "diseasesName"),
  SEVERITY_TEXT("patientDrugDiseases.severityText", "severityText"),
  INTERACTION_ALERT_MESSAGE("patientDrugDiseases.interactionAlertMessage", "interactionAlertMessage"),
  SEVERITY_INDICATOR("patientDrugDiseases.severityIndicator", "severityIndicator");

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
