package com.egen.hsms.common.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.*;

@Entity
@Table(name = "ssa_lookup")
@Getter
@Setter
@ToString
public class Lookup extends Auditable<String> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "lookup_pk_no")
    private Long id;

    @Column(name = "lookup_uid")
    private String lookupUid;

    @Column(name = "lookup_name")
    private String lookupName;

    @Column(name = "lookup_desc")
    private String lookupDescription;

    @Column(name = "sql_where_clause")
    private String sqlWhereClause;

    @Column(name = "status")
    private Integer status;
}
