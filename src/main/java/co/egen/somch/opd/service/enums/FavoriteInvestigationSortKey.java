package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum FavoriteInvestigationSortKey {
  DOCTOR_ID("doctorId", "doctorId"),
  DEPARTMENT_ID("departmentId", "departmentId"),
  DEPARTMENT_NAME("departmentName", "departmentName"),
  INVESTIGATION_ID("investigationId", "investigationId"),
  INVESTIGATION_CODE("investigationCode", "investigationCode"),
  INVESTIGATION_NAME("investigationName", "investigationName"),
  INVESTIGATION_DEPARTMENT_TYPE("investigationDepartmentType", "investigationDepartmentType"),
  INVESTIGATION_DEPARTMENT_ID("investigationDepartmentId", "investigationDepartmentId"),
  INVESTIGATION_DEPARTMENT_NAME("investigationDepartmentName", "investigationDepartmentName"),
  INVESTIGATION_BRANCH_ID("investigationBranchId", "investigationBranchId"),
  CREATED_DATE("createdDate", "createdDate"),
  LAST_MODIFIED_DATE("lastModifiedDate", "lastModifiedDate");

  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  FavoriteInvestigationSortKey(String paramSortKey, String querySortKey) {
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
    FavoriteInvestigationSortKey[] sortKeys = FavoriteInvestigationSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
