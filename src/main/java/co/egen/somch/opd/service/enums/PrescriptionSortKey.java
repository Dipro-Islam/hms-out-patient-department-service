package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum PrescriptionSortKey {
  APPOINTMENT_ID("appointmentId", "appointmentId"),
  PRESCRIPTION_DATE("prescriptionDateFrom", "prescriptionDate"),
  DOCTOR_ID("doctorId", "doctorId"),
  DOCTOR_NAME("doctorName", "doctorName"),
  PATIENT_ID("patientId", "patientId"),
  PATIENT_NAME("patientName", "patientName"),
  DOB("dobFrom", "dob"),
  GENDER("gender", "gender"),
  DEPARTMENT_ID("departmentId", "departmentId"),
  DEPARTMENT_NAME("departmentName", "departmentName"),
  ROOM_NAME("roomName", "roomName"),
  ROOM_ID("roomId", "roomId"),
  ADMISSION_ID("admissionId", "admissionId"),
  BED_ID("bedId", "bedId"),
  BED_NAME("bedName", "bedName"),
  WARD_NAME("wardName", "wardName"),
  WARD_ID("wardId", "wardId"),
  CONTINUE_INDICATOR("continueIndicator", "continueIndicator"),
  IPD_INDICATOR("ipdIndicator", "ipdIndicator"),
  PRESCRIPTION_CONTINUE_ID("prescriptionContinueId", "prescriptionContinueId"),
  REFERRED_PRESCRIPTION_INDICATOR("referredPrescriptionIndicator", "referredPrescriptionIndicator"),
  REFERRED_PRESCRIPTION_ID("referredPrescriptionId", "referredPrescriptionId"),
  NOTE("note", "note"),
  DISPOSAL("disposal", "disposal"),
  REFERRED_DOCTOR_ID("referredDoctorId", "referredDoctorId"),
  REFERRED_DOCTOR_NAME("referredDoctorName", "referredDoctorName"),
  REFERRED_DEPARTMENT_ID("referredDepartmentId", "referredDepartmentId"),
  REFERRED_DEPARTMENT_NAME("referredDepartmentName", "referredDepartmentName"),
  DIAGNOSIS("diagnosis", "diagnosis"),
  CHIEF_COMPLAINTS("chiefComplaints", "chiefComplaints"),
  MEDICATION("medication", "medication"),
  PRESCRIPTION_STATUS("prescriptionStatus", "prescriptionStatus"),
  MANUAL_PRESCRIPTION_DATE("manualPrescriptionDateFrom", "manualPrescriptionDate"),
  PLACE_OF_PRESCRIPTION("placeOfPrescription", "placeOfPrescription"),
  FOLLOWUP_DATE("followupDateFrom", "followupDate"),
  FOLLOWUP_DAYS("followupDays", "followupDays"),
  FOLLOWUP_MEASUREMENT_UNIT("followupMeasurementUnit", "followupMeasurementUnit"),
  DISPOSAL_DURATION("disposalDuration", "disposalDuration"),
  DISPOSAL_MEASUREMENT_UNIT("disposalMeasurementUnit", "disposalMeasurementUnit"),
  SMS_SEND_INDICATOR("smsSendIndicator", "smsSendIndicator"),
  REFERRED_HOSPITAL_NAME("referredHospitalName", "referredHospitalName"),
  REFERRED_HOSPITAL_ID("referredHospitalId", "referredHospitalId"),
  CREATED_DATE("createdDate", "createdDate"),
  LAST_MODIFIED_DATE("lastModifiedDate", "lastModifiedDate");

  private String paramSortKey;

  private String querySortKey;

  public static Map<String, String> sortKeyMap = new HashMap<>();

  PrescriptionSortKey(String paramSortKey, String querySortKey) {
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
    PrescriptionSortKey[] sortKeys = PrescriptionSortKey.values();
    for (int i = 0; i < sortKeys.length; i++) {
      sortKeyMap.put(sortKeys[i].getParamSortKey(), sortKeys[i].getQuerySortKey());
    }
  }
}
