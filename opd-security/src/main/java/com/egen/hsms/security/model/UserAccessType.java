package com.egen.hsms.security.model;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public enum UserAccessType {

    UNDEFINED(0, "", null),
    USER(0, "USER", "USER"),
    ADMIN(0, "ADMIN", "ADMIN"),
    SYSTEM(0, "SYSTEM", "SYSTEM");

    private int id;
    private String accessType;
    private String dbAccessType;

    private static Map<Integer, UserAccessType> idToString;

    UserAccessType(int id, String accessType, String dbAccessType) {
        this.id = id;
        this.accessType = accessType;
        this.dbAccessType = dbAccessType;
    }


    public static UserAccessType getEnumByID(int id) {
        if (idToString == null) {
            initMapping();
        }
        return idToString.get(id);
    }

    public static UserAccessType getEnumByDbAccessType(String dbAccessType) {
        if (Objects.isNull(dbAccessType))
            return UNDEFINED;
        for (UserAccessType s : values()) {
            if (s != UNDEFINED && s.dbAccessType.equalsIgnoreCase(dbAccessType)) {
                return s;
            }
        }
        return UNDEFINED;
    }

    public static UserAccessType getEnumByAccessType(String accessType) {
        if (Objects.isNull(accessType))
            return UNDEFINED;
        for (UserAccessType s : values()) {
            if (s != UNDEFINED && s.accessType.equalsIgnoreCase(accessType)) {
                return s;
            }
        }
        return UNDEFINED;
    }

    private static void initMapping() {
        idToString = new HashMap<>();
        for (UserAccessType s : values()) {
            idToString.put(s.id, s);
        }
    }

    public int getId() {
        return id;
    }

    public String getAccessType() {
        return accessType;
    }

    public String getDbAccessType() {
        return dbAccessType;
    }
}
