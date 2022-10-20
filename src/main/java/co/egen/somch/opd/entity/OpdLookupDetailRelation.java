package co.egen.somch.opd.entity;

import co.egen.somch.common.enums.opd_service.OpdLookupDetailRelationTypeEnum;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *  1. all fist column will be the opd service lookup detail value
 *  and all second column will be the other service lookup detail value
 *
 *  2. 2nd column should consider as one and 1st column as many (one to many will be 2nd column to 1st column)
 *  */

@Entity
@Table(name = "opd_lookup_detail_relation")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class OpdLookupDetailRelation extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

// 1st column
  @Column(name = "first_lookup_detail_id", nullable = false)
  private String firstLookupDetailId;

  @Column(name = "first_lookup_detail_name", nullable = false)
  private String firstLookupDetailName;

  @Column(name = "first_lookup_enum_key")
  private String firstLookupEnumKey;

  @Column(name = "first_lookup_enum_value")
  private String firstLookupEnumValue;


  //second column
  @Column(name = "second_lookup_detail_id", nullable = false)
  private String secondLookupDetailId;

  @Column(name = "second_lookup_detail_name", nullable = false)
  private String secondLookupDetailName;

  @Column(name = "second_lookup_enum_key")
  private String secondLookupEnumKey;

  @Column(name = "second_lookup_enum_value")
  private String secondLookupEnumValue;

  @Column(name = "lookup_detail_type", nullable = false)
  @Enumerated(EnumType.STRING)
  private OpdLookupDetailRelationTypeEnum opdLookupDetailRelationTypeEnum;

}
