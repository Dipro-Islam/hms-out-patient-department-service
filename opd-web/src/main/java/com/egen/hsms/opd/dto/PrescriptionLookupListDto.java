package com.egen.hsms.opd.dto;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class PrescriptionLookupListDto {

    private Long id;
    private String lookupListName;
    private String lookupListDesc;
    private Long lookupId;
    private Long lookupListParentId;
    private Integer serialNo;
    private Integer defaultInd;
    private Integer status;
}
