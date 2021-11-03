package com.egen.hsms.common.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class PackTypeEntryDto {

    private Long id;
    private String itemTypeUid;
    private String packTypeName;
    private Double slNo;
    private String packTypeDescription;
    private Integer status;

}
