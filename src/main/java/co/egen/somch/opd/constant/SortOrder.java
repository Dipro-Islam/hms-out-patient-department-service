package co.egen.somch.opd.constant;

public enum SortOrder {
    ASC("ascending"),
    DESC("descending");

    private String paramSortOrder;

    SortOrder(String paramSortOrder) {
        this.paramSortOrder = paramSortOrder;

    }

    public String getParamSortOrder() {
        return paramSortOrder;
    }
}
