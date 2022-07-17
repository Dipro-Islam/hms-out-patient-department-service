package co.egen.somch.opd.entity;

import co.egen.somch.common.enums.opd_service.PrescriptionType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Type;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "opd_prescription_template")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionTemplate extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "template_link")
  private String templateLink;

  @Column(name = "name")
  private String name;

  @Column(name = "template_type_key", nullable = false)
  @Enumerated(EnumType.STRING)
  private PrescriptionType templateTypeKey;

  @Column(name = "template_type_value", nullable = false)
  private String templateTypeValue;

  @Column(name = "doctor_id")
  private String doctorId;

  @Column(name = "doctor_name")
  private String doctorName;

  @Column(name = "department_id")
  private String departmentId;

  @Column(name = "department_name")
  private String departmentName;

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

  @Column(name = "note")
  @Lob
  @Type(type = "org.hibernate.type.TextType")
  private String note;

  @Column(name = "global_indicator")
  private Boolean globalIndicator;

  @Column(name = "doctor_room_log_id")
  private String doctorRoomLogId;//todo: need to add relation?

  @Column(name = "ipd_indicator")
  private Boolean ipdIndicator;

  @Column(name = "dental_treatment")
  private String dentalTreatment;

  @Column(name = "discharge_indicator")
  private Boolean dischargeIndicator;

  @Column(name = "ot_note_indicator")
  private Boolean otNoteIndicator;

  @Column(name = "discharge_note", length = 500)
  private String dischargeNote;

  @Column(name = "pre_ot_note", length = 500)
  private String preOtNote;

  @Column(name = "post_ot_note", length = 500)
  private String postOtNote;

  @OneToMany(mappedBy = "prescriptionTemplate", fetch = FetchType.LAZY)
  private List<PrescriptionTemplateDiagnosis> prescriptionTemplateDiagnosisList;

  @OneToMany(mappedBy = "prescriptionTemplate", fetch = FetchType.LAZY)
  private List<PrescriptionTemplateAdvice> prescriptionTemplateAdviceList;

  @OneToMany(mappedBy = "prescriptionTemplate", fetch = FetchType.LAZY)
  private List<PrescriptionTemplateChiefComplaint> prescriptionTemplateChiefComplaintList;

  @OneToMany(mappedBy = "prescriptionTemplate", fetch = FetchType.LAZY)
  private List<PrescriptionTemplateProcedure> prescriptionTemplateProcedureList;

  @OneToMany(mappedBy = "prescriptionTemplate", fetch = FetchType.LAZY)
  private List<PrescriptionTemplatePastHistory> prescriptionTemplatePastHistoryList;

  @OneToMany(mappedBy = "prescriptionTemplate", fetch = FetchType.LAZY)
  private List<PrescriptionTemplateMedication> prescriptionTemplateMedicationList;

  @OneToMany(mappedBy = "prescriptionTemplate", fetch = FetchType.LAZY)
  private List<PrescriptionTemplateDose> prescriptionTemplateDoseList;

  @OneToMany(mappedBy = "prescriptionTemplate", fetch = FetchType.LAZY)
  private List<PrescriptionTemplateInvestigation> prescriptionTemplateInvestigationList;
}
