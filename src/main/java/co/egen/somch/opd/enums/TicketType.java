package co.egen.somch.opd.enums;

public enum TicketType {
  //todo: if update this please update the value in Backend enum as well

  VALID("Valid"),
  INVALID("Invalid");

  private final String value;

  TicketType(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }
}
