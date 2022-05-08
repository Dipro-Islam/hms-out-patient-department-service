package co.egen.somch.opd.enums;

import java.util.HashMap;
import java.util.Map;

public enum AllergySetupSortKey {
  NAME("allergy_setup.name", "name"),
  CATEGORY_ALLERGY("allergy_setup.categoryAllergy", "categoryAllergy");

  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  AllergySetupSortKey(String paramSortKey, String querySortKey) {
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
    AllergySetupSortKey[] sortKeys = AllergySetupSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
