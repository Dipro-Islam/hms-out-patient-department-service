package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum TemplateSetupDetailSortKey {
  DURATION("duration", "duration"),
  FOLLOW_UP_DATE_FROM("followUpDateFrom", "followUpDate"),
  HEAD_ID("headId", "headId"),
  IN_REPORT_SERIAL("inReportSerial", "inReportSerial"),
  PRESCRIPTION_DATA("prescriptionData", "prescriptionData"),
  PRESCRIPTION_DATA_TYPE("prescriptionDataType", "prescriptionDataType"),
  TEMPLATE_SETUP_ID("templateSetupId", "templateSetupId"),
  FINDING("finding", "finding"),
  QUANTITY("quantity", "quantity");

  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  TemplateSetupDetailSortKey(String paramSortKey, String querySortKey) {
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
    TemplateSetupDetailSortKey[] sortKeys = TemplateSetupDetailSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
