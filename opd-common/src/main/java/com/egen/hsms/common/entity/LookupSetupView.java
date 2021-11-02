package com.egen.hsms.common.entity;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "rams_lookup_setup_vw")
@Data
public class LookupSetupView {

    @Id
    @Column(name = "lookuplist_pk_no")
    private Long id;

    @Column(name = "lookuplist_pk_no_parent")
    private Long lookupListParentId;

    @Column(name = "lookuplist_name")
    private String lookupListName;

    @Column(name = "lookup_uid")
    private String lookupUid;

    @Column(name = "lookup_pk_no")
    private Long lookupId;

    @Column(name = "lookup_name")
    private String lookupName;

    @Column(name = "default_ind")
    private Integer defaultInd;

    @Column(name = "lookuplist_uid")
    private String lookupListUid;

    @Column(name = "serial_no")
    private String serialNo;

    @Column(name = "status")
    private Integer status;
}
