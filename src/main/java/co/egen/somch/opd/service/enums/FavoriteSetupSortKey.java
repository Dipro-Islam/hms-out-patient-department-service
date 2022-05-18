package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum FavoriteSetupSortKey {
  NAME("favoriteSetup.name", "name"),
  DEPARTMENT_NAME("favoriteSetup.departmentName", "departmentName"),
  FAVOURITE_VALUE("favoriteSetup.favouriteValue", "favouriteValue"),
  DOSAGE("favoriteSetup.dosage", "dosage"),
  DURATION("favoriteSetup.duration", "duration"),
  MEDICINE_INSTRUCTION("favoriteSetup.medicineInstruction", "medicineInstruction"),
  ROUTE("favoriteSetup.route", "route"),
  CONTINUE_INDICATOR("favoriteSetup.continueIndicator", "continueIndicator"),
  ITEM_QUANTITY("favoriteSetup.itemQuantity", "itemQuantity"),
  STRENGTH("favoriteSetup.strength", "strength"),
  DEPARTMENT_STATUS("favoriteSetup.departmentStatus", "departmentStatus"),
  GENERIC_BARCODE("favoriteSetup.genericBarcode", "genericBarcode");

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
