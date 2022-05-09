package co.egen.somch.opd.enums;

import java.util.HashMap;
import java.util.Map;

public enum ItemTypeSortKey {
  NAME("item_type.name", "name"),
  SERIAL_NO("item_type.serialNo", "serialNo"),
  PARENT_ID("item_type.parentId", "parentId");

  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  ItemTypeSortKey(String paramSortKey, String querySortKey) {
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
    ItemTypeSortKey[] sortKeys = ItemTypeSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
