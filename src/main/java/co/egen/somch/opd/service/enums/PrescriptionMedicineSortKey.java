package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum PrescriptionMedicineSortKey {
  PRESCRIPTION_ID("prescriptionMedicine.prescriptionId", "prescriptionId"),
  ADMISSION_ID("prescriptionMedicine.admissionId", "admissionId"),
  ITEM_DETAIL_ID("prescriptionMedicine.itemDetailId", "itemDetailId"),
  ITEM_NAME("prescriptionMedicine.itemName", "itemName"),
  PACK_TYPE("prescriptionMedicine.packType", "packType"),
  DOSAGE("prescriptionMedicine.dosage", "dosage"),
  DURATION("prescriptionMedicine.duration", "duration"),
  BRAND_ID("prescriptionMedicine.brandId", "brandId"),
  BRAND_NAME("prescriptionMedicine.brandName", "brandName"),
  IN_REPORT_SERIAL("prescriptionMedicine.inReportSerial", "inReportSerial"),
  QUANTITY("prescriptionMedicine.quantity", "quantity"),
  MEDICINE_COMMENT("prescriptionMedicine.medicineComment", "medicineComment"),
  RELATION_WITH_MEAL("prescriptionMedicine.relationWithMeal", "relationWithMeal"),
  ROUTE("prescriptionMedicine.route", "route"),
  STRENGTH("prescriptionMedicine.strength", "strength"),
  CONTINUE_INDICATOR("prescriptionMedicine.continueIndicator", "continueIndicator"),
  DURATION_COMMENT("prescriptionMedicine.durationComment", "durationComment"),
  DURATION_MEASUREMENT_UNIT("prescriptionMedicine.durationMeasurementUnit", "durationMeasurementUnit"),
  MEDICINE_DELIVERY_STATUS("prescriptionMedicine.medicineDeliveryStatus", "medicineDeliveryStatus"),
  MIX_MEDICINE_INDICATOR("prescriptionMedicine.mixMedicineIndicator", "mixMedicineIndicator"),
  MIX_MEDICINE_GROUP("prescriptionMedicine.mixMedicineGroup", "mixMedicineGroup"),
  DOCTOR_ID("prescriptionMedicine.doctorId", "doctorId"),
  DOCTOR_NAME("prescriptionMedicine.doctorName", "doctorName"),
  NURSE_ENTRY_INDICATOR("prescriptionMedicine.nurseEntryIndicator", "nurseEntryIndicator"),
  NURSE_ID("prescriptionMedicine.nurseId", "nurseId"),
  NURSE_NAME("prescriptionMedicine.nurseName", "nurseName"),
  SINGLE_MEDICINE_QUANTITY_INDICATOR("prescriptionMedicine.singleMedicineQuantityIndicator", "singleMedicineQuantityIndicator"),
  MULTI_DOSE_INDICATOR("prescriptionMedicine.multiDoseIndicator", "multiDoseIndicator"),
  ADDITIONAL_NOTE("prescriptionMedicine.additionalNote", "additionalNote"),
  MIX_MED_GROUP_NO("prescriptionMedicine.mixMedGroupNo", "mixMedGroupNo"),
  MIX_MED_GROUP_SEQUENCE("prescriptionMedicine.mixMedGroupSequence", "mixMedGroupSequence"),
  OT_NOTE_TYPE("prescriptionMedicine.otNoteType", "otNoteType"),
  OT_REQUEST_ID("prescriptionMedicine.otRequestId", "otRequestId");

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
