package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum LookupDetailRelationSortKey {
  ID("id", "id"),
  FIRST_LOOKUP_DETAIL_ID("firstLookupDetailId", "firstLookupDetailId"),
  FIRST_LOOKUP_DETAIL_NAME("firstLookupDetailName", "firstLookupDetailName"),
  FIRST_LOOKUP_ENUM_KEY("firstLookupEnumKey", "firstLookupEnumKey"),
  FIRST_LOOKUP_ENUM_VALUE("firstLookupEnumValue", "firstLookupEnumValue"),
  FIRST_LOOKUP_DETAIL_TYPE("firstLookupDetailType", "firstLookupDetailType"),
  SECOND_LOOKUP_DETAIL_ID("secondLookupDetailId", "secondLookupDetailId"),
  SECOND_LOOKUP_DETAIL_NAME("secondLookupDetailName", "secondLookupDetailName"),
  SECOND_LOOKUP_ENUM_KEY("secondLookupEnumKey", "secondLookupEnumKey"),
  SECOND_LOOKUP_ENUM_VALUE("secondLookupEnumValue", "secondLookupEnumValue"),
  SECOND_LOOKUP_DETAIL_TYPE("secondLookupDetailType", "secondLookupDetailType");

  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  LookupDetailRelationSortKey(String paramSortKey, String querySortKey) {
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
    LookupDetailRelationSortKey[] sortKeys = LookupDetailRelationSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
