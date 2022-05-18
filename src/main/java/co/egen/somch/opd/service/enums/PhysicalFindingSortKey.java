package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum PhysicalFindingSortKey {
  DYNAMIC_GROUP_NAME("physicalFinding.dynamicGroupName", "dynamicGroupName"),
  DYNAMIC_GROUP_DETAIL_NAME("physicalFinding.dynamicGroupDetailName", "dynamicGroupDetailName"),
  DYNAMIC_GROUP_DETAIL_RELATION_NAME("physicalFinding.dynamicGroupDetailRelationName", "dynamicGroupDetailRelationName"),
  SERIAL_NO("physicalFinding.serialNo", "serialNo"),
  EYE_INDICATOR("physicalFinding.eyeIndicator", "eyeIndicator"),
  OTHER_VALUE("physicalFinding.otherValue", "otherValue");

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
