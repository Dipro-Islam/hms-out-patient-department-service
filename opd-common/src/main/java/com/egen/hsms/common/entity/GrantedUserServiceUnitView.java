package com.egen.hsms.common.entity;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "granted_user_su_vw")
@Getter
@Setter
public class GrantedUserServiceUnitView {

    @Id
    @Column(name = "su_pk_no")
    private Long id;

    @Column(name = "radiology_ind")
    private Integer radiologyInd;

    @Column(name = "dental_ind")
    private Integer dentalInd;

    @Column(name = "pathology_ind")
    private Integer pathologyInd;

    @Column(name = "user_name")
    private String username;

    @Column(name = "user_pk_no")
    private Long userId;

    @Column(name = "serial_number")
    private Long serialNumber;

    @Column(name = "ot_ind")
    private Integer otInd;

    @Column(name = "su_name")
    private String serviceUnitName;

    @Column(name = "clinical_su_ind")
    private Integer clinicalSuInd;

    @Column(name = "med_store_ind")
    private Integer medStoreInd;

    @Column(name = "ipd_ind")
    private Integer ipdInd;

    @Column(name = "eye_ind")
    private Integer eyeInd;

    @Column(name = "status")
    private Integer status;

}
