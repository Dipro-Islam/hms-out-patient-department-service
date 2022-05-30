package co.egen.somch.opd.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.List;


@Entity
@Table(name = "opd_dynamic_group_detail")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class DynamicGroupDetail extends Auditable {
	
	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "dynamic_group_id", foreignKey = @ForeignKey(name = "fk_opd_dynamic_group_detail_dynamic_group_id"))
  private DynamicGroup dynamicGroup;

  @Column(name = "dynamic_group_id", insertable = false, updatable = false)
  private String dynamicGroupId;

  @Column(name = "detail_text")
  private String detailText;

  @Column(name = "description")
  private String description;

  @Column(name = "serial_no")
  private Integer serialNo;

  @Column(name = "default_indicator")
  private Boolean defaultIndicator;

  @Column(name = "value_type_indicator")
  private Boolean valueTypeIndicator;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "parent_id", foreignKey = @ForeignKey(name = "fk_opd_dynamic_group_detail_parent_id"))
  private DynamicGroupDetail parentDynamicGroupDetail;

  @Column(name = "parent_id", insertable = false, updatable = false)
  private String parentDynamicGroupDetailId;

/*  @OneToMany(mappedBy = "dynamicGroupDetail", fetch = FetchType.LAZY)
  private List<PhysicalFinding> physicalFindingList;*/

  @OneToMany(mappedBy = "dynamicGroupDetail", fetch = FetchType.LAZY)
  private List<DynamicGroupDetailRelation> dynamicGroupDetailRelationList;
}
