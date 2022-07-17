package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum LookupDetailSortKey {
  NAME("name", "name"),
  SERIAL_NO("serialNo", "serialNo"),
  OPD_LOOKUP_ID("opdLookupId", "opdLookupId"),
  PARENT_OPD_LOOKUP_DETAIL_ID("parentOpdLookupDetailId", "parentOpdLookupDetailId"),
  DEFAULT_INDICATOR("defaultIndicator", "defaultIndicator"),
  CREATED_DATE("createdDate", "createdDate"),
  LAST_MODIFIED_DATE("lastModifiedDate", "lastModifiedDate");

  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  LookupDetailSortKey(String paramSortKey, String querySortKey) {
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
    LookupDetailSortKey[] sortKeys = LookupDetailSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
