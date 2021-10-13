package com.egen.hsms.opd.entity;

import com.egen.hsms.common.entity.Auditable;
import lombok.Data;

import javax.persistence.*;

@Entity
@Table(name = "dmp_s_analyzerattr")
@Data
public class Analyzer extends Auditable<String> {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "analyzerattr_pk_no")
    private Long id;
    @Column(name = "analyzer_name")
    private String analyzerName;
    @Column(name = "teststruct_no")
    private String testStructNo;
    @Column(name = "machine_attrib")
    private String machineAttribute;
    @Column(name = "analyzer_no")
    private String analyzerNo;
    @Column(name = "panel_attrib")
    private String panelAttribute;
    @Column(name = "normal_result")
    private String normalResult;
    @Column(name = "analyzerattr_uid")
    private String analyzerAttributeUid;
    @Column(name = "unit")
    private String unit;
    @Column(name = "status")
    private Integer status;
}
