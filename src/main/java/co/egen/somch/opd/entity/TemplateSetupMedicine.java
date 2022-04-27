package co.egen.somch.opd.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "opd_template_setup_medicine")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class TemplateSetupMedicine extends Auditable {
	
	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;

	@Column(name = "brand_name")
	private String brandName;

	@Column(name = "dosage", length = 1000)
	private String dosage;

	@Column(name = "duration", length = 1000)
	private String duration;

	@Column(name = "generic_name")
	private String genericName;

	@Column(name = "in_report_serial")
	private Integer inReportSerial;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "item_id", foreignKey = @ForeignKey(name = "fk_opd_template_setup_medicine_item_id"))
  private ItemDetail itemDetail;

  @Column(name = "item_id", insertable = false, updatable = false)
  private String itemDetailId;

	@Column(name = "item_quantity")
	private Double itemQuantity;

	@Column(name = "medicine_comment")
	private String medicineComment;

	@Column(name = "prescription_data_type")
	private Integer prescriptionDataType;

	@Column(name = "relation_with_meal", length = 500)
	private String relationWithMeal;

	@Column(name = "route", length = 500)
	private String route;

	@Column(name = "strength", length = 500)
	private String strength;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "template_id", foreignKey = @ForeignKey(name = "fk_opd_template_setup_medicine_template_id"))
  private TemplateSetup templateSetup;

  @Column(name = "template_id", insertable = false, updatable = false)
  private String templateSetupId;

	@Column(name = "continue_indicator")
	private Boolean continueIndicator;

	@Column(name = "duration_comment", length = 500)
	private String durationComment;

	@Column(name = "duration_monitor_unit", length = 500)
	private String durationMonitorUnit;
	
	@Column(name = "mix_medicine_indicator")
	private Integer mixMedicineIndicator;
	
	@Column(name = "single_medicine_quantity_indicator")
	private Integer singleMedicineQuantityIndicator;
	
	@Column(name = "pack_type")
	private String packType;
	
	@Column(name = "multi_dose_indicator")
	private Integer multiDoseIndicator;
	
	@Column(name = "brand_name_unique_id")
	private Integer brandNameUniqueId; //brand barcode

	@Column(name = "additional_note", length = 800)
	private String additionalNote;
	
}
