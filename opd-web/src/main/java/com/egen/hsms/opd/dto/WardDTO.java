package com.egen.hsms.opd.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import javax.validation.constraints.NotEmpty;
import java.util.Date;

@Data
@ToString
@NoArgsConstructor
public class WardDTO {

    private Long id;
    private String wardUid;
    private String wardName;
    private String genderInd;
    private Long wardTypeLookupPkNo;
    private Long categoryLookupPkNo;
    private Integer ccuInd;
    private Integer icuInd;
    private Integer nicuInd;
    private Integer hduInd;
    private Integer emrInd;
    private Integer vipInd;
    private Integer status;
    private Long serviceUnitPkNo;
    private Long roomPkNo;
    private String gender;
}
