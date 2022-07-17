package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum DoctorRoomLogSortKey {
  ROOM_NAME("roomName", "roomName"),
  DEPARTMENT_NAME("departmentName", "departmentName"),
  IN_OUT_STATUS("inoutStatus", "inoutStatus"),
  CREATED_DATE("createdDate", "createdDate"),
  LAST_MODIFIED_DATE("lastModifiedDate", "lastModifiedDate");

  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  DoctorRoomLogSortKey(String paramSortKey, String querySortKey) {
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
    DoctorRoomLogSortKey[] sortKeys = DoctorRoomLogSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
