package co.egen.somch.opd.dto.enums;

public enum BillTypeEnum {

  ALL("All"),
  PAID("Paid"),
  FREE("Free");

  private final String value;

  BillTypeEnum(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }
}
