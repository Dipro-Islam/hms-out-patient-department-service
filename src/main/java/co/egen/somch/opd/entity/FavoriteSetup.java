package co.egen.somch.opd.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;


@Entity
@Table(name = "opd_favorite_setup")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class FavoriteSetup extends Auditable {
	
	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;

	@Column(name = "name")
	private String name;

	@Column(name = "department_id")
	private String departmentId;

	@Column(name = "department_name")
	private String departmentName;

	@Column(name = "doctor_id")
	private String doctorId;

	@Column(name = "favourite_item_id")
	private String favouriteItemId;//lookup

	@Column(name = "favourite_value", length = 500)
	private String favouriteValue;

	@Column(name = "brand_name_id")
	private String brandNameId;// todo relation?

	@Column(name = "dosage", length = 1000)
	private String dosage;

	@Column(name = "duration", length = 1000)
	private String duration;

	@Column(name = "medicine_instruction", length = 500)
	private String medicineInstruction;

	@Column(name = "route", length = 500)
	private String route;

	@Column(name = "continue_indicator")
	private Boolean continueIndicator;

	@Column(name = "item_quantity")
	private Double itemQuantity;

	@Column(name = "strength", length = 500)
	private String strength;

  //todo: maybe need to remove
	@Column(name = "brand_name_unique_id", length = 500)
	private String brand_name_unique_id;

	@Column(name = "lookup_id")
	private String lookupId;

	@Column(name = "department_status")
	private Integer departmentStatus;

	@Column(name = "generic_barcode")
	private String genericBarcode;

  //Prescription_favourite_uid

}
