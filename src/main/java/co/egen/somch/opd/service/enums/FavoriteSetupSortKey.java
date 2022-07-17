package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum FavoriteSetupSortKey {
  NAME("name", "name"),
  DEPARTMENT_NAME("departmentName", "departmentName"),
  FAVOURITE_VALUE("favouriteValue", "favouriteValue"),
  DOSAGE("dosage", "dosage"),
  DURATION("duration", "duration"),
  MEDICINE_INSTRUCTION("medicineInstruction", "medicineInstruction"),
  ROUTE("route", "route"),
  CONTINUE_INDICATOR("continueIndicator", "continueIndicator"),
  ITEM_QUANTITY("itemQuantity", "itemQuantity"),
  STRENGTH("strength", "strength"),
  DEPARTMENT_STATUS("departmentStatus", "departmentStatus"),
  GENERIC_BARCODE("genericBarcode", "genericBarcode"),
  CREATED_DATE("createdDate", "createdDate"),
  LAST_MODIFIED_DATE("lastModifiedDate", "lastModifiedDate");

  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  FavoriteSetupSortKey(String paramSortKey, String querySortKey) {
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
    FavoriteSetupSortKey[] sortKeys = FavoriteSetupSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
