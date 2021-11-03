package com.egen.hsms.common.entity;


import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.*;

@Entity
@Table(name = "sgc_packtype")
@ToString
@Data
public class PackTypeEntry extends Auditable<String>{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "packtype_pk_no")
    private Long id;

    @Column(name = "itemtype_uid")
    private String itemTypeUid;

    @Column(name = "pack_type_name")
    private String packTypeName;

    @Column(name = "sl_no")
    private Double slNo;

    @Column(name = "pack_type_description")
    private String packTypeDescription;

}
