package co.egen.somch.opd.entity;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "opd_lookup_detail_relation")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class OpdLookupDetailRelation extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "lookup_detail_id_one", nullable = false, foreignKey = @ForeignKey(name = "fk_opd_lookup_detail_relation_lookup_detail_id_one"))
  private OpdLookupDetail opdLookupDetailOne;

  @Column(name = "lookup_detail_id_one", insertable = false, updatable = false)
  private String opdLookupDetailOneId;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "lookup_detail_id_many", nullable = false, foreignKey = @ForeignKey(name = "fk_opd_lookup_detail_relation_lookup_detail_id_many"))
  private OpdLookupDetail opdLookupDetailMany;

  @Column(name = "lookup_detail_id_many", insertable = false, updatable = false)
  private String opdLookupDetailManyId;

}
