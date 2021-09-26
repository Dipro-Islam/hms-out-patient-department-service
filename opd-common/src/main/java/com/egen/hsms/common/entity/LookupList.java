package com.egen.hsms.common.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.*;

@Entity
@Table(name = "ssa_lookuplist")
@Getter
@Setter
@ToString
public class LookupList extends Auditable<String> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "lookuplist_pk_no")
    private Long id;

    @Column(name = "lookuplist_uid")
    private String lookupListUid;

    @Column(name = "lookuplist_name")
    private String lookupListName;

    @Column(name = "lookuplist_desc")
    private String lookupListDesc;

    @Column(name = "lookup_pk_no")
    private Long lookupId;

    @Column(name = "lookuplist_pk_no_parent")
    private Long lookupListParentId;

    @Column(name = "serial_no")
    private Integer serialNo;

    @Column(name = "default_ind")
    private Integer defaultInd;

    private Integer status;
}
