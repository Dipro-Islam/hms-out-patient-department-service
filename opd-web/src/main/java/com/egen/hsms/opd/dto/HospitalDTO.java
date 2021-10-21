package com.egen.hsms.opd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import javax.validation.constraints.NotEmpty;


@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class HospitalDTO {

    @NotEmpty
    private String hospitalUid;
    @NotEmpty
    private String hospitalName;
    @NotEmpty
    private String hospitalAlias;
    private String email;
    private String website;
    private String serialNo;
    private Integer hospitalInd;
    private Integer status;
    private String hospitalSlogan;    // details part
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
