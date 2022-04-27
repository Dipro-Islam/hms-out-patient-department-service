package co.egen.somch.opd.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;


@Entity
@Table(name = "opd_lookup_detail_department")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class OpdLookupDetailDepartment extends Auditable {
	
	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "lookup_detail_id", nullable = false, foreignKey = @ForeignKey(name = "fk_opd_lookup_detail_department_lookup_detail_id"))
  private OpdLookupDetail opdLookupDetail;

  @Column(name = "lookup_detail_id", insertable = false, updatable = false)
  private String opdLookupDetailId;

  @Column(name = "department_id")
  private String departmentId;

  @Column(name = "department_name")
  private String departmentName;

  @Column(name = "default_indicator")
  private Boolean defaultIndicator;

  //todo: need to update opd service(department) when update in registration service
}
