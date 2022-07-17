package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum PrescriptionMedicineSortKey {
  PRESCRIPTION_ID("prescriptionId", "prescriptionId"),
  ADMISSION_ID("admissionId", "admissionId"),
  ITEM_DETAIL_ID("itemDetailId", "itemDetailId"),
  ITEM_NAME("itemName", "itemName"),
  PACK_TYPE("packType", "packType"),
  DOSAGE("dosage", "dosage"),
  DURATION("duration", "duration"),
  BRAND_ID("brandId", "brandId"),
  BRAND_NAME("brandName", "brandName"),
  IN_REPORT_SERIAL("inReportSerial", "inReportSerial"),
  QUANTITY("quantity", "quantity"),
  MEDICINE_COMMENT("medicineComment", "medicineComment"),
  RELATION_WITH_MEAL("relationWithMeal", "relationWithMeal"),
  ROUTE("route", "route"),
  STRENGTH("strength", "strength"),
  CONTINUE_INDICATOR("continueIndicator", "continueIndicator"),
  DURATION_COMMENT("durationComment", "durationComment"),
  DURATION_MEASUREMENT_UNIT("durationMeasurementUnit", "durationMeasurementUnit"),
  MEDICINE_DELIVERY_STATUS("medicineDeliveryStatus", "medicineDeliveryStatus"),
  MIX_MEDICINE_INDICATOR("mixMedicineIndicator", "mixMedicineIndicator"),
  MIX_MEDICINE_GROUP("mixMedicineGroup", "mixMedicineGroup"),
  DOCTOR_ID("doctorId", "doctorId"),
  DOCTOR_NAME("doctorName", "doctorName"),
  NURSE_ENTRY_INDICATOR("nurseEntryIndicator", "nurseEntryIndicator"),
  NURSE_ID("nurseId", "nurseId"),
  NURSE_NAME("nurseName", "nurseName"),
  SINGLE_MEDICINE_QUANTITY_INDICATOR("singleMedicineQuantityIndicator", "singleMedicineQuantityIndicator"),
  MULTI_DOSE_INDICATOR("multiDoseIndicator", "multiDoseIndicator"),
  ADDITIONAL_NOTE("additionalNote", "additionalNote"),
  MIX_MED_GROUP_NO("mixMedGroupNo", "mixMedGroupNo"),
  MIX_MED_GROUP_SEQUENCE("mixMedGroupSequence", "mixMedGroupSequence"),
  OT_NOTE_TYPE("otNoteType", "otNoteType"),
  OT_REQUEST_ID("otRequestId", "otRequestId"),
  CREATED_DATE("createdDate", "createdDate"),
  LAST_MODIFIED_DATE("lastModifiedDate", "lastModifiedDate");

  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  PrescriptionMedicineSortKey(String paramSortKey, String querySortKey) {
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
    PrescriptionMedicineSortKey[] sortKeys = PrescriptionMedicineSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
