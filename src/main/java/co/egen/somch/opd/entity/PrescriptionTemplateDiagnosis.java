package co.egen.somch.opd.entity;


import co.egen.somch.common.enums.opd_service.DiagnosisType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "opd_prescription_template_diagnosis")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionTemplateDiagnosis extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_template_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_template_diagnosis_prescription_template_diagnosis_id"))
  private PrescriptionTemplate prescriptionTemplate;

  @Column(name = "prescription_template_id", insertable = false, updatable = false)
  private String prescriptionTemplateId;

  @Column(name = "prescription_template_nc_id", nullable = false)
  private String prescriptionTemplateNcId;

  @Column(name = "admission_id")
  private String admissionId;

  @Column(name = "diagnosis_id")
  private String diagnosisId; //lookup

  @Column(name = "diagnosis")
  private String diagnosis; //lookup

  @Column(name = "opd_lookup_detail_nc_id")
  private String opdLookupDetailNcId; //lookupDetail

  @Column(name = "diagnosis_type", nullable = false)
  @Enumerated(EnumType.STRING)
  private DiagnosisType diagnosisType;
}
