package com.egen.hsms.opd.entity;

import com.egen.hsms.common.entity.Auditable;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Date;

@Entity
@NoArgsConstructor
@Table(name = "emrip_s_ward")
@Data
public class Ward extends Auditable<String> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ward_pk_no")
    private Long id;
    @Column(name = "ward_uid")
    private String wardUid;
    @Column(name = "ward_name")
    private String wardName;
    @Column(name = "gender_ind")
    private String genderInd;
    @Column(name = "wardtype_lookup_pk_no")
    private Long wardTypeLookupPkNo;
    @Column(name = "category_lookup_pk_no")
    private Long categoryLookupPkNo;
    @Column(name = "ccu_ind")
    private Integer ccuInd;
    @Column(name = "icu_ind")
    private Integer icuInd;
    @Column(name = "nicu_ind")
    private Integer nicuInd;
    @Column(name = "hdu_ind")
    private Integer hduInd;
    @Column(name = "emr_ind")
    private Integer emrInd;
    @Column(name = "vip_ind")
    private Integer vipInd;
    @Column(name = "room_pk_no")
    private Long roomPkNo;
//    @Column(name = "au_entry_session", nullable = false)
//    private String auEntrySession;
//    @Column(name = "au_entry_hospital_pk_no", nullable = false)
//    private Long auEntryHospitalPkNo;
//    @Column(name = "au_update_session")
//    private String auUpdateSession;
//    @Column(name = "au_update_hospital_pk_no")
//    private Long auUpdateHospitalPkNo;
//    @Column(name = "au_sync_hospital_pk_no")
//    private Long auSyncHospitalPkNo;
//    @Column(name = "au_sync_at")
//    private Date auSyncAt;
    @Column(name = "gender_text")
    private String gender;


}
