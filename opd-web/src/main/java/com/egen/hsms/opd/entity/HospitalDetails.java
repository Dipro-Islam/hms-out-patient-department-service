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
@Table(name = "ssa_hospital_dtl")
public class HospitalDetails extends Auditable<String> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "hospital_dtl_pk_no", nullable = false)
    private Long id;
    @Column(name = "hospital_slogan")
    private String hospitalSlogan;
    @Column(name = "addrress1")
    private String addressOne;
    @Column(name = "addrress2")
    private String addressTwo;
    @Column(name = "village")
    private String village;
    @Column(name = "thana_po")
    private String thana;
    @Column(name = "district")
    private String district;
    @Column(name = "division")
    private String division;
    @Column(name = "country")
    private String country;
    @Column(name = "telephone1")
    private String telephoneOne;
    @Column(name = "telephone2")
    private String telephoneTwo;
    @Column(name = "logo")
    private String logo;
    @Column(name = "report_footer1")
    private String reportFooterOne;
    @Column(name = "report_footer2")
    private String reportFooterTwo;
    @Column(name = "logon_url")
    private String logOnURL;
    @Column(name = "mail_auth_email_password")
    private String mailAuthEmailPassword;
    @Column(name = "mail_auth_email")
    private String mailAuthEmail;
    @Column(name = "mail_smtp_host")
    private String mailSMTPHost;
    @Column(name = "mail_smtp_port")
    private String mailSMTPPort;
    @Column(name = "pacs_url")
    private String pictureArchiveURL;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hospital_pk_no")
    private Hospital hospital;

}
