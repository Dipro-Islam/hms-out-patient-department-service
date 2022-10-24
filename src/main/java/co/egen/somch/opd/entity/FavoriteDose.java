package co.egen.somch.opd.entity;

import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.List;


@Entity
@Table(name = "opd_favorite_dose")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class FavoriteDose extends Auditable {

	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;

  @Column(name = "dosage_id")
  private String dosageId;// 1 lookup

  @Column(name = "dosage_name")
  private String dosageName;  // 1+1+1 lookup

  @Column(name = "number_of_dosage")
  private Integer numberOfDosage; // 3  // napa 3 piece everyday

  @Column(name = "dosage_quantity")
  private String dosageQuantity; //2ml

	@Column(name = "duration")
	private Integer duration;  // 7;  for how many days patient will have these dose

  @Column(name = "duration_unit_id")
  private String durationUnitId; //lookup

  @Column(name = "duration_unit_name")
  private String durationUnitName; //lookup day month year

  @Column(name = "total_medicine_quantity")
  private Double totalMedicineQuantity; // 21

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
