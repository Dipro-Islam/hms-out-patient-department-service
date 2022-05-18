package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum PrescriptionDetailSortKey {
  PRESCRIPTION_ID("prescriptionDetail.prescriptionId", "prescriptionId"),
  ADMISSION_ID("prescriptionDetail.admissionId", "admissionId"),
  HEAD_ID("prescriptionDetail.headId", "headId"),
  PRESCRIPTION_DATA("prescriptionDetail.prescriptionData", "prescriptionData"),
  FINDING("prescriptionDetail.finding", "finding"),
  QUANTITY("prescriptionDetail.quantity", "quantity"),
  BILLING_INDICATOR("prescriptionDetail.billingIndicator", "billingIndicator"),
  DENTAL_TREATMENT_STEP("prescriptionDetail.dentalTreatmentStep", "dentalTreatmentStep"),
  REPORT_DELIVERY_STATUS("prescriptionDetail.reportDeliveryStatus", "reportDeliveryStatus"),
  DENTAL_TREATMENT_PLAN("prescriptionDetail.dentalTreatmentPlan", "dentalTreatmentPlan"),
  OT_NOTE_TYPE("prescriptionDetail.otNoteType", "otNoteType"),
  OT_REQUEST_ID("prescriptionDetail.otRequestId", "otRequestId"),
  UPDATE_PRESCRIPTION_DATA("prescriptionDetail.updatePrescriptionData", "updatePrescriptionData");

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
