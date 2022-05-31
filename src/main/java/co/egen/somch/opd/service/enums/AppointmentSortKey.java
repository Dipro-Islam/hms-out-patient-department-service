package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum AppointmentSortKey {
    ID("id", "id"),
    SERIAL_NO("serialNo", "serialNo"),
    APPOINTMENT_NC_ID("appointmentNcId", "appointmentNcId"),
    APPOINTMENT_DATE("appointmentDate", "appointmentDate"),
    APPOINTMENT_STATUS("appointmentStatus", "appointmentStatus"),
    TICKET_ID("ticketId", "ticketId"),
    TICKET_NC_ID("ticketNcId", "ticketNcId"),
    ROOM_ID("roomId", "roomId"),
    ROOM_NAME("roomName", "roomName"),
    CREATED_DATE("createdDate", "createdDate"),
    LAST_MODIFIED_DATE("lastModifiedDate", "lastModifiedDate");

    private String paramSortKey;

    private String querySortKey;

    public static Map<String, String> sortKeyMap = new HashMap<>();

    AppointmentSortKey(String paramSortKey, String querySortKey) {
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
        AppointmentSortKey[] sortKeys = AppointmentSortKey.values();
        for (int i = 0; i < sortKeys.length; i++) {
            sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
        }
    }
}
