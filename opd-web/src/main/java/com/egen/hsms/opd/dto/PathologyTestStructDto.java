package com.egen.hsms.opd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PathologyTestStructDto {
    private String id;
    private String testStructureUid;
    private String serialNumber;
    private String attribute;
    private String unit;
    private String status;
    private String testAttrGroupId;
    private String pathologyItemId;
    private Boolean isGS;
    private Boolean isSF;
    private Boolean isHP;
    private Boolean isGI;
}
