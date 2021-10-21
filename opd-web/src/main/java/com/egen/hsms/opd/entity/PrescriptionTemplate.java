package com.egen.hsms.opd.entity;

import com.egen.hsms.common.entity.Auditable;
import lombok.Data;

import javax.persistence.*;

@Data
@Entity
@Table(name = "prs_s_template")
public class PrescriptionTemplate extends Auditable<String> {

    private static final long serialVersionUID = -2463905210254713085L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pres_template_pk_no")
    private Long id;

    @Column(name = "template_link")
    private String link;

    @Column(name = "template_name")
    private String name;

    @Column(name = "template_type")
    private Integer type;

    @Column(name = "department_pk_no")
    private Long departmentId;

    @Column(name = "doctor_pk_no")
    private Long doctorId;

    @Column(name = "su_pk_no")
    private Long suPkNo;

    @Column(name = "ipd_ind")
    private Integer ipdStatus = 0;

    @Column(name = "status")
    private Integer status = 1;

    @Column(name = "dental_treatement")
    private String dentalTreatement;
}
