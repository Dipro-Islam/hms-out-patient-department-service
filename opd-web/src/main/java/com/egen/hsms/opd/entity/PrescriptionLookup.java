package com.egen.hsms.opd.entity;

import com.egen.hsms.common.entity.Auditable;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import javax.persistence.*;

@Entity
@Table(name = "prs_s_lookup")
@Getter
@Setter
@ToString
public class PrescriptionLookup extends Auditable<String> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "pres_lookup_pk_no")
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
