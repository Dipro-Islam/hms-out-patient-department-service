package com.egen.hsms.common.dto;

import lombok.Data;

@Data
public class PackDoseDto {
    private Long id;
    private String dose;
    private String doseName;
    private String packTypeEntry;
    private String packTypeEntryName;
    private Integer serialNo;
    private Integer status;

}
