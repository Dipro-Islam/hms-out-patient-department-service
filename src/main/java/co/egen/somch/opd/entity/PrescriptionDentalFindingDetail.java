package co.egen.somch.opd.entity;


import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "opd_prescription_dental_finding_detail")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PrescriptionDentalFindingDetail extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_dental_finding_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_dental_finding_detail_dental_finding_id"))
  private PrescriptionDentalFinding prescriptionDentalFinding;

  @Column(name = "prescription_dental_finding_id", insertable = false, updatable = false)
  private String prescriptionDentalFindingId;

/*  @Column(name = "clinical_finding_id")
  private String clinicalFindingId; //opdLookupdetailId
  @Column(name = "clinical_finding_name")
  private String clinicalFindingName; //opdLookupdetailName*/

  @Column(name = "user_input")
  private String userInput;
  @Column(name = "opd_lookup_detail_id")
  private String opdLookupDetailId;
  @Column(name = "opd_lookup_detail_name")//clinicalFindingId
  private String opdLookupDetailName;
  @Column(name = "opd_lookup_detail_nc_id")//clinicalFindingName
  private String opdLookupDetailNcId;

}