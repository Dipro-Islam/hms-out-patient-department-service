package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum PrescriptionMedicationSortKey {
  PRESCRIPTION_ID("prescriptionId", "prescriptionId"),
  PRESCRIPTION_NC_ID("prescriptionNcId", "prescriptionNcId"),
  ADMISSION_ID("admissionId", "admissionId"),
  ITEM_ID("itemId", "itemId"),
  ITEM_NAME("itemName", "itemName"),
  MEDICINE_PACK_TYPE_ID("medicinePackTypeId", "medicinePackTypeId"),
  MEDICINE_PACK_TYPE_NAME("medicinePackTypeName", "medicinePackTypeName"),
  GENERIC_ID("genericId", "genericId"),
  GENERIC_NAME("genericName", "genericName"),
  BRAND_ID("brandId", "brandId"),
  BRAND_NAME("brandName", "brandName"),
  ROUTE_ID("routeId", "routeId"),
  ROUTE_NAME("routeName", "routeName"),
  CONTINUE_INDICATOR("continueIndicator", "continueIndicator"),
  DETAIL_NOTE("detailNote", "detailNote"),
  MIX_DOSE_INDICATOR("mixDoseIndicator", "mixDoseIndicator"),
  MIX_DOSE_REFERENCE_ID("mixDoseReferenceId", "mixDoseReferenceId"),
  MIX_MEDICATION_SEQUENCE("mixMedicationSequence", "mixMedicationSequence"),
  CREATED_DATE("createdDate", "createdDate"),
  LAST_MODIFIED_DATE("lastModifiedDate", "lastModifiedDate");


  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  PrescriptionMedicationSortKey(String paramSortKey, String querySortKey) {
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
    PrescriptionMedicationSortKey[] sortKeys = PrescriptionMedicationSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
