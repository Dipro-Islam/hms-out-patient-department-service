package co.egen.somch.opd.proxy.pharmacy_service.enums;

public enum DeliveryStatusEnum {

  PENDING("Pending"),
  PARTIAL("Partial"),
  COMPLETE("Complete");

  private final String value;

  DeliveryStatusEnum(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }
}
