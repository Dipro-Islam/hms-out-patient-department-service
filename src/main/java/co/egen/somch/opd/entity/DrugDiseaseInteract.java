package co.egen.somch.opd.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "opd_drug_diseases_interaction")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class DrugDiseaseInteract extends Auditable {

	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;

	// to do : DrugDiseaseInteract table will be add in department table
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "drug_item_id", nullable = false, foreignKey = @ForeignKey(name = "fk_opd_serviceitem_drug_item_id"))
	private DepartmentItem departmentItem;  //

	@Column(name = "drug_name")
	private String drugName;

	@Column(name = "diseases_id")
	private String diseasesId;

	@Column(name = "diseases_name")
	private String diseasesName;

	@Column(name = "interaction_alert_message")
	private String interactionAlertMessage;

	@Column(name = "severity_indicator")
	private String severityIndicator;

	@Column(name = "severity_text")
	private String severityText;
}
