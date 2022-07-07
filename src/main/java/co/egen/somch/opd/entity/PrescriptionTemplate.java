package co.egen.somch.opd.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import javax.validation.constraints.Size;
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

	@Column(name = "prescription_template_nc_id", nullable = false)
	private String prescriptionTemplateNcId;

	@Column(name = "template_link")
	private String templateLink;
	
	@Column(name = "name")
	private String name;
	
	@Column(name = "template_type")
	private String templateType;

	@Column(name = "doctor_id")
	private String doctorId;

	@Column(name = "department_id")
	private String departmentId;
	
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
	
	@Column(name = "global_indicator")
	private Boolean globalIndicator;

  @OneToMany(mappedBy = "prescriptionTemplate", fetch = FetchType.LAZY)
  private List<TemplateSetupDetail> templateSetupDetailList;

  @OneToMany(mappedBy = "prescriptionTemplate", fetch = FetchType.LAZY)
  private List<TemplateSetupMedicine> templateSetupMedicineList;

	@OneToMany(mappedBy = "prescriptionTemplate", fetch = FetchType.LAZY)
	private List<PrescriptionTemplateDiagnosis> prescriptionTemplateDiagnosisList;
}
