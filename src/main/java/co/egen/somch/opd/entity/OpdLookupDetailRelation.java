package co.egen.somch.opd.entity;

import co.egen.somch.common.enums.opd_service.OpdLookupDetailRelationTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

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

  @Column(name = "first_lookup_detail_id", nullable = false)
  private String firstLookupDetailId;

  @Column(name = "first_lookup_detail_name", nullable = false)
  private String firstLookupDetailName;

  @Column(name = "first_lookup_enum_key")
  private String firstLookupEnumKey;

  @Column(name = "first_lookup_enum_value")
  private String firstLookupEnumValue;

  @Column(name = "first_lookup_detail_type", nullable = false)
  @Enumerated(EnumType.STRING)
  private OpdLookupDetailRelationTypeEnum firstLookupDetailType;

  @Column(name = "second_lookup_detail_id", nullable = false)
  private String secondLookupDetailId;

  @Column(name = "second_lookup_detail_name", nullable = false)
  private String secondLookupDetailName;

  @Column(name = "second_lookup_enum_key")
  private String secondLookupEnumKey;

  @Column(name = "second_lookup_enum_value")
  private String secondLookupEnumValue;

  @Column(name = "second_lookup_detail_type", nullable = false)
  @Enumerated(EnumType.STRING)
  private OpdLookupDetailRelationTypeEnum secondLookupDetailType;

}
