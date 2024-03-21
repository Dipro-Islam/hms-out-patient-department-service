package co.egen.somch.opd.entity;


import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "opd_prescription_dental_finding")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PrescriptionDentalFinding extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "id_temp")
  private String idTemp;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_id",
    foreignKey = @ForeignKey(name = "fk_opd_prescription_dental_finding_prescription_id"))
  private Prescription prescription;

  @Column(name = "prescription_id", insertable = false, updatable = false)
  private String prescriptionId;

  @Column(name = "patient_id")
  private String patientId;

  @Column(name = "patient_reg_id")
  private String patientRegId;

  @Column(name = "prescription_nc_id")
  private String prescriptionNcId;

  @Column(name = "admission_id")
  private String admissionId;

  @Column(name = "admission_nc_id")
  private String admissionNcId;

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

  @OneToMany(mappedBy = "prescriptionDentalFinding", fetch = FetchType.LAZY)
  private List<PrescriptionDentalFindingDetail> prescriptionDentalFindingDetailList;

  public PrescriptionDentalFinding(String id) {
    this.id = id;
  }
}
