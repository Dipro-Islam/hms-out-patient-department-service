package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum LookupDetailDepartmentSortKey {
  OPD_LOOKUP_DETAIL_ID("lookupDetailDepartment.opdLookupDetailId", "opdLookupDetailId"),
  DEPARTMENT_ID("lookupDetailDepartment.departmentId", "departmentId"),
  DEPARTMENT_NAME("lookupDetailDepartment.departmentName", "departmentName"),
  DEFAULT_INDICATOR("lookupDetailDepartment.defaultIndicator", "defaultIndicator");

  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  LookupDetailDepartmentSortKey(String paramSortKey, String querySortKey) {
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
    LookupDetailDepartmentSortKey[] sortKeys = LookupDetailDepartmentSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
