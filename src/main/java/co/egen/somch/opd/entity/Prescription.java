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
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "opd_prescription", uniqueConstraints = {
  @UniqueConstraint(name = "uk_opd_prescription_prescription_nc_id", columnNames = "prescription_nc_id")
})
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

  @Column(name = "prescription_nc_id", nullable = false)
  private String prescriptionNcId;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "appointment_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_appointment_id"))
  private Appointment appointment;

  @Column(name = "appointment_id", insertable = false, updatable = false)
  private String appointmentId;

  @Column(name = "appointment_nc_id")
  private String appointmentNcId;

  @Column(name = "prescription_date")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime prescriptionDate;

  @Column(name = "prescribed_by_id")
  private String prescribedById;

  @Column(name = "prescribed_by_name")
  private String prescribedByName;

  @Column(name = "patient_id")
  private String patientId;

  @Column(name = "patient_reg_id")
  private String patientRegId;

  @Column(name = "patient_name")
  private String patientName;

  @Column(name = "department_id")
  private String departmentId;

  @Column(name = "department_name")
  private String departmentName;

  @Column(name = "room_id")
  private String roomId;

  @Column(name = "room_name")
  private String roomName;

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
  @Lob
  private String note;

  @Column(name = "referred_doctor_id")
  private String referredDoctorId;

  @Column(name = "referred_doctor_name")
  private String referredDoctorName;

  @Column(name = "referred_department_id")
  private String referredDepartmentId;

  @Column(name = "referred_department_name")
  private String referredDepartmentName;

  @Column(name = "referred_hospital_name")
  private String referredHospitalName;

  @Column(name = "referred_hospital_id")
  private String referredHospitalId;//lookup

  @Column(name = "prescription_status")
  @Enumerated(EnumType.STRING)
  private PrescriptionStatus prescriptionStatus;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  @Column(name = "manual_prescription_date")
  private String manualPrescriptionDate;

  @Column(name = "place_of_prescription")
  private String placeOfPrescription;

  @Column(name = "disposal")
  private String disposal;

  @Column(name = "disposal_duration")
  private Integer disposalDuration;

  @Column(name = "disposal_duration_unit_id")
  private String disposalDurationUnitId; //lookup

  @Column(name = "disposal_duration_unit_name")
  private String disposalDurationUnitName; //lookup

  @Column(name = "followup_date")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private String followupDate;

  @Column(name = "followup_duration")
  private Integer followupDuration;

  @Column(name = "followup_duration_unit_id")
  private String followupDurationUnitId; //lookup

  @Column(name = "followup_duration_unit_name")
  private String followupDurationUnitName; //lookup

  @Column(name = "family_history")
  @Lob
  private String familyHistory;

  @Column(name = "drug_history")
  @Lob
  private String drugHistory;

  @Column(name = "personal_history")
  @Lob
  private String personalHistory;

  @Column(name = "travel_history")
  @Lob
  private String travelHistory;


  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
  private List<PrescriptionAdvice> prescriptionAdviceList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
  private List<PrescriptionEye> prescriptionEyeList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
  private List<PrescriptionVital> prescriptionVitalList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
  private List<PrescriptionAllergy> prescriptionAllergyList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
  private List<PrescriptionChiefComplaint> prescriptionChiefComplaintList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
  private List<PrescriptionChronicDisease> prescriptionChronicDiseaseList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
  private List<PrescriptionDiagnosis> prescriptionDiagnosisList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
  private List<PrescriptionDose> prescriptionDoseList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
  private List<PrescriptionInvestigation> prescriptionInvestigationList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
  private List<PrescriptionMedication> prescriptionMedicationList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
  private List<PrescriptionPastHistory> prescriptionPastHistoryList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
  private List<PrescriptionProcedure> prescriptionProcedureList;

}
