package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum PrescriptionDetailSortKey {
  PRESCRIPTION_ID("prescriptionId", "prescriptionId"),
  ADMISSION_ID("admissionId", "admissionId"),
  HEAD_ID("headId", "headId"),
  PRESCRIPTION_DATA("prescriptionData", "prescriptionData"),
  FINDING("finding", "finding"),
  QUANTITY("quantity", "quantity"),
  BILLING_INDICATOR("billingIndicator", "billingIndicator"),
  DENTAL_TREATMENT_STEP("dentalTreatmentStep", "dentalTreatmentStep"),
  REPORT_DELIVERY_STATUS("reportDeliveryStatus", "reportDeliveryStatus"),
  DENTAL_TREATMENT_PLAN("dentalTreatmentPlan", "dentalTreatmentPlan"),
  OT_NOTE_TYPE("otNoteType", "otNoteType"),
  OT_REQUEST_ID("otRequestId", "otRequestId"),
  UPDATE_PRESCRIPTION_DATA("updatePrescriptionData", "updatePrescriptionData"),
  CREATED_DATE("createdDate", "createdDate"),
  LAST_MODIFIED_DATE("lastModifiedDate", "lastModifiedDate");

  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  PrescriptionDetailSortKey(String paramSortKey, String querySortKey) {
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
    PrescriptionDetailSortKey[] sortKeys = PrescriptionDetailSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
