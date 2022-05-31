package co.egen.somch.opd.entity;
/*
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;*/

/*

@Entity
@Table(name = "opd_physical_finding_info")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionPhysicalFinding extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_id", foreignKey = @ForeignKey(name = "fk_opd_physical_finding_info_prescription_id"))
  private Prescription prescription;

  @Column(name = "prescription_id", insertable = false, updatable = false)
  private String prescriptionId;


  @Column(name = "prescription_nc_id")
  private String prescriptionNcId;

  @Column(name = "admission_id")
  private String admissionId;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "dynamic_group_id", foreignKey = @ForeignKey(name = "fk_opd_physical_finding_info_dynamic_group_id"))
  private DynamicGroup dynamicGroup;

  @Column(name = "dynamic_group_id", insertable = false, updatable = false)
  private String dynamicGroupId;

  @Column(name = "dynamic_group_name")
  private String dynamicGroupName;


  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "dynamic_group_detail_id", foreignKey = @ForeignKey(name = "fk_opd_physical_finding_info_dynamic_group_detail_id"))
  private DynamicGroupDetail dynamicGroupDetail;

  @Column(name = "dynamic_group_detail_id", insertable = false, updatable = false)
  private String dynamicGroupDetailId;

  @Column(name = "dynamic_group_detail_name")
  private String dynamicGroupDetailName;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "dynamic_group_detail_relation_id", foreignKey = @ForeignKey(name = "fk_opd_physical_finding_info_dynamic_group_detail_relation_id"))
  private DynamicGroupDetailRelation dynamicGroupDetailRelation;

  @Column(name = "dynamic_group_detail_relation_id", insertable = false, updatable = false)
  private String dynamicGroupDetailRelationId;

  @Column(name = "dynamic_group_detail_relation_name")
  private String dynamicGroupDetailRelationName;

  @Column(name = "serial_no")
  private String serialNo;

  @Column(name = "eye_indicator")
  private String eyeIndicator;

  @Column(name = "other_value")
  private String otherValue;

}
*/
