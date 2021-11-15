package com.egen.hsms.opd.entity;

import com.egen.hsms.common.entity.Auditable;
import com.egen.hsms.common.entity.Department;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.*;

@Entity
@Table(name = "prs_s_lookup_advice_setup")
@Getter
@Setter
@ToString
public class AdviceSetup extends Auditable<String> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "pres_lookup_advice_pk_no")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "pres_lookup_adv_gr_pk_no")
    private AdviceGroup adviceGroup;

    @Column(name="pres_lookup_adv_gr_pk_no", insertable = false, updatable = false)
    private Long adviceGroupId;

    @ManyToOne
    @JoinColumn(name = "pres_lookuplist_pk_no")
    private PrescriptionLookupList prescriptionLookupList;

    @ManyToOne
    @JoinColumn(name = "pres_lookuplist_su_pk_no")
    private Department department;

    @Column(name="pres_lookuplist_su_pk_no", insertable = false, updatable = false)
    private Long departmentId;

    @Column(name = "status")
    private Integer status;

}
