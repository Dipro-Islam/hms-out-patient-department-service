package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum PrescriptionInvestigationSortKey {
  PRESCRIPTION_ID("prescriptionId", "prescriptionId"),
  PRESCRIPTION_NC_ID("prescriptionNcId", "prescriptionNcId"),
  ADMISSION_ID("admissionId", "admissionId"),
  PRESCRIBED_BY_ID("prescribedById", "prescribedById"),
  PRESCRIBED_BY_NAME("prescribedByName", "prescribedByName"),
  PATIENT_ID("patientId", "patientId"),
  PATIENT_REG_ID("patientRegId", "patientRegId"),
  INVESTIGATION_ID("investigationId", "investigationId"),
  INVESTIGATION_NAME("investigationName", "investigationName"),
  INVESTIGATION_FINDING_ID("investigationFindingId", "investigationFindingId"),
  INVESTIGATION_FINDING_NAME("investigationFindingName", "investigationFindingName"),
  INVESTIGATION_FINDING_NOTE("investigationFindingNote", "investigationFindingNote"),
  INVESTIGATION_TYPE("investigationType", "investigationType"),
  REPORT_DEPARTMENT("reportDepartment", "reportDepartment"),
  REPORT_DELIVERY_STATUS("reportDeliveryStatus", "reportDeliveryStatus"),
  REPORT_ID("reportId", "reportId"),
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
