package com.egen.hsms.opd.dto;

import javax.validation.constraints.NotEmpty;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PrescriptionLookupDto {

    private Long id;
    @NotEmpty
    private String lookupName;
    @NotEmpty
    private String lookupUid;
    private String lookupDescription;
    private String sqlWhereClause;
    private Integer status;

}
