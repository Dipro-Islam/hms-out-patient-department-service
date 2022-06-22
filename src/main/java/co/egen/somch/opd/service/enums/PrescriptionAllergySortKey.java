package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum PrescriptionAllergySortKey {
  PRESCRIPTION_ID("prescriptionId", "prescriptionId"),
  PRESCRIPTION_NC_ID("prescriptionNcId", "prescriptionNcId"),
  PRESCRIBED_BY_ID("prescribedById", "prescribedById"),
  PRESCRIBED_BY_NAME("prescribedByName", "prescribedByName"),
  PATIENT_ID("patientId", "patientId"),
  PATIENT_REG_ID("patientRegId", "patientRegId"),
  ADMISSION_ID("admissionId", "admissionId"),
  ALLERGY_DATE("allergyDate", "allergyDate"),
  DOCTOR_ID("doctorId", "doctorId"),
  ALLERGY_ID("allergyId", "allergyId"),
  ALLERGY_NAME("allergyName", "allergyName"),
  ALLERGY_SEVERITY_ID("allergySeverityId", "allergySeverityId"),
  ALLERGY_SEVERITY_NAME("allergySeverityName", "allergySeverityName"),
  ALLERGY_TYPE("allergyType", "allergyType"),
  CREATED_DATE("createdDate", "createdDate"),
  LAST_MODIFIED_DATE("lastModifiedDate", "lastModifiedDate");


  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  PrescriptionAllergySortKey(String paramSortKey, String querySortKey) {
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
    PrescriptionAllergySortKey[] sortKeys = PrescriptionAllergySortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
