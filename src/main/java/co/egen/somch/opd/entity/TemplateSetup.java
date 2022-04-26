package co.egen.somch.opd.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import javax.validation.constraints.Size;


@Entity
@Table(name = "opd_setup_template")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class TemplateSetup extends Auditable {
	
	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;
	
	@Column(name = "template_link")
	@Size(max = 200)
	private String templateLink;
	
	@Column(name = "template_name")
	@Size(max = 200)
	private String templateName;
	
	@Column(name = "template_type")
	@Size(max = 200)
	private String templateType;
	
	@Column(name = "department_id")
	private String departmentId;
	
	@Column(name = "doctor_room_log_id")
	private String doctorRoomLogId;
	
	@Column(name = "ipd_indicator")
	private Integer ipdIndicator;
	
	@Column(name = "dental_treatment")
	@Size(max = 200)
	private String dentalTreatment;
	
	@Column(name = "discharge_indicator")
	private Integer dischargeIndicator;
	
	@Column(name = "ot_note_indicator")
	private Integer otNoteIndicator;
	
	@Column(name = "discharge_note")
	@Size(max = 200)
	private String dischargeNote;
	
	@Column(name = "pre_ot_note")
	@Size(max = 200)
	private String preOtNote;
	
	@Column(name = "post_ot_note")
	@Size(max = 200)
	private String postOtNote;
	
	@Column(name = "global_indicator")
	private Integer globalIndicator;
	
}
