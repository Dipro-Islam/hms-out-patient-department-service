package co.egen.somch.opd.entity;

import co.egen.somch.common.enums.pharmacy_service.PackTypeEnum;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.List;


@Entity
@Table(name = "opd_favorite_medication")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class FavoriteMedication extends Auditable {

	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;

  @Column(name = "doctor_id")
  private String doctorId;

	@Column(name = "department_id")
	private String departmentId;

	@Column(name = "department_name")
	private String departmentName;

  @Column(name = "pack_type_key")
  @Enumerated(EnumType.STRING)
  private PackTypeEnum packTypeEnumKey;

  @Column(name = "pack_type_value")
  private String packTypeEnumValue;

  @Column(name = "generic_Id")
  private String genericId;

  @Column(name = "generic_name")
  private String genericName;

  @Column(name = "medicine_id")
  private String medicineId;

  @Column(name = "medicine_name")
  private String medicineName;

  @Column(name = "total_medicine_quantity")
  private Double totalMedicineQuantity; //21

  @Column(name = "route_id")
  private String routeId;

  @Column(name = "route_name")
  private String routeName;

  @Column(name = "detail_note",length = 5000)
  private String detailNote;

  @Column(name = "medication_sequence")
  private Integer medicationSequence;

  @Column(name = "reference_id")
  private String referenceId;

  @OneToMany(mappedBy = "favoriteMedication", fetch = FetchType.LAZY)
  private List<FavoriteMedicationDose> favoriteMedicationDoseList;
}
