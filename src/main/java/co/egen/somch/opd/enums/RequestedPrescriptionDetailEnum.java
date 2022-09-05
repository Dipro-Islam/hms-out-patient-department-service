package co.egen.somch.opd.enums;

public enum RequestedPrescriptionDetailEnum {
    PRESCRIPTION("Prescription"),
    DIAGNOSIS("Diagnosis"),
    ALLERGY("Allergy"),
    CHIEF_COMPLAINT("ChiefComplaint"),
    CHRONIC_DISEASE("ChronicDisease"),
    MEDICATION("Medication"),
    PAST_HISTORY("PastHistory"),
    VITAL("Vital"),
    INVESTIGATION("Investigation");

    private final String value;

    RequestedPrescriptionDetailEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

}
