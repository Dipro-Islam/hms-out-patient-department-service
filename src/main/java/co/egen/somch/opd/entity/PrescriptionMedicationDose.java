package co.egen.somch.opd.entity;

import co.egen.somch.common.enums.opd_service.MedicationType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "opd_prescription_medication_dose")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionMedicationDose extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "medication_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_medication_dose_medication_id"))
  private PrescriptionMedication prescriptionMedication;

  @Column(name = "medication_id", insertable = false, updatable = false)
  private String prescriptionMedicationId;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "dose_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_medication_dose_dose_id"))
  private PrescriptionDose prescriptionDose;

  @Column(name = "dose_id", insertable = false, updatable = false)
  private String prescriptionDoseId;

  @Column(name = "reference_id")
  private String referenceId;

  @Column(name = "prescription_id")
  private String prescriptionId;

  @Column(name = "prescription_nc_id")
  private String prescriptionNcId;

  @Column(name = "medication_type", nullable = false)
  @Enumerated(EnumType.STRING)
  private MedicationType medicationType;

}
