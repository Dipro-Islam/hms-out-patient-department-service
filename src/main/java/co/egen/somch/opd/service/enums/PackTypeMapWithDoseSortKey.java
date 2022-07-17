package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum PackTypeMapWithDoseSortKey {
  OPD_LOOKUP_DETAIL_DOSE_ID("opdLookupDetailDoseId", "opdLookupDetailDoseId"),
  OPD_LOOKUP_DETAIL_PACK_TYPE_ID("opdLookupDetailPackTypeId", "opdLookupDetailPackTypeId"),
  serial_No("serialNo", "serialNo"),
  CREATED_DATE("createdDate", "createdDate"),
  LAST_MODIFIED_DATE("lastModifiedDate", "lastModifiedDate");

  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  PackTypeMapWithDoseSortKey(String paramSortKey, String querySortKey) {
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
    PackTypeMapWithDoseSortKey[] sortKeys = PackTypeMapWithDoseSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
