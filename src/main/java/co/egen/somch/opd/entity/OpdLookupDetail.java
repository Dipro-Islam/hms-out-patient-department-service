package co.egen.somch.opd.entity;

import co.egen.somch.common.enums.opd_service.OpdLookupEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "opd_lookup_detail")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class OpdLookupDetail extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "name")
  private String name;

  @Column(name = "description")
  private String description;

  @Column(name = "serial_no")
  private Integer serialNo;

  @Column(name = "opd_lookup_detail_nc_id")
  private String opdLookupDetailNcId;

  @Column(name = "lookup_enum_key")
  @Enumerated(EnumType.STRING)
  private OpdLookupEnum lookupEnumKey;

  @Column(name = "lookup_enum_value")
  private String lookupEnumValue;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "parent_id", foreignKey = @ForeignKey(name = "fk_opd_lookup_detail_parent_id"))
  private OpdLookupDetail parentOpdLookupDetail;

  @Column(name = "parent_id", insertable = false, updatable = false)
  private String parentId;

  @Column(name = "default_indicator")
  private Boolean defaultIndicator;

  @OneToMany(mappedBy = "opdLookupDetailOne", fetch = FetchType.LAZY)
  private List<OpdLookupDetailRelation> opdLookupDetailRelationListOne;

  @OneToMany(mappedBy = "opdLookupDetailMany", fetch = FetchType.LAZY)
  private List<OpdLookupDetailRelation> opdLookupDetailRelationListMany;

//  @OneToMany(mappedBy = "opdLookupDetail", fetch = FetchType.LAZY)
//  private List<OpdLookupDetailDepartment> opdLookupDetailDepartmentList;

  public OpdLookupDetail(String id) {
    this.id = id;
  }
}
