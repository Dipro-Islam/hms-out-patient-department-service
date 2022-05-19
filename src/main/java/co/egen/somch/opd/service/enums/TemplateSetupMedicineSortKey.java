package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum TemplateSetupMedicineSortKey {
  BRAND_NAME("brandName", "brandName"),
  DURATION("duration", "duration"),
  DOSAGE("dosage", "dosage"),
  GENERIC_NAME("genericName", "genericName"),
  IN_REPORT_SERIAL("inReportSerial", "inReportSerial"),
  ITEM_DETAIL_ID("itemDetailId", "itemDetailId"),
  ITEM_QUANTITY("itemQuantity", "itemQuantity"),
  MEDICINE_COMMENT("medicineComment", "medicineComment"),
  PRESCRIPTION_DATA_TYPE("prescriptionDataType", "prescriptionDataType"),
  RELATION_WITH_MEAL("relationWithMeal", "relationWithMeal"),
  ROUTE("route", "route"),
  STRENGTH("strength", "strength"),
  TEMPLATE_SETUP_ID("templateSetupId", "templateSetupId"),
  CONTINUE_INDICATOR("continueIndicator", "continueIndicator"),
  DURATION_COMMENT("durationComment", "durationComment"),
  DURATION_MONITOR_UNIT("durationMonitorUnit", "durationMonitorUnit"),
  MIX_MEDICINE_INDICATOR("mixMedicineIndicator", "mixMedicineIndicator"),
  SINGLE_MEDICINE_QUANTITY_INDICATOR("singleMedicineQuantityIndicator", "singleMedicineQuantityIndicator"),
  PACK_TYPE("packType", "packType"),
  MULTI_DOSE_INDICATOR("multiDoseIndicator", "multiDoseIndicator"),
  BRAND_NAME_UNIQUE_ID("brandNameUniqueId", "brandNameUniqueId"),
  ADDITIONAL_NOTE("additionalNote", "additionalNote");

  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  TemplateSetupMedicineSortKey(String paramSortKey, String querySortKey) {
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
    TemplateSetupMedicineSortKey[] sortKeys = TemplateSetupMedicineSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
