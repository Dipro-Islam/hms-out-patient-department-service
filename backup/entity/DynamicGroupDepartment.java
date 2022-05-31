package co.egen.somch.opd.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;


@Entity
@Table(name = "opd_dynamic_group_department")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class DynamicGroupDepartment extends Auditable {
	
	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "dynamic_group_id", foreignKey = @ForeignKey(name = "fk_opd_dynamic_group_department_group_id"))
  private DynamicGroup dynamicGroup;

  @Column(name = "dynamic_group_id", insertable = false, updatable = false)
  private String dynamicGroupId;

  @Column(name = "serial_no")
  private Integer serialNo;

  @Column(name = "department_id")
  private String departmentId;


}
