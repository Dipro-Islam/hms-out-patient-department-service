package co.egen.somch.opd.entity;


import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "opd_prescription_template_dental_finding_detail")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PrescriptionTemplateDentalFindingDetail extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_template_dental_finding_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_template_dental_finding_detail_dental_finding_id"))
  private PrescriptionTemplateDentalFinding prescriptionTemplateDentalFinding;

  @Column(name = "prescription_template_dental_finding_id", insertable = false, updatable = false)
  private String prescriptionTemplateDentalFindingId;

  @Column(name = "user_input")
  private String userInput;
  @Column(name = "opd_lookup_detail_id")
  private String opdLookupDetailId;
  @Column(name = "opd_lookup_detail_name")//clinicalFindingId
  private String opdLookupDetailName;
  @Column(name = "opd_lookup_detail_nc_id")//clinicalFindingName
  private String opdLookupDetailNcId;

}