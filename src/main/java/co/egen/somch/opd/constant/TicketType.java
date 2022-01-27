package co.egen.somch.opd.constant;

public enum TicketType {
    VALID(0),
    INVALID(1);

    private final Integer value;

    TicketType(Integer value){
        this.value=value;
    }

    public Integer getValue() {
        return value;
    }
}
