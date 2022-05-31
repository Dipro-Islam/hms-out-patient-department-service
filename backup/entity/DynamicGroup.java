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
@Table(name = "opd_dynamic_group")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class DynamicGroup extends Auditable {
	
	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;

  @Column(name = "name")
  private String name;

  @Column(name = "serial_no")
  private Integer serialNo;

  @Column(name = "description")
  private String description;

  @Column(name = "dynamic_group_type")
  private String dynamicGroupType;

/*  @OneToMany(mappedBy = "dynamicGroup", fetch = FetchType.LAZY)
  private List<PhysicalFinding> physicalFindingList;*/

  @OneToMany(mappedBy = "dynamicGroup", fetch = FetchType.LAZY)
  private List<DynamicGroupDetail> dynamicGroupDetailList;

  @OneToMany(mappedBy = "dynamicGroup", fetch = FetchType.LAZY)
  private List<DynamicGroupDepartment> dynamicGroupDepartmentList;
}
