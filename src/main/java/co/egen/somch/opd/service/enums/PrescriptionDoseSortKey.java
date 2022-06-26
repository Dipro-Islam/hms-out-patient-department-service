package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum PrescriptionDoseSortKey {
  PRESCRIPTION_ID("prescriptionId", "prescriptionId"),
  PRESCRIPTION_NC_ID("prescriptionNcId", "prescriptionNcId"),
  ADMISSION_ID("admissionId", "admissionId"),
  DOSAGE_ID("dosageId", "dosageId"),
  DOSAGE_NAME("dosageName", "dosageName"),
  DOSAGE_QUANTITY("dosageQuantity", "dosageQuantity"),
  DURATION("duration", "duration"),
  DURATION_UNIT_ID("durationUnitId", "durationUnitId"),
  DURATION_UNIT_NAME("durationUnitName", "durationUnitName"),
  ITEM_QUANTITY("itemQuantity", "itemQuantity"),
  INSTRUCTION_ID("instructionId", "instructionId"),
  INSTRUCTION_NAME("instructionName", "instructionName"),
  STRENGTH("strength", "strength"),
  MEDICINE_NOTE("medicineNote", "medicineNote"),
  CREATED_DATE("createdDate", "createdDate"),
  LAST_MODIFIED_DATE("lastModifiedDate", "lastModifiedDate");


  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  PrescriptionDoseSortKey(String paramSortKey, String querySortKey) {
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
    PrescriptionDoseSortKey[] sortKeys = PrescriptionDoseSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
