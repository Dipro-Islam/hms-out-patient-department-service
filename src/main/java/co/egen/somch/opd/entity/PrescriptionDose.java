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
@Table(name = "opd_prescription_dose")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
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

  @Column(name = "total_given_medicine_quantity")
  private Double totalGivenMedicineQuantity;

  @Column(name = "total_given_replace_medicine_quantity")
  private Double totalGivenReplaceMedicineQuantity;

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
