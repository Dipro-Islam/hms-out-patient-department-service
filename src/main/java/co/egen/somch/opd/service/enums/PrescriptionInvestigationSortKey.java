package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum PrescriptionInvestigationSortKey {
  //todo PrescriptionInvestigationSortKey
  PRESCRIPTION_ID("prescriptionId", "prescriptionId"),
  PRESCRIPTION_NC_ID("prescriptionNcId", "prescriptionNcId"),
  ADMISSION_ID("admissionId", "admissionId"),
  PRESCRIBED_BY_ID("prescribedById", "prescribedById"),
  PRESCRIBED_BY_NAME("prescribedByName", "prescribedByName"),
  PATIENT_ID("patientId", "patientId"),
  PATIENT_REG_ID("patientRegId", "patientRegId"),
  CHRONIC_DISEASE_ID("chronicDiseaseId", "chronicDiseaseId"),
  CHRONIC_DISEASE_NAME("chronicDiseaseName", "chronicDiseaseName"),
  CHRONIC_DISEASE_SEVERITY_ID("chronicDiseaseSeverityId", "chronicDiseaseSeverityId"),
  CHRONIC_DISEASE_SEVERITY_NAME("chronicDiseaseSeverityName", "chronicDiseaseSeverityName"),
  CREATED_DATE("createdDate", "createdDate"),
  LAST_MODIFIED_DATE("lastModifiedDate", "lastModifiedDate");


  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  PrescriptionInvestigationSortKey(String paramSortKey, String querySortKey) {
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
    PrescriptionInvestigationSortKey[] sortKeys = PrescriptionInvestigationSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
