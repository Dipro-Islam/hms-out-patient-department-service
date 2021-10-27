package com.egen.hsms.opd.entity;

import com.egen.hsms.common.entity.Auditable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name = "dmp_s_testreferencevalue")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class PathologyTestReferenceValue extends Auditable<String> {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "referencevalue_no")
    private Long id;

    @Column(name = "gender")
    private String gender;

    @Column(name = "normal_result")
    private String normalResult;

    @Column(name = "low_result")
    private Double lowResult;

    @Column(name = "high_result")
    private Double highResult;

    @Column(name = "low_critical_result")
    private Double lowCriticalResult;

    @Column(name = "high_critical_result")
    private Double highCriticalResult;

    @Column(name = "analyzerdtl_no")
    private Double analyzerdtlNo;

    @Column(name = "low_age_yy")
    private Double lowAgeYy;

    @Column(name = "low_age_mm")
    private Double lowAgeMm;

    @Column(name = "low_age_dd")
    private Double lowAgeDd;

    @Column(name = "high_age_yy")
    private Double highAgeYy;

    @Column(name = "high_age_mm")
    private Double highAgeMm;

    @Column(name = "high_age_dd")
    private Long highAgeDd;

    @Column(name = "status")
    private Integer status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "teststruct_no")
    private PathologyTestStruct pathologyTestStruct;

    @Column(name = "ref_group_pk_no")
    private Long refGroupPkNo;
}
