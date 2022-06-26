package co.egen.somch.opd.entity;

import co.egen.somch.common.enums.opd_service.MedicationType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.List;


@Entity
@Table(name = "opd_favorite_medication")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class FavoriteMedication extends Auditable {

	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;

  @Column(name = "medication_type")
  @Enumerated(EnumType.STRING)
  private MedicationType medicationType;

  @Column(name = "item_id")
  private String itemId;//lookup

  @Column(name = "item_name", length = 500)
  private String itemName;//lookup

  @Column(name = "doctor_id")
  private String doctorId;

	@Column(name = "department_id")
	private String departmentId;

	@Column(name = "department_name")
	private String departmentName;

  @Column(name = "medicine_pack_type_id")
  private String medicinePackTypeId;

  @Column(name = "medicine_pack_type_name")
  private String medicinePackTypeName;

  @Column(name = "generic_Id")
  private String genericId;

  @Column(name = "generic_name")
  private String genericName;

	@Column(name = "brand_id")
	private String brandId;

	@Column(name = "brand_name")
	private String brandName;

  @Column(name = "route_id")
  private String routeId;

  @Column(name = "route_name")
  private String routeName;

  @Column(name = "continue_indicator")
  private Boolean continueIndicator;

  @Column(name = "detail_note",length = 2000)
  private String detailNote;

  @Column(name = "medication_sequence")
  private Integer medicationSequence;

  @Column(name = "medication_reference_id")
  private String medicationReferenceId;

  @OneToMany(mappedBy = "favoriteMedication", fetch = FetchType.LAZY)
  private List<FavoriteMedicationDose> favoriteMedicationDoseList;
}
