package com.egen.hsms.opd.entity;

import com.egen.hsms.common.entity.Auditable;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name = "dmp_s_teststruct")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PathologyTestStruct extends Auditable<String> {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "teststruct_no")
    private Long id;

    @Column(name = "teststruct_uid")
    private String testStructureUid;

    @Column(name = "sl_no")
    private Integer serialNumber;

    @Column(name = "attr")
    private String attribute;

    @Column(name = "unit")
    private String unit;

    @Column(name = "status")
    private Integer status;

    @Column(name = "is_gs")
    private Boolean isGS;

    @Column(name = "is_sf")
    private Boolean isSF;

    @Column(name = "is_hp")
    private Boolean isHP;

    @Column(name = "is_gi")
    private Boolean isGI;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "test_group_pk_no")
//    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private PathologyTestAttributeGroup pathologyTestAttributeGroup;

    @ManyToOne(fetch = FetchType.LAZY)
//    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @JoinColumn(name = "item_pk_no")
    private PathologyItem pathologyItem;

}
