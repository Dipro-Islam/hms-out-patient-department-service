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
@Table(name = "opd_item_type")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class ItemType extends Auditable {

  //todo: can be replace by lookupDetail

	@Id
	@GeneratedValue(generator = "uuid")
	@GenericGenerator(name = "uuid", strategy = "uuid2")
	private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "parent_id", foreignKey = @ForeignKey(name = "fk_opd_item_type_parent_id"))
  private ItemType parentItemType;

  @Column(name = "parent_id", insertable = false, updatable = false)
  private String parentId;

  @Column(name = "name")
  private String name;

  @Column(name = "serial_no")
  private Integer serialNo;


  @OneToMany(mappedBy = "itemType", fetch = FetchType.LAZY)
  private List<ItemDetail> itemDetailList;
}
