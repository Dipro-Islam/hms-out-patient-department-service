package co.egen.somch.opd.constant;

import java.util.Arrays;

public enum AppointmentType {
    PENDING(0),
    REFERRED(1),
    ABSENT(2),
    COMPLETED(3),
    REJECTED(4);

    private final Integer value;

    AppointmentType(Integer value){
        this.value=value;
    }

    public Integer getValue() {
        return value;
    }

    public static AppointmentType parse(Integer id) {
       return Arrays.stream(AppointmentType.values()).filter(item-> item.value==id).findFirst().get();
    }
}
