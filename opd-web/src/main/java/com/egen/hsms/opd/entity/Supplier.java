package com.egen.hsms.opd.entity;

import com.egen.hsms.common.entity.Auditable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "edi_supplier")
public class Supplier extends Auditable<String> {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "supplier_pk_no")
    private Long id;
    @Column(name = "supplier_uid")
    private String supplierUid;
    @Column(name = "supplier_name")
    private String supplierName;
    @Column(name = "company_name")
    private String companyName;
    @Column(name = "descr")
    private String description;
    @Column(name = "addr1")
    private String address1;
    @Column(name = "addr2")
    private String address12;
    @Column(name = "mobile")
    private String mobile;
    @Column(name = "phone1")
    private String phone1;
    @Column(name = "phone2")
    private String phone2;
    @Column(name = "fax")
    private String fax;
    @Column(name = "e_mail")
    private String email;
    @Column(name = "web")
    private String web;
    @Column(name = "contact_person")
    private String contactPerson;
    @Column(name = "cp_jobtitle")
    private String contactPersonJobtitle;
    @Column(name = "cp_phone")
    private String contactPersonPhone;
    @Column(name = "foreign_ind")
    private Integer foreignInd;
    @Column(name = "manufecturer_ind")
    private Integer manufecturerInd;
    @Column(name = "supplier_ind")
    private Integer supplierIndicator;
    @Column(name = "bidding_capable_ind")
    private Integer biddingCapableInd;
    @Column(name = "country_name")
    private String countryName;
    @Column(name = "status")
    private Integer status;

}
