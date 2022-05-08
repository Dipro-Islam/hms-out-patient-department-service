package co.egen.somch.opd.enums;

import java.util.HashMap;
import java.util.Map;

public enum FavoriteSetupSortKey {
  NAME("favorite_setup.name", "name"),
  DEPARTMENT_NAME("favorite_setup.departmentName", "departmentName"),
  FAVOURITE_VALUE("favorite_setup.favouriteValue", "favouriteValue"),
  DOSAGE("favorite_setup.dosage", "dosage"),
  DURATION("favorite_setup.duration", "duration"),
  MEDICINE_INSTRUCTION("favorite_setup.medicineInstruction", "medicineInstruction"),
  ROUTE("favorite_setup.route", "route"),
  CONTINUE_INDICATOR("favorite_setup.continueIndicator", "continueIndicator"),
  ITEM_QUANTITY("favorite_setup.itemQuantity", "itemQuantity"),
  STRENGTH("favorite_setup.strength", "strength"),
  DEPARTMENT_STATUS("favorite_setup.departmentStatus", "departmentStatus"),
  GENERIC_BARCODE("favorite_setup.genericBarcode", "genericBarcode");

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
