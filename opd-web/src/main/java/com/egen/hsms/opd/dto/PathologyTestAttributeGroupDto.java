package com.egen.hsms.opd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PathologyTestAttributeGroupDto {
    private String id;
    private String testGroupUid;
    private String attrGroupSl;
    private String attrGroup;
    private String status;
}
