package com.egen.hsms.common.entity;


import lombok.Data;
import lombok.ToString;

import javax.persistence.*;

@Entity
@Table(name = "sgc_dose")
@ToString
@Data
public class Dose extends Auditable<String> {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "dose_pk_no")
    private Long id;

    @Column(name = "dose_uid")
    private String doseUid;

    @Column(name = "dose_name")
    private String doseName;

    @Column(name = "sl_no")
    private Double slNo;

    @Column(name = "dose_description")
    private String doseDescription;


}
