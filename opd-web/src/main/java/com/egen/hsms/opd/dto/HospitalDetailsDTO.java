package com.egen.hsms.opd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class HospitalDetailsDTO {

    private String hospitalSlogan;
    private String addressOne;
    private String addressTwo;
    private String village;
    private String thana;
    private String district;
    private String division;
    private String country;
    private String telephoneOne;
    private String telephoneTwo;
    private String logo;
    private String reportFooterOne;
    private String reportFooterTwo;
    private String logOnURL;
    private String mailAuthEmailPassword;
    private String mailAuthEmail;
    private String mailSMTPHost;
    private String mailSMTPPort;
    private String pictureArchiveURL;
}
