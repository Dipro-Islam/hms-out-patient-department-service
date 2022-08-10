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

  @Column(name = "lookup_detail_id_one", nullable = false)
  private String opdLookupDetailIdOne;

  @Column(name = "lookup_detail_name_one", nullable = false)
  private String lookupDetailNameOne;

  @Column(name = "lookup_enum_key_one")
  private String lookupEnumKeyOne;

  @Column(name = "lookup_enum_value_one")
  private String lookupEnumValueOne;

  @Column(name = "lookup_detail_type_one", nullable = false)
  private String opdLookupDetailTypeOne;


  @Column(name = "lookup_detail_id_many", nullable = false)
  private String opdLookupDetailIdMany;

  @Column(name = "lookup_detail_name_many", nullable = false)
  private String lookupDetailNameMany;

  @Column(name = "lookup_enum_key_many")
  private String lookupEnumKeyMany;

  @Column(name = "lookup_enum_value_many")
  private String lookupEnumValueMany;

  @Column(name = "lookup_detail_type_many", nullable = false)
  private String opdLookupDetailTypeMany;

}
