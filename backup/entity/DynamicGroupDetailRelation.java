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
@Table(name = "opd_dynamic_group_detail_relation")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class DynamicGroupDetailRelation extends Auditable {
	
	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "dynamic_group_detail_id", foreignKey = @ForeignKey(name = "fk_opd_dynamic_group_detail_relation_dynamic_group_detail_id"))
  private DynamicGroupDetail dynamicGroupDetail;

  @Column(name = "dynamic_group_detail_id", insertable = false, updatable = false)
  private String dynamicGroupDetailId;

  @Column(name = "detail_text")
  private String detailText;

  @Column(name = "description")
  private String description;

  @Column(name = "serial_no")
  private Integer serialNo;

  @Column(name = "default_indicator")
  private Boolean defaultIndicator;

/*  @OneToMany(mappedBy = "dynamicGroupDetailRelation", fetch = FetchType.LAZY)
  private List<PhysicalFinding> physicalFindingList;*/
}
