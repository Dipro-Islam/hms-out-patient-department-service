package com.egen.hsms.opd.dto;

public enum BedStatus {

    AVAILABLE(1),
    OCCUPIED(2),
    NOT_READY(3);

    private final int value;

    BedStatus(final int newValue) { value = newValue; }

    public int getValue() {
        return value;
    }

    public static BedStatus parse(int id) {
        BedStatus status = null;
        for (BedStatus item : BedStatus.values()) {
            if (item.getValue()==id) {
                status = item;
                break;
            }
        }
        return status;
    }

}
