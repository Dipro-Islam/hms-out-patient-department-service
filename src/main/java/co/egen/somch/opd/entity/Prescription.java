package co.egen.somch.opd.entity;


import co.egen.somch.common.enums.clinical_service.DeathTypeEnum;
import co.egen.somch.common.enums.opd_service.DischargeTypeEnum;
import co.egen.somch.common.enums.opd_service.PrescriptionType;
import co.egen.somch.common.enums.registration_service.PatientTypeEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.LazyToOne;
import org.hibernate.annotations.LazyToOneOption;
import org.hibernate.annotations.Type;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "opd_prescription", uniqueConstraints = {
  @UniqueConstraint(name = "uk_opd_prescription_prescription_nc_id", columnNames = "prescription_nc_id")
})
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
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

  @Column(name = "admission_id")
  private String admissionId;

  @Column(name = "admission_nc_id")
  private String admissionNcId;

  @Column(name = "patient_Type_Enum_Key")
  @Enumerated(EnumType.STRING)
  private PatientTypeEnum patientTypeEnumKey;

  @Column(name = "patient_Type_Enum_Value")
  private String patientTypeEnumValue;

  @Column(name = "dob")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate dob;

  @Column(name = "gender_id")
  private String genderId;


  @Column(name = "gender_name")
  private String genderName;

  @Column(name = "department_id")
  private String departmentId;

  @Column(name = "department_name")
  private String departmentName;

  @Column(name = "room_id")
  private String roomId;

  @Column(name = "room_name")
  private String roomName;

/*  @Column(name = "continue_indicator")
  private Integer continueIndicator;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_continue_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_prescription_continue_id"))
  private Prescription prescriptionContinue;

  @Column(name = "prescription_continue_id", insertable = false, updatable = false)
  private String prescriptionContinueId;*/

  @Column(name = "referred_doctor_id")
  private String referredDoctorId;

  @Column(name = "referred_doctor_name")
  private String referredDoctorName;

  @Column(name = "referred_department_id")
  private String referredDepartmentId;

  @Column(name = "referred_department_name")
  private String referredDepartmentName;

  @Column(name = "referred_room_id")
  private String referredRoomId;

  @Column(name = "referred_room_name")
  private String referredRoomName;

  @Column(name = "referred_hospital_name")
  private String referredHospitalName;

  @Column(name = "referred_hospital_id")
  private String referredHospitalId;//lookup

  @Column(name = "admission_request_department_id")
  private String admissionRequestDepartmentId;

  @Column(name = "admission_request_department_name")
  private String admissionRequestDepartmentName;

  @Column(name = "admission_request_ward_id")
  private String admissionRequestWardId;

  @Column(name = "admission_request_ward_name")
  private String admissionRequestWardName;

  @Column(name = "admission_request_ipd_unit_id")
  private String admissionRequestIpdUnitId;

  @Column(name = "admission_request_ipd_unit_name")
  private String admissionRequestIpdUnitName;

  @Column(name = "ipd_transfer_request_department_id_to")
  private String ipdTransferRequestDepartmentIdTo;

  @Column(name = "ipd_transfer_request_department_name_to")
  private String ipdTransferRequestDepartmentNameTo;

  @Column(name = "ipd_transfer_request_ward_id_to")
  private String ipdTransferRequestWardIdTo;

  @Column(name = "ipd_transfer_request_ward_name_to")
  private String ipdTransferRequestWardNameTo;

  @OneToOne(mappedBy = "prescription", fetch = FetchType.LAZY)
  @LazyToOne(LazyToOneOption.PROXY)
  private ReferredAppointmentInfo referredAppointmentInfo;

  @Column(name = "disposal_id")
  private String disposalId;

  @Column(name = "disposal_name")
  private String disposalName;

  @Column(name = "disposal_duration")
  private Integer disposalDuration;

  @Column(name = "disposal_duration_unit_id")
  private String disposalDurationUnitId; //lookup

  @Column(name = "disposal_duration_unit_name")
  private String disposalDurationUnitName; //lookup

  @Column(name = "followup_date")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate followupDate;

  @Column(name = "followup_duration")
  private Integer followupDuration;

  @Column(name = "followup_duration_unit_id")
  private String followupDurationUnitId; //lookup

  @Column(name = "followup_duration_unit_name")
  private String followupDurationUnitName; //lookup

  @Column(name = "family_history")
  @Lob
  @Type(type = "org.hibernate.type.TextType")
  private String familyHistory;

  @Column(name = "drug_history")
  @Lob
  @Type(type = "org.hibernate.type.TextType")
  private String drugHistory;

  @Column(name = "personal_history")
  @Lob
  @Type(type = "org.hibernate.type.TextType")
  private String personalHistory;

  @Column(name = "travel_history")
  @Lob
  @Type(type = "org.hibernate.type.TextType")
  private String travelHistory;

  @Column(name = "general_examination", length = 5000)
  private String generalExamination;

  @Column(name = "local_examination", length = 5000)
  private String localExamination;

  @Column(name = "systemic_examination", length = 5000)
  private String systemicExamination;

  @Column(name = "note")
  @Lob
  @Type(type = "org.hibernate.type.TextType")
  private String note;

  @Column(name = "prescription_type_key", nullable = false)
  @Enumerated(EnumType.STRING)
  private PrescriptionType prescriptionTypeKey;

  @Column(name = "prescription_type_value", nullable = false)
  private String prescriptionTypeValue;

  @Column(name = "manual_prescription_date")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime manualPrescriptionDate;

  @Column(name = "place_of_prescription")
  private String placeOfPrescription;

  @Column(name = "clinical_id")
  private String clinicalId; //lookup

  @Column(name = "clinical_name")
  private String clinicalName; //lookup

  @Column(name = "medico_legal_id")
  private String medicoLegalId; //lookup

  @Column(name = "medico_legal_name")
  private String medicoLegalName; //lookup

  @Column(name = "death_type_enum_key")
  @Enumerated(EnumType.STRING)
  private DeathTypeEnum deathTypeEnumKey;

  @Column(name = "death_type_enum_value")
  private String deathTypeEnumValue;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  @Column(name = "death_at")
  private LocalDateTime deathAt;

  @Column(name = "death_reason")
  private String deathReason;

  @Column(name = "police_case_flag")
  private Boolean policeCaseFlag; //lookup

  @Column(name = "police_case_reason", length = 6000)
  private String policeCaseReason; //lookup

  @Column(name = "brought_by_name", length = 5000)
  private String broughtByName;

  @Column(name = "discharge_doctor_id")
  private String dischargeDoctorId;

  @Column(name = "discharge_doctor_name")
  private String dischargeDoctorName;

  @Column(name = "discharge_note")
  private String dischargeNote;

  @Column(name = "life_style")
  private String lifeStyle;

  @Column(name = "discharge_type_enum_key")
  @Enumerated(EnumType.STRING)
  private DischargeTypeEnum dischargeTypeEnumKey;

  @Column(name = "discharge_type_enum_value")
  private String dischargeTypeEnumValue;

  //For OT Requisition

  @Column(name = "ot_request_department_id_to")
  private String otRequestDepartmentIdTo;

  @Column(name = "ot_request_department_name_to")
  private String otRequestDepartmentNameTo;

  @Column(name = "ot_propose_date")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime otProposeDate;

  @Column(name = "ot_setup_id")
  private String otSetupId;

  @Column(name = "ot_setup_name")
  private String otSetupName;  // ot name

  @Column(name = "on_behalf_of_doctor_id_for_ot_request")
  private String onBehalfOfDoctorIdForOtRequest;

  @Column(name = "on_behalf_of_doctor_name_for_ot_request")
  private String onBehalfOfDoctorNameForOtRequest;

  //For Diet Requisition
  @Column(name = "meal_plan_id")   // cateringDietMealPlan
  private String mealPlanId;

  @Column(name = "meal_plan_name")
  private String mealPlanName;

  @Column(name = "catering_diet_id")
  private String cateringDietId;

  @Column(name = "catering_diet_name")
  private String cateringDietName; // diet name

  @Column(name = "catering_diet_number")
  private String cateringDietNumber;

  @Column(name = "remark_for_diet_request")
  private String remarkForDietRequest;

  @Column(name = "on_behalf_of_doctor_id_for_diet_request")
  private String onBehalfOfDoctorIdForDietRequest;

  @Column(name = "on_behalf_of_doctor_name_for_diet_request")
  private String onBehalfOfDoctorNameForDietRequest;

  @Column(name = "dghs_health_id")
  private String dghsHealthId;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY)
  private List<PrescriptionVital> prescriptionVitalList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY)
  private List<PrescriptionChiefComplaint> prescriptionChiefComplaintList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY)
  private List<PrescriptionChronicDisease> prescriptionChronicDiseaseList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY)
  private List<PrescriptionDiagnosis> prescriptionDiagnosisList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY)
  private List<PrescriptionAllergy> prescriptionAllergyList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY)
  private List<PrescriptionAdvice> prescriptionAdviceList;

  @OneToOne(mappedBy = "prescription", fetch = FetchType.LAZY)
  @LazyToOne(LazyToOneOption.PROXY)
  private PrescriptionEye prescriptionEye;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY)
  private List<PrescriptionInvestigation> prescriptionInvestigationList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY)
  private List<PrescriptionPastHistory> prescriptionPastHistoryList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY)
  private List<PrescriptionProcedure> prescriptionProcedureList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY)
  private List<PrescriptionDentalTreatmentPlan> prescriptionDentalTreatmentPlanList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY)
  private List<PrescriptionDentalFinding> prescriptionDentalFindingList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY)
  private List<PrescriptionTreatment> prescriptionTreatmentList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY)
  private List<PrescriptionFileUpload> prescriptionFileUpload;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY)
  private List<PrescriptionTherapy> prescriptionTherapyList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY)
  private List<PrescriptionPreviousTherapy> prescriptionPreviousTherapyList;

  @OneToMany(mappedBy = "prescription", fetch = FetchType.LAZY)
  private List<PrescriptionMedicalHistory> prescriptionMedicalHistoryList;

  public Prescription(String id) {
    this.id = id;
  }

}
