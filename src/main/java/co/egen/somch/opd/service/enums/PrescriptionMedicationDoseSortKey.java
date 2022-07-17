package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum PrescriptionMedicationDoseSortKey {
  PRESCRIPTION_ID("prescriptionId", "prescriptionId"),
  PRESCRIPTION_MEDICATION_ID("prescriptionMedicationId", "prescriptionMedicationId"),
  PRESCRIPTION_DOSE_ID("prescriptionDoseId", "prescriptionDoseId"),
  PATIENT_ID("patientId", "patientId"),
  PATIENT_REG_ID("patientRegId", "patientRegId"),
  PRESCRIBED_BY_ID("prescribedById", "prescribedById"),
  PRESCRIBED_BY_NAME("prescribedByName", "prescribedByName"),
  CREATED_DATE("createdDate", "createdDate"),
  LAST_MODIFIED_DATE("lastModifiedDate", "lastModifiedDate");

  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  PrescriptionMedicationDoseSortKey(String paramSortKey, String querySortKey) {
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
    PrescriptionMedicationDoseSortKey[] sortKeys = PrescriptionMedicationDoseSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
