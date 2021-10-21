package com.egen.hsms.opd.entity;

import com.egen.hsms.common.entity.Auditable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import javax.persistence.*;
import java.util.Date;

@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "ssa_hospital")
public class Hospital extends Auditable<String> {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "hospital_pk_no", nullable = false)
    private Long id;
    @Column(name = "hospital_uid")
    private String hospitalUid;
    @Column(name = "hospital_name")
    private String hospitalName;
    @Column(name = "hospital_alias")
    private String hospitalAlias;
    @Column(name = "email")
    private String email;
    @Column(name = "website")
    private String website;
    @Column(name = "sl_no")
    private String serialNo;
    @Column(name = "hospital_ind")
    private Integer hospitalInd;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "hospital_dtl_pk_no")
    private HospitalDetails hospitalDetails;


    public Hospital(String hospitalUid, String hospitalName, String hospitalAlias, String email, String website,
                    String serialNo, Integer hospitalInd, HospitalDetails hospitalDetails) {
        this.hospitalUid = hospitalUid;
        this.hospitalName = hospitalName;
        this.hospitalAlias = hospitalAlias;
        this.email = email;
        this.website = website;
        this.serialNo = serialNo;
        this.hospitalInd = hospitalInd;
        this.hospitalDetails = hospitalDetails;
    }
}
