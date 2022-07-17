package co.egen.somch.opd.entity;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "opd_prescription_template_past_history")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionTemplatePastHistory extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_template_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_template_past_history_prescription_template_id"))
  private PrescriptionTemplate prescriptionTemplate;

  @Column(name = "prescription_template_id", insertable = false, updatable = false)
  private String prescriptionTemplateId;

  @Column(name = "admission_id")
  private String admissionId;

  @Column(name = "past_history_id")
  private String pastHistoryId; //lookup

  @Column(name = "past_history")
  private String pastHistory; //lookup

  @Column(name = "opd_lookup_detail_nc_id")
  private String opdLookupDetailNcId; //lookupDetail

  @Column(name = "duration")
  private Double duration;

  @Column(name = "duration_unit_id")
  private String durationUnitId; //lookup

  @Column(name = "duration_unit_name")
  private String durationUnitName; //lookup
}
