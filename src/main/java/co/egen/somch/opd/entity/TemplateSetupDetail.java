package co.egen.somch.opd.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import javax.validation.constraints.Size;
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
	@Size(max = 200)
	private String duration;

	@Column(name = "follow_up_date")
	private LocalDate followUpDate;

	@Column(name = "head_id")
	private String headId;

	@Column(name = "in_report_serial")
	private String inReportSerial;

	@Column(name = "prescription_data")
	private String prescriptionData;

	@Column(name = "prescription_data_type")
	private Integer prescriptionDataType;

	@Column(name = "template_id")
	private String templateId;

	@Column(name = "findings", columnDefinition="text")
	@Size(max = 500)
	private String findings;

	@Column(name = "quantity", columnDefinition="text")
	@Size(max = 500)
	private String quantity;
	
	@Column(name = "lookuplist_uid")
	private String lookupListUid;


	
}
