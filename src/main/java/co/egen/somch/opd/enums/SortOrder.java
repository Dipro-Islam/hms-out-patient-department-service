package co.egen.somch.opd.enums;

public enum SortOrder {
    ASC("asc"),
    DESC("desc");

    private String paramSortOrder;

    SortOrder(String paramSortOrder) {
        this.paramSortOrder = paramSortOrder;

    }

    public String getParamSortOrder() {
        return paramSortOrder;
    }
}
