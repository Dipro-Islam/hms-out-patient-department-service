package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum PatientVitalSortKey {
  HEIGHT_VALUE("patientVital.heightValue", "heightValue"),
  WEIGHT_VALUE("patientVital.weightValue", "weightValue"),
  TEMPERATURE_VALUE("patientVital.temperatureValue", "temperatureValue"),
  PULSE_VALUE("patientVital.pulseValue", "pulseValue"),
  BLOOD_PRESSURE_VALUE_SYS("patientVital.bloodPressureValueSys", "bloodPressureValueSys"),
  BLOOD_PRESSURE_VALUE_DIA("patientVital.bloodPressureValueDia", "bloodPressureValueDia"),
  BLOOD_GLUCOSE_VALUE("patientVital.bloodGlucoseValue", "bloodGlucoseValue"),
  HEART_RATE("patientVital.heartRate", "heartRate"),
  BLOOD_PRESSURE_VALUE("patientVital.bloodPressureValue", "bloodPressureValue"),
  CHIEF_COMPLAINTS("patientVital.chiefComplaints", "chiefComplaints"),
  PULSE_TYPE("patientVital.pulseType", "pulseType"),
  PULSE_TYPE_NAME("patientVital.pulseTypeName", "pulseTypeName"),
  PAST_MEDICINE_HISTORY("patientVital.pastMedicineHistory", "pastMedicineHistory");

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
