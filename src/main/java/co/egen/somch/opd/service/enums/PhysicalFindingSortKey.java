package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum PhysicalFindingSortKey {
  DYNAMIC_GROUP_NAME("dynamicGroupName", "dynamicGroupName"),
  DYNAMIC_GROUP_DETAIL_NAME("dynamicGroupDetailName", "dynamicGroupDetailName"),
  DYNAMIC_GROUP_DETAIL_RELATION_NAME("dynamicGroupDetailRelationName", "dynamicGroupDetailRelationName"),
  SERIAL_NO("serialNo", "serialNo"),
  EYE_INDICATOR("eyeIndicator", "eyeIndicator"),
  OTHER_VALUE("otherValue", "otherValue"),
  CREATED_DATE("createdDate", "createdDate"),
  LAST_MODIFIED_DATE("lastModifiedDate", "lastModifiedDate");

  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  PhysicalFindingSortKey(String paramSortKey, String querySortKey) {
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
    PhysicalFindingSortKey[] sortKeys = PhysicalFindingSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
