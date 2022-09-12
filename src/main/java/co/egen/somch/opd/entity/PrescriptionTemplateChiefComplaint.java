package co.egen.somch.opd.entity;


import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "opd_prescription_template_chief_complaint")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PrescriptionTemplateChiefComplaint extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_template_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_template_diagnosis_prescription_template_diagnosis_id"))
  private PrescriptionTemplate prescriptionTemplate;

  @Column(name = "prescription_template_id", insertable = false, updatable = false)
  private String prescriptionTemplateId;

  @Column(name = "admission_id")
  private String admissionId;

  @Column(name = "chief_complaint_id")
  private String chiefComplaintId; //lookup

  @Column(name = "chief_complaint")
  private String chiefComplaint; //lookup

  @Column(name = "opd_lookup_detail_nc_id")
  private String opdLookupDetailNcId; //lookupDetail

  @Column(name = "duration")
  private Double duration;

  @Column(name = "duration_unit_id")
  private String durationUnitId; //lookup

  @Column(name = "duration_unit_name")
  private String durationUnitName; //lookup
}
