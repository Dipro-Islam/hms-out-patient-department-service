package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum TicketSortKey {
    ID("ticket.id", "id"),
    TICKET_ID("ticket.ticketId", "ticketId"),
    PATIENT_REG_ID("ticket.patientRegId", "patientRegId"),
    DEPARTMENT_ID("ticket.departmentId", "departmentId"),
    DEPARTMENT_NAME("ticket.departmentName", "departmentName"),
    TYPE("ticket.type", "type"),
    CREATED_DATE("ticket.createdDate", "createdDate"),
    LAST_MODIFIED_DATE("ticket.lastModifiedDate", "lastModifiedDate");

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
