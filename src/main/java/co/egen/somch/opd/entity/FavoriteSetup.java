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
@Table(name = "opd_setup_favorite")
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

	@Column(name = "opd_favorite_name")
	@Size(max = 50)
	private String opdFavoriteName;

	@Column(name = "department_id")
	private String departmentId;

	@Column(name = "doctor_id")
	private String doctorId;

	@Column(name = "favourite_item_id")
	private String favouriteItemId;

	@Column(name = "favourite_value", columnDefinition="text")
	@Size(max = 500)
	private String favouriteValue;

	@Column(name = "brand_name_id")
	private String brandNameId;

	@Column(name = "dosage", columnDefinition="text")
	@Size(max = 500)
	private String dosage;

	@Column(name = "duration", columnDefinition="text")
	@Size(max = 500)
	private String duration;

	@Column(name = "medicine_instruction", columnDefinition="text")
	@Size(max = 500)
	private String medicineInstruction;

	@Column(name = "route", columnDefinition="text")
	@Size(max = 500)
	private String route;

	@Column(name = "continue_indicator")
	private Integer continueIndicator;

	@Column(name = "item_quantity")
	private Double itemQuantity;

	@Column(name = "strength", columnDefinition="text")
	@Size(max = 500)
	private String strength;

	@Column(name = "brand_name_unique_id", columnDefinition="text")
	@Size(max = 500)
	private String brand_name_unique_id;

	@Column(name = "lookup_id")
	private String lookupId;

	@Column(name = "department_status")
	private Integer departmentStatus;

	@Column(name = "generic_barcode")
	@Size(max = 200)
	private String genericBarcode;


	
}
