package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum LookupDetailRelationSortKey {
  OPD_LOOKUP_DETAIL_ONE_ID("lookupDetailRelation.opdLookupDetailOneId", "opdLookupDetailOneId"),
  OPD_LOOKUP_DETAIL_MANY_ID("lookupDetailRelation.opdLookupDetailManyId", "opdLookupDetailManyId");

  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  LookupDetailRelationSortKey(String paramSortKey, String querySortKey) {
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
    LookupDetailRelationSortKey[] sortKeys = LookupDetailRelationSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
