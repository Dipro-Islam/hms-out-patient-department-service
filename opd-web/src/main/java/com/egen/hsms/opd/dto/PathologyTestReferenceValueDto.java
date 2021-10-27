package com.egen.hsms.opd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PathologyTestReferenceValueDto {
    private String id;
    private String gender;
    private String normalResult;
    private String lowResult;
    private String highResult;
    private String lowCriticalResult;
    private String highCriticalResult;
//    private String analyzerdtlNo;
    private String lowAgeYy;
    private String lowAgeMm;
    private String lowAgeDd;
    private String highAgeYy;
    private String highAgeMm;
    private String highAgeDd;
    private String status;
    private String pathologyStructId;
    private String refGroupPkNo;
}
