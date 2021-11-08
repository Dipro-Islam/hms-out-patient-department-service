package com.egen.hsms.opd.dto;

public enum BedCategory {

    CABIN(1),
    GENERAL(2),
    AC(3);

    private final Integer value;

    BedCategory(final Integer newValue) { value = newValue; }

    public Integer getValue() {
        return value;
    }

    public static BedCategory parse(Integer id) {
        BedCategory category = null;
        for (BedCategory item : BedCategory.values()) {
            if (item.getValue()==id) {
                category = item;
                break;
            }
        }
        return category;
    }

}
