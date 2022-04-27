package co.egen.somch.opd.entity;

import co.egen.somch.opd.enums.PrescriptionStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.List;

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

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "appointment_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_appointment_id"))
  private Appointment appointment;

  @Column(name = "appointment_id", insertable = false, updatable = false)
  private String appointmentId;

  @Column(name = "doctor_id")
  private String doctorId;

  @Column(name = "doctor_name")
  private String doctorName;

  @Column(name = "patient_id")
  private String patientId;

  @Column(name = "patient_name")
  private String patientName;

  @Column(name = "dob")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate dob;

  @Column(name = "gender")
  private String gender;

  @Column(name = "department_id")
  private String departmentId;

  @Column(name = "department_name")
  private String departmentName;

  @Column(name = "ipd_indicator")
  private Integer ipdIndicator;

  @Column(name = "room_name")
  private String roomName;

  @Column(name = "room_id")
  private String roomId;

  @Column(name = "admission_id")
  private String admissionId;

  @Column(name = "bed_id")
  private String bedId;

  @Column(name = "bed_name")
  private String bedName;

  @Column(name = "ward_name")
  private String wardName;

  @Column(name = "ward_id")
  private String wardId;

  @Column(name = "continue_indicator")
  private Integer continueIndicator;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_continue_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_prescription_continue_id"))
  private Prescription prescriptionContinue;

  @Column(name = "prescription_continue_id", insertable = false, updatable = false)
  private String prescriptionContinueId;

  @Column(name = "referred_prescription_indicator")
  private Integer referredPrescriptionIndicator;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "referred_prescription_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_referred_prescription_id"))
  private Prescription referredPrescription;

  @Column(name = "referred_prescription_id", insertable = false, updatable = false)
  private String referredPrescriptionId;

  @Column(name = "note")
  private String note;

  @Column(name = "disposal")
  private String disposal;

  @Column(name = "referred_doctor_id")
  private String referredDoctorId;

  @Column(name = "referred_doctor_name")
  private String referredDoctorName;

  @Column(name = "referred_department_id")
  private String referredDepartmentId;

  @Column(name = "referred_department_name")
  private String referredDepartmentName;

  @Column(name = "diagnosis")
  private String diagnosis;

  @Column(name = "chief_complaints")
  private String chiefComplaints;

  @Column(name = "medication")
  private String medication;

  @Column(name = "prescription_status", nullable = false)
  @Enumerated(EnumType.STRING)
  private PrescriptionStatus prescriptionStatus;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  @Column(name = "manualPrescriptionDate")
  private String manualPrescriptionDate;

  @Column(name = "place_of_prescription")
  private String placeOfPrescription;

  @Column(name = "followup_date")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private String followupDate;

  @Column(name = "followup_duration")
  private Integer followup_duration;

  @Column(name = "followup_measurement_unit")
  private String followupMeasurementUnit;

  @Column(name = "disposal_duration")
  private Integer disposalDuration;

  @Column(name = "disposal_measurement_unit")
  private String disposalMeasurementUnit;

  @Column(name = "sms_send_indicator")
  private Integer smsSendIndicator;

  @Column(name = "referred_hospital_name")
  private String referredHospitalName;

  @Column(name = "referred_hospital_id")
  private String referredHospitalId;

  @Column(name = "care_of")
  private String careOf;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY)
  private List<PrescriptionDetail> prescriptionDetailList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY)
  private List<PrescriptionMedicine> prescriptionMedicineList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY)
  private List<PrescriptionEye> prescriptionEyeList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY)
  private List<PhysicalFinding> physicalFindingList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY)
  private List<PatientVital> patientVitalList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY)
  private List<PatientAllergy> patientAllergyList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY)
  private List<PatientDrugDiseasesInteraction> patientDrugDiseasesInteractionList;
}
