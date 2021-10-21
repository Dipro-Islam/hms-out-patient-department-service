package com.egen.hsms.common.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.*;

@Entity
@Table(name = "ssa_grant_su")
@Getter
@Setter
@ToString
public class GrantServiceUnit extends Auditable<String>{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "grantsu_pk_no")
    private Long id;

    @Column(name = "user_pk_no")
    private Long userId;

    @Column(name = "su_pk_no")
    private Long serviceUnitId;

    @Column(name = "default_ind")
    private Integer defaultInd;

    @Column(name = "samaple_receive_ind")
    private Integer sampleReceiveInd;

    @Column(name = "save_ind")
    private Integer saveInd;

    @Column(name = "verify_ind")
    private Integer verifyInd;

    @Column(name = "finalize_ind")
    private Integer finalizeInd;

    @Column(name = "preview_ind")
    private Integer previewInd;

    @Column(name = "print_final_ind")
    private Integer printFinalInd;

    @Column(name = "result_edit_ind")
    private Integer resultEditInd;

    @Column(name = "all_su_ind")
    private Integer allSuInd;

    @Column(name = "user_name")
    private String username;

    @Column(name = "su_name")
    private String serviceUnitName;

    @Column(name = "status")
    private Integer status;








}
