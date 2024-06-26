package co.egen.somch.opd.entity;

import co.egen.somch.common.enums.clinical_service.DeathTypeEnum;
import co.egen.somch.common.enums.opd_service.PrescriptionType;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Type;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "opd_prescription_template")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PrescriptionTemplate extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "name")
  private String name;

  @Column(name = "prescribed_by_id")
  private String prescribedById;

  @Column(name = "prescribed_by_name")
  private String prescribedByName;

  @Column(name = "department_id")
  private String departmentId;

  @Column(name = "department_name")
  private String departmentName;

  @Column(name = "continue_indicator")
  private Integer continueIndicator;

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

  @Column(name = "note")
  @Lob
  @Type(type = "org.hibernate.type.TextType")
  private String note;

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

  @Column(name = "police_case_flag",nullable = false)
  private Boolean policeCaseFlag; //lookup

  @Column(name = "police_case_reason", length = 6000)
  private String policeCaseReason; //lookup

  @Column(name = "prescription_type_key", nullable = false)
  @Enumerated(EnumType.STRING)
  private PrescriptionType prescriptionTypeKey;

  @Column(name = "prescription_type_value", nullable = false)
  private String prescriptionTypeValue;


  @OneToMany(mappedBy = "prescriptionTemplate", fetch = FetchType.LAZY)
  private List<PrescriptionTemplateChiefComplaint> prescriptionTemplateChiefComplaintList;

  @OneToMany(mappedBy = "prescriptionTemplate", fetch = FetchType.LAZY)
  private List<PrescriptionTemplatePastHistory> prescriptionTemplatePastHistoryList;

  @OneToMany(mappedBy = "prescriptionTemplate", fetch = FetchType.LAZY)
  private List<PrescriptionTemplateDiagnosis> prescriptionTemplateDiagnosisList;

  @OneToMany(mappedBy = "prescriptionTemplate", fetch = FetchType.LAZY)
  private List<PrescriptionTemplateTreatment> prescriptionTemplateTreatmentList;

  @OneToMany(mappedBy = "prescriptionTemplate", fetch = FetchType.LAZY)
  private List<PrescriptionTemplateAdvice> prescriptionTemplateAdviceList;

  @OneToMany(mappedBy = "prescriptionTemplate", fetch = FetchType.LAZY)
  private List<PrescriptionTemplateProcedure> prescriptionTemplateProcedureList;

  @OneToMany(mappedBy = "prescriptionTemplate", fetch = FetchType.LAZY)
  private List<PrescriptionTemplateInvestigation> prescriptionTemplateInvestigationList;

  @OneToMany(mappedBy = "prescriptionTemplate", fetch = FetchType.LAZY)
  private List<PrescriptionTemplateChronicDisease> prescriptionTemplateChronicDiseaseList;

  @OneToMany(mappedBy = "prescriptionTemplate", fetch = FetchType.LAZY)
  private List<PrescriptionTemplateAllergy> prescriptionTemplateAllergyList;

  @OneToMany(mappedBy = "prescriptionTemplate", fetch = FetchType.LAZY)
  private List<PrescriptionTemplateMedicalHistory> prescriptionTemplateMedicalHistoryList;

  @OneToMany(mappedBy = "prescriptionTemplate", fetch = FetchType.LAZY)
  private List<PrescriptionTemplateTherapy> prescriptionTemplateTherapyList;


  @OneToMany(mappedBy = "prescriptionTemplate", fetch = FetchType.LAZY)
  private List<PrescriptionTemplateDentalTreatmentPlan> prescriptionTemplateDentalTreatmentPlanList;

  @OneToMany(mappedBy = "prescriptionTemplate", fetch = FetchType.LAZY)
  private List<PrescriptionTemplateDentalFinding> prescriptionTemplateDentalFindingList;

  public PrescriptionTemplate(String id) {
    this.id = id;
  }
}
