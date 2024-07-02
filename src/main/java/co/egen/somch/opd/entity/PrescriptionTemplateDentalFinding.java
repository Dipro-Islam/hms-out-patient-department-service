package co.egen.somch.opd.entity;


import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "opd_prescription_template_dental_finding")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PrescriptionTemplateDentalFinding extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "id_temp")
  private String idTemp;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_template_id")
  private PrescriptionTemplate prescriptionTemplate;

  @Column(name = "prescription_template_id", insertable = false, updatable = false)
  private String prescriptionTemplateId;

  @Column(name = "teeth_id")
  private String teethId; //opdLookupdetailId
  @Column(name = "teeth_name")
  private String teethName; //opdLookupdetailName
  @Column(name = "teeth_nc_id")
  private String teethNcId; //opdLookupdetailNcId
  @Column(name = "other_finding", length = 5000)
  private String otherFinding;
  @Column(name = "other_finding_flag")
  private Boolean otherFindingFlag;

  @OneToMany(mappedBy = "prescriptionTemplateDentalFinding", fetch = FetchType.LAZY)
  private List<PrescriptionTemplateDentalFindingDetail> prescriptionTemplateDentalFindingDetailList;

  public PrescriptionTemplateDentalFinding(String id) {
    this.id = id;
  }
}
