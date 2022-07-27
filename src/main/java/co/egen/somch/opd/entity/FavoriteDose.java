package co.egen.somch.opd.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.List;


@Entity
@Table(name = "opd_favorite_dose")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class FavoriteDose extends Auditable {

	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;

	@Column(name = "dosage_id")
	private String dosageId;

	@Column(name = "dosage_name")
	private String dosageName;

	@Column(name = "dosage_quantity")
	private String dosageQuantity;

	@Column(name = "duration")
	private Integer duration;

  @Column(name = "duration_unit_id")
  private String durationUnitId; //lookup

  @Column(name = "duration_unit_name")
  private String durationUnitName; //lookup

  @Column(name = "total_medicine_quantity")
  private Double totalMedicineQuantity;

  @Column(name = "instruction_id")
  private String instructionId; //lookup

  @Column(name = "instruction_name")
  private String instructionName; //lookup

	@Column(name = "strength")
	private String strength;

  @Column(name = "medicine_note", length = 5000)
  private String medicineNote;

  @Column(name = "dose_sequence")
  private Integer doseSequence;

  @Column(name = "reference_id")
  private String referenceId;

  @Column(name = "continue_indicator")
  private Boolean continueIndicator;

  @OneToMany(mappedBy = "favoriteDose", fetch = FetchType.LAZY)
  private List<FavoriteMedicationDose> favoriteMedicationDoseList;

}
