package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum TemplateSetupDetailSortKey {
  DURATION("templateSetupDetail.duration", "duration"),
  FOLLOW_UP_DATE_FROM("templateSetupDetail.followUpDateFrom", "followUpDate"),
  HEAD_ID("templateSetupDetail.headId", "headId"),
  IN_REPORT_SERIAL("templateSetupDetail.inReportSerial", "inReportSerial"),
  PRESCRIPTION_DATA("templateSetupDetail.prescriptionData", "prescriptionData"),
  PRESCRIPTION_DATA_TYPE("templateSetupDetail.prescriptionDataType", "prescriptionDataType"),
  TEMPLATE_SETUP_ID("templateSetupDetail.templateSetupId", "templateSetupId"),
  FINDING("templateSetupDetail.finding", "finding"),
  QUANTITY("templateSetupDetail.quantity", "quantity");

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
