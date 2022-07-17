package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum PatientVitalSortKey {
  HEIGHT_VALUE("heightValue", "heightValue"),
  WEIGHT_VALUE("weightValue", "weightValue"),
  TEMPERATURE_VALUE("temperatureValue", "temperatureValue"),
  PULSE_VALUE("pulseValue", "pulseValue"),
  BLOOD_PRESSURE_VALUE_SYS("bloodPressureValueSys", "bloodPressureValueSys"),
  BLOOD_PRESSURE_VALUE_DIA("bloodPressureValueDia", "bloodPressureValueDia"),
  BLOOD_GLUCOSE_VALUE("bloodGlucoseValue", "bloodGlucoseValue"),
  HEART_RATE("heartRate", "heartRate"),
  BLOOD_PRESSURE_VALUE("bloodPressureValue", "bloodPressureValue"),
  CHIEF_COMPLAINTS("chiefComplaints", "chiefComplaints"),
  PULSE_TYPE("pulseType", "pulseType"),
  PULSE_TYPE_NAME("pulseTypeName", "pulseTypeName"),
  PAST_MEDICINE_HISTORY("pastMedicineHistory", "pastMedicineHistory"),
  CREATED_DATE("createdDate", "createdDate"),
  LAST_MODIFIED_DATE("lastModifiedDate", "lastModifiedDate");

  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  PatientVitalSortKey(String paramSortKey, String querySortKey) {
    this.paramSortKey = paramSortKey;
    this.querySortKey = querySortKey;
  }

  public String getParamSortKey() {
    return this.paramSortKey;
  }

  public String getQuerySortKey() {
    return this.querySortKey;
  }

  static {
    PatientVitalSortKey[] sortKeys = PatientVitalSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
