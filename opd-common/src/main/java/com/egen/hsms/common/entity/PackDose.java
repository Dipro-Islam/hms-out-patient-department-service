package com.egen.hsms.common.entity;

import lombok.Data;
import lombok.ToString;

import javax.persistence.*;

@Entity
@Table(name = "sgc_packtype_map_with_dose")
@ToString
@Data
public class PackDose extends Auditable<String> {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "packtype_dose_pk_no")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "dose_pk_no")
    private Dose dose;

    @ManyToOne
    @JoinColumn(name = "packtype_pk_no")
    private PackTypeEntry packTypeEntry;

    @Column(name = "serial_no")
    private Integer serialNo;

}
