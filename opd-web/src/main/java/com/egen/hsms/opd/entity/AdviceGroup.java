package com.egen.hsms.opd.entity;

import com.egen.hsms.common.entity.Auditable;
import com.egen.hsms.common.entity.Department;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.*;

@Entity
@Table(name = "prs_s_lookup_advice_group")
@Getter
@Setter
@ToString
public class AdviceGroup extends Auditable<String> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "pres_lookup_adv_gr_pk_no")
    private Long id;

    @Column(name = "advice_group_name")
    private String adviceGroupName;

//    @Column(name = "department_pk_no")
//    private Long departmentId;

    @ManyToOne
    @JoinColumn(name = "department_pk_no")
    private Department department;

    @Column(name = "default_ind")
    private Integer defaultInd;

    @Column(name = "status")
    private Integer status;

}
