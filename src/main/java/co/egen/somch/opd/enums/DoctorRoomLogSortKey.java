package co.egen.somch.opd.enums;

import java.util.HashMap;
import java.util.Map;

public enum DoctorRoomLogSortKey {
  ROOM_NAME("doctor_room_log.roomName", "roomName"),
  DEPARTMENT_NAME("doctor_room_log.departmentName", "departmentName"),
  IN_OUT_STATUS("doctor_room_log.inoutStatus", "inoutStatus");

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
