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
import java.time.LocalDate;


@Entity
@Table(name = "opd_template_setup_detail")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class TemplateSetupDetail extends Auditable {
	
	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;

	@Column(name = "duration")
	private String duration;

	@Column(name = "follow_up_date")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
	private LocalDate followUpDate;

	@Column(name = "head_id")
	private String headId;

	@Column(name = "in_report_serial")
	private String inReportSerial;

	@Column(name = "prescription_data")
	private String prescriptionData;

	@Column(name = "prescription_data_type")
	private Integer prescriptionDataType;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "prescription_template_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_template_diagnosis_prescription_template_diagnosis_id"))
	private PrescriptionTemplate prescriptionTemplate;

	@Column(name = "prescription_template_id", insertable = false, updatable = false)
	private String prescriptionTemplateSetupId;

	@Column(name = "finding", length = 500)
	private String finding;

	@Column(name = "quantity", length = 500)
	private String quantity;
	
/*
	@Column(name = "lookuplist_uid")
	private String lookupListUid;
*/

}
