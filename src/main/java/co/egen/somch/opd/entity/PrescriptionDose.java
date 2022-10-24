package co.egen.somch.opd.entity;


import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "opd_prescription_dose")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PrescriptionDose extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_medication_prescription_id"))
  private Prescription prescription;

  @Column(name = "prescription_id", insertable = false, updatable = false)
  private String prescriptionId;

  @Column(name = "prescription_nc_id")
  private String prescriptionNcId;

  @Column(name = "prescribed_by_id")
  private String prescribedById;

  @Column(name = "prescribed_by_name")
  private String prescribedByName;

  @Column(name = "patient_id")
  private String patientId;

  @Column(name = "patient_reg_id")
  private String patientRegId;

  @Column(name = "admission_id")
  private String admissionId;

  @Column(name = "dosage_id")
  private String dosageId;// 1 lookup

  @Column(name = "dosage_name")
  private String dosageName;  // 1+1+1 lookup

  @Column(name = "number_of_dosage")
  private Integer numberOfDosage; // 3  // napa 3 piece everyday

  @Column(name = "dosage_quantity")
  private String dosageQuantity; //2ml

  @Column(name = "duration")
  private Integer duration; // 7;  for how many days patient will have these dose

  @Column(name = "duration_unit_id")
  private String durationUnitId; //lookup day month year

  @Column(name = "duration_unit_name")
  private String durationUnitName; //lookup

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

  @OneToMany(mappedBy = "prescriptionDose", fetch = FetchType.LAZY)
  private List<PrescriptionMedicationDose> prescriptionMedicationDoseList;

}
