package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum AppointmentSortKey {
    ID("appointment.id", "id"),
    SERIAL_NO("appointment.serialNo", "serialNo"),
    APPOINTMENT_DATE("appointment.appointmentDate", "appointmentDate"),
    APPOINTMENT_STATUS("appointment.appointmentStatus", "appointmentStatus"),
    TICKET_ID("appointment.ticketId", "ticketId"),
    ROOM_ID("appointment.roomId", "roomId"),
    ROOM_NAME("appointment.roomName", "roomName"),
    CREATED_DATE("appointment.createdDate", "createdDate"),
    LAST_MODIFIED_DATE("appointment.lastModifiedDate", "lastModifiedDate");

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
