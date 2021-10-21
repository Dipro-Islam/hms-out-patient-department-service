package com.egen.hsms.common.utill.common;

import java.util.Objects;

public class ObjectUtils {


    public static <T> T defaultIfNull(T obj) {
        return (obj != null) ? obj : null;
    }

    public static <T> T requireNonNullElse(T obj, T defaultObj) {
        return (obj != null) ? obj : Objects.requireNonNull(defaultObj, "defaultObj");
    }
}
