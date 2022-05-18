package co.egen.somch.opd.service.enums;

import java.util.HashMap;
import java.util.Map;

public enum PrescriptionSortKey {
  APPOINTMENT_ID("prescription.appointmentId", "appointmentId"),
  PRESCRIPTION_DATE("prescription.prescriptionDateFrom", "prescriptionDate"),
  DOCTOR_ID("prescription.doctorId", "doctorId"),
  DOCTOR_NAME("prescription.doctorName", "doctorName"),
  PATIENT_ID("prescription.patientId", "patientId"),
  PATIENT_NAME("prescription.patientName", "patientName"),
  DOB("prescription.dobFrom", "dob"),
  GENDER("prescription.gender", "gender"),
  DEPARTMENT_ID("prescription.departmentId", "departmentId"),
  DEPARTMENT_NAME("prescription.departmentName", "departmentName"),
  ROOM_NAME("prescription.roomName", "roomName"),
  ROOM_ID("prescription.roomId", "roomId"),
  ADMISSION_ID("prescription.admissionId", "admissionId"),
  BED_ID("prescription.bedId", "bedId"),
  BED_NAME("prescription.bedName", "bedName"),
  WARD_NAME("prescription.wardName", "wardName"),
  WARD_ID("prescription.wardId", "wardId"),
  CONTINUE_INDICATOR("prescription.continueIndicator", "continueIndicator"),
  IPD_INDICATOR("prescription.ipdIndicator", "ipdIndicator"),
  PRESCRIPTION_CONTINUE_ID("prescription.prescriptionContinueId", "prescriptionContinueId"),
  REFERRED_PRESCRIPTION_INDICATOR("prescription.referredPrescriptionIndicator", "referredPrescriptionIndicator"),
  REFERRED_PRESCRIPTION_ID("prescription.referredPrescriptionId", "referredPrescriptionId"),
  NOTE("prescription.note", "note"),
  DISPOSAL("prescription.disposal", "disposal"),
  REFERRED_DOCTOR_ID("prescription.referredDoctorId", "referredDoctorId"),
  REFERRED_DOCTOR_NAME("prescription.referredDoctorName", "referredDoctorName"),
  REFERRED_DEPARTMENT_ID("prescription.referredDepartmentId", "referredDepartmentId"),
  REFERRED_DEPARTMENT_NAME("prescription.referredDepartmentName", "referredDepartmentName"),
  DIAGNOSIS("prescription.diagnosis", "diagnosis"),
  CHIEF_COMPLAINTS("prescription.chiefComplaints", "chiefComplaints"),
  MEDICATION("prescription.medication", "medication"),
  PRESCRIPTION_STATUS("prescription.prescriptionStatus", "prescriptionStatus"),
  MANUAL_PRESCRIPTION_DATE("prescription.manualPrescriptionDateFrom", "manualPrescriptionDate"),
  PLACE_OF_PRESCRIPTION("prescription.placeOfPrescription", "placeOfPrescription"),
  FOLLOWUP_DATE("prescription.followupDateFrom", "followupDate"),
  FOLLOWUP_DAYS("prescription.followupDays", "followupDays"),
  FOLLOWUP_MEASUREMENT_UNIT("prescription.followupMeasurementUnit", "followupMeasurementUnit"),
  DISPOSAL_DURATION("prescription.disposalDuration", "disposalDuration"),
  DISPOSAL_MEASUREMENT_UNIT("prescription.disposalMeasurementUnit", "disposalMeasurementUnit"),
  SMS_SEND_INDICATOR("prescription.smsSendIndicator", "smsSendIndicator"),
  REFERRED_HOSPITAL_NAME("prescription.referredHospitalName", "referredHospitalName"),
  REFERRED_HOSPITAL_ID("prescription.referredHospitalId", "referredHospitalId"),
  CARE_OF("prescription.careOf", "careOf");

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
