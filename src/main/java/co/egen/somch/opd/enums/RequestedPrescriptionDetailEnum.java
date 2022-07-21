package co.egen.somch.opd.enums;

public enum RequestedPrescriptionDetailEnum {
  PRESCRIPTION("Prescription"),
  MEDICATION("Medication"),
  CHRONIC_DISEASE("ChronicDisease"),
  ALLERGY("Allergy"),
  INVESTIGATION("Investigation");

  private final String value;

  RequestedPrescriptionDetailEnum(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

}
