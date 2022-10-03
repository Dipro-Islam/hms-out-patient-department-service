package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum ReferredPatientSortKey {
    PRESCRIPTION_ID("prescriptionId", "prescriptionId"),
    PATIENT_NAME("patientName", "patientName"),
    PRESCRIPTION_NC_ID("prescriptionNcId", "prescriptionNcId"),
    REFERRED_TYPE("referredType", "referredType"),
    TO_DEPARTMENT_NAME("toDepartmentName", "toDepartmentName"),
    CREATED_DATE("createdDate", "createdDate"),
    LAST_MODIFIED_DATE("lastModifiedDate", "lastModifiedDate");


    private String paramSortKey;

    private String querySortKey;

    public static Map<String, String> sortKeyMap = new HashMap<>();

    ReferredPatientSortKey(String paramSortKey, String querySortKey) {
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
        ReferredPatientSortKey[] sortKeys = ReferredPatientSortKey.values();
        for (int i = 0; i < sortKeys.length; i++) {
            sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
        }
    }
}
