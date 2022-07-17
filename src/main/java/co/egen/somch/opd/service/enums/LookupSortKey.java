package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum LookupSortKey {
    NAME("name", "name"),
    PARENT_ID("parentId", "parentId"),
    CREATED_DATE("createdDate", "createdDate"),
    LAST_MODIFIED_DATE("lastModifiedDate", "lastModifiedDate");

    private String paramSortKey;

    private String querySortKey;

    public static Map<String, String> sortKeyMap = new HashMap<>();

    LookupSortKey(String paramSortKey, String querySortKey) {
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
        LookupSortKey[] sortKeys = LookupSortKey.values();
        for (int i = 0; i < sortKeys.length; i++) {
            sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
        }
    }
}
