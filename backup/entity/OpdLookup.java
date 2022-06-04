package co.egen.somch.opd.entity;

/*import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.List;*/

/*
@Entity
@Table(name = "opd_lookup")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class OpdLookup extends Auditable {
	
	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;

  @Column(name = "name")
  private String name;

  @Column(name = "description")
  private String description;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "parent_id", foreignKey = @ForeignKey(name = "fk_opd_lookup_parent_id"))
  private OpdLookup parentOpdLookup;

  @Column(name = "parent_id", insertable = false, updatable = false)
  private String parentOpdLookupId;

  @OneToMany(mappedBy = "opdLookup", fetch = FetchType.LAZY)
  private List<OpdLookupDetail> opdLookupDetailList;
}
*/
