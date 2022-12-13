package co.egen.somch.opd.entity;


import co.egen.somch.common.enums.opd_service.DiagnosisType;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "opd_prescription_template_diagnosis")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PrescriptionTemplateDiagnosis extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_template_id")
  private PrescriptionTemplate prescriptionTemplate;

  @Column(name = "prescription_template_id", insertable = false, updatable = false)
  private String prescriptionTemplateId;


  private String userInput;

  private String opdLookupDetailId;
  private String opdLookupDetailName;
  private String opdLookupDetailNcId;


  @Column(name = "diagnosis_type", nullable = false)
  @Enumerated(EnumType.STRING)
  private DiagnosisType diagnosisType;

}
