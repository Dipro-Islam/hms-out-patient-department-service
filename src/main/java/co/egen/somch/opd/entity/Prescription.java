package co.egen.somch.opd.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;

@Entity
@Table(name = "opd_prescription")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class Prescription extends Auditable {
    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @Column(name = "prescription_uid")
    private String prescriptionUID;

    @Column(name = "appointment_id")
    private String appointmentId;  // todo

    @Column(name = "doctor_id")
    private String doctorId;  // todo

    @Column(name = "doctor_name")
    private String doctorName;

    @Column(name = "patient_id")
    private String patientId;   // todo

    @Column(name = "patient_name")
    private String patientName;

    @Column(name = "age")
    private String age;

    @Column(name = "gender")
    private String gender;

    @Column(name = "department_id")
    private String departmentId;  // todo

    @Column(name = "department_name")
    private String departmentName;

    @Column(name = "ipd_indicator")
    private Integer ipdIndicator;

    @Column(name = "room_name")
    private String roomName;

    @Column(name = "room_id")
    private String roomId;  // to do

    @Column(name = "admission_id")
    private String admissionId;  // todo

    @Column(name = "bed_id")
    private String bedId;  // to do

    @Column(name = "bed_name")
    private String bedName;

    @Column(name = "ward_name")
    private String wardName;

    @Column(name = "ward_id")
    private String wardId;  // todo

    @Column(name = "continue_ind")
    private Integer continueInd;

    @Column(name = "prescription_continue_id")
    private String prescriptionContinueId; // todo

    @Column(name = "referred_prescription_ind")
    private Integer referredPrescriptionInd;

    @Column(name = "referred_prescription_id")
    private String referredPrescriptionId; // todo

    @Column(name = "note")
    private String note;

    @Column(name = "disposal")
    private String disposal;

    @Column(name = "referred_doctor_id")
    private String referredDoctorId;  // todo

    @Column(name = "referred_department_id")
    private String referredDepartmentId; // todo

    @Column(name = "diagnosis")
    private String diagnosis;

    @Column(name = "chief_complaints")
    private String chiefComplaints;

    @Column(name = "medication")
    private String medication;

    @Column(name = "prescription_status")
    private String prescriptionStatus;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(name = "manualPrescriptionDate")
    private String manualPrescriptionDate;

    @Column(name = "place_of_prescription")
    private String placeOfPrescription;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(name = "followup_date")
    private String followupDate;

    @Column(name = "followup_days")
    private Integer followupDays;

    @Column(name = "followup_days_monitor_unit")
    private String followupDaysMonitorUnit;

    @Column(name = "disposal_duration")
    private Integer disposalDuration;

    @Column(name = "disposal_monitor_unit")
    private String disposalMonitorUnit;

    @Column(name = "sms_send_indicator")
    private Integer smsSendIndicator;

    @Column(name = "referred_hospital_name")
    private String referredHospitalName;

    @Column(name = "referred_hospital_id")
    private String referredHospitalId;

    @Column(name = "care_of")
    private String careOf;

}
