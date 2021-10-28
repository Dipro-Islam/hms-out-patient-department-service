package com.egen.hsms.opd.entity;

import com.egen.hsms.common.entity.Auditable;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.*;

@Entity
@Table(name = "ssa_serviceunit")
@Getter
@Setter
@ToString
public class ServiceUnit extends Auditable<String> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "su_pk_no")
    private Long id;

    @Column(name = "su_name")
    private String serviceUnitName;

}
