package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum FavoriteSortKey {
  DOCTOR_ID("doctorId", "doctorId"),
  DEPARTMENT_ID("departmentId", "departmentId"),
  FAVOURITE_ITEM_NAME("favouriteItemName", "favouriteItemName"),
  FAVORITE_ENUM_TYPE_LIST("favoriteEnumTypeList", "favoriteEnumTypeList"),
  CREATED_DATE("createdDate", "createdDate"),
  LAST_MODIFIED_DATE("lastModifiedDate", "lastModifiedDate");

  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  FavoriteSortKey(String paramSortKey, String querySortKey) {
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
    FavoriteSortKey[] sortKeys = FavoriteSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
