package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum PrescriptionProcedureSortKey {
  PRESCRIPTION_ID("prescriptionId", "prescriptionId"),
  PRESCRIPTION_NC_ID("prescriptionNcId", "prescriptionNcId"),
  ADMISSION_ID("admissionId", "admissionId"),
  PROCEDURE_ID("procedureId", "procedureId"),
  PROCEDURE_NAME("procedureName", "procedureName"),
  CREATED_DATE("createdDate", "createdDate"),
  LAST_MODIFIED_DATE("lastModifiedDate", "lastModifiedDate");


  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  PrescriptionProcedureSortKey(String paramSortKey, String querySortKey) {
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
    PrescriptionProcedureSortKey[] sortKeys = PrescriptionProcedureSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
