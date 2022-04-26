package co.egen.somch.opd.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import javax.validation.constraints.Max;
import javax.validation.constraints.Size;

@Entity
@Table(name = "opd_setup_template_medicine")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class MedicineTemplateSetup extends Auditable {
	
	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;

	@Column(name = "brand_name")
	@Size(max = 200)
	private String brandName;

	@Column(name = "dosage")
	@Size(max = 200)
	private String dosage;

	@Column(name = "duration")
	@Size(max = 200)
	private String duration;

	@Column(name = "generic_name")
	@Size(max = 200)
	private String genericName;

	@Column(name = "in_report_serial")
	private Integer inReportSerial;

	@Column(name = "item_id")
	private String itemId;

	@Column(name = "item_quantity")
	private Double itemQuantity;

	@Column(name = "medicine_comment")
	private String medicineComment;

	@Column(name = "prescription_data_type")
	private Integer prescriptionDataType;

	@Column(name = "reference_id")
	private String referenceId;

	@Column(name = "relation_with_meal", columnDefinition="text")
	@Size(max = 500)
	private String relationWithMeal;

	@Column(name = "route", columnDefinition="text")
	@Size(max = 500)
	private String route;

	@Column(name = "strength", columnDefinition="text")
	@Size(max = 500)
	private String strength;

	@Column(name = "template_id")
	private String templateId;

	@Column(name = "continue_indicator")
	private Integer continueIndicator;

	@Column(name = "duration_comment", columnDefinition="text")
	@Size(max = 500)
	private String durationComment;

	@Column(name = "duration_monitor_unit", columnDefinition="text")
	@Size(max = 500)
	private String durationMonitorUnit;
	
	@Column(name = "mix_medicine_indicator")
	private Integer mixMedicineIndicator;
	
	@Column(name = "single_medicine_quantity_indicator")
	private Integer singleMedicineQuantityIndicator;
	
	@Column(name = "pack_type")
	@Size(max = 50)
	private String packType;
	
	@Column(name = "multi_dose_indicator")
	private Integer multiDoseIndicator;
	
	@Column(name = "brand_name_unique_id")
	private Integer brandNameUniqueId;

	@Column(name = "additional_note", columnDefinition="text")
	@Size(max = 500)
	private String additionalNote;
	
}