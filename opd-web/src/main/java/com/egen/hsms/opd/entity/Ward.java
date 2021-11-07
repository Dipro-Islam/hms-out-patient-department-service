package com.egen.hsms.opd.entity;

import com.egen.hsms.common.entity.Auditable;
import com.egen.hsms.common.entity.Department;
import com.egen.hsms.common.entity.Room;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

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
    private Long wardTypeLookupPkNo; //@AT this need to be mapping with Ward_Type table
    @Column(name = "category_lookup_pk_no")
    private Long categoryLookupPkNo;  //@AT this need to be mapping with Category_Lookup table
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
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "su_pk_no")
    private Department department;
    @OneToMany(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_pk_no")
    private List<Room> room;
    @Column(name = "gender_text")
    private String gender;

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

}
