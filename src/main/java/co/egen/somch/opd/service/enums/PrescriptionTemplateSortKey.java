package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum PrescriptionTemplateSortKey {
  TEMPLATE_LINK("templateLink", "templateLink"),
  NAME("name", "name"),
  TEMPLATE_TYPE("templateType", "templateType"),
  DEPARTMENT_ID("departmentId", "departmentId"),
  DOCTOR_ROOM_LOG_ID("doctorRoomLogId", "doctorRoomLogId"),
  IPD_INDICATOR("ipdIndicator", "ipdIndicator"),
  DENTAL_TREATMENT("dentalTreatment", "dentalTreatment"),
  DISCHARGE_INDICATOR("dischargeIndicator", "dischargeIndicator"),
  OT_NOTE_INDICATOR("otNoteIndicator", "otNoteIndicator"),
  DISCHARGE_NOTE("dischargeNote", "dischargeNote"),
  PRE_OT_NOTE("preOtNote", "preOtNote"),
  POST_OT_NOTE("postOtNote", "postOtNote"),
  GLOBAL_INDICATOR("globalIndicator", "globalIndicator"),
  CREATED_DATE("createdDate", "createdDate"),
  LAST_MODIFIED_DATE("lastModifiedDate", "lastModifiedDate");

  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  PrescriptionTemplateSortKey(String paramSortKey, String querySortKey) {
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
    PrescriptionTemplateSortKey[] sortKeys = PrescriptionTemplateSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
