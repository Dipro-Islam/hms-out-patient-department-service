package co.egen.somch.opd.enums;

public enum TicketType {
    VALID("Valid"),
    INVALID("Invalid");

    private final String value;

    TicketType(String value){
        this.value=value;
    }

    public String getValue() {
        return value;
    }
}
