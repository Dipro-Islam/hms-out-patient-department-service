package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum TemplateSetupSortKey {
  TEMPLATE_LINK("templateSetup.templateLink", "templateLink"),
  NAME("templateSetup.name", "name"),
  TEMPLATE_TYPE("templateSetup.templateType", "templateType"),
  DEPARTMENT_ID("templateSetup.departmentId", "departmentId"),
  DOCTOR_ROOM_LOG_ID("templateSetup.doctorRoomLogId", "doctorRoomLogId"),
  IPD_INDICATOR("templateSetup.ipdIndicator", "ipdIndicator"),
  DENTAL_TREATMENT("templateSetup.dentalTreatment", "dentalTreatment"),
  DISCHARGE_INDICATOR("templateSetup.dischargeIndicator", "dischargeIndicator"),
  OT_NOTE_INDICATOR("templateSetup.otNoteIndicator", "otNoteIndicator"),
  DISCHARGE_NOTE("templateSetup.dischargeNote", "dischargeNote"),
  PRE_OT_NOTE("templateSetup.preOtNote", "preOtNote"),
  POST_OT_NOTE("templateSetup.postOtNote", "postOtNote"),
  GLOBAL_INDICATOR("templateSetup.globalIndicator", "globalIndicator");

  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  TemplateSetupSortKey(String paramSortKey, String querySortKey) {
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
    TemplateSetupSortKey[] sortKeys = TemplateSetupSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
