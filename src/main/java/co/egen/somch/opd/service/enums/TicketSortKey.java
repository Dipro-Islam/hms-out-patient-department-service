package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum TicketSortKey {
    ID("id", "id"),
    TICKET_NC_ID("ticketNcId", "ticketNcId"),
    PATIENT_REG_ID("patientRegId", "patientRegId"),
    DEPARTMENT_ID("departmentId", "departmentId"),
    DEPARTMENT_NAME("departmentName", "departmentName"),
    TYPE("type", "type"),
    CREATED_DATE("createdDate", "createdDate"),
    LAST_MODIFIED_DATE("lastModifiedDate", "lastModifiedDate");

    private String paramSortKey;

    private String querySortKey;

    public static Map<String, String> sortKeyMap = new HashMap<>();

    TicketSortKey(String paramSortKey, String querySortKey) {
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
        TicketSortKey[] sortKeys = TicketSortKey.values();
        for (int i = 0; i < sortKeys.length; i++) {
            sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
        }
    }
}
