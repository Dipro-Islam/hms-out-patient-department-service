package com.egen.hsms.opd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SupplierDTO {
    private String id;
    private String supplierUid;
    private String supplierName;
    private String companyName;
    private String description;
    private String address1;
    private String address2;
    private String mobile;
    private String phone1;
    private String phone2;
    private String fax;
    private String email;
    private String web;
    private String contactPerson;
    private String contactPersonJobtitle;
    private String contactPersonPhone;
    private Boolean foreignInd;
    private Boolean manufecturerInd;
    private Boolean supplierIndicator;
    private Boolean biddingCapableInd;
    private String countryName;
    private Boolean status;

}
