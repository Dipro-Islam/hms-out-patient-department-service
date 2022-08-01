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
@Table(name = "opd_prescription_template_medication_dose")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionTemplateMedicationDose extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "medication_template_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_template_medication_dose_medication_template_id"))
  private PrescriptionTemplateMedication prescriptionTemplateMedication;

  @Column(name = "medication_template_id", insertable = false, updatable = false)
  private String prescriptionTemplateMedicationId;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "dose_template_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_template_medication_dose_dose_template_id"))
  private PrescriptionTemplateDose prescriptionTemplateDose;

  @Column(name = "dose_template_id", insertable = false, updatable = false)
  private String prescriptionTemplateDoseId;

  @Column(name = "reference_id")
  private String referenceId;

  @Column(name = "prescription_template_id")
  private String prescriptionTemplateId;

  @Column(name = "medication_type", nullable = false)
  @Enumerated(EnumType.STRING)
  private MedicationType medicationType;
}
