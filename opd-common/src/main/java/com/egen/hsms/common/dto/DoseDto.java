package com.egen.hsms.common.dto;


import lombok.Data;

@Data
public class DoseDto {

    private Long id;
    private String doseUid;
    private String doseName;
    private Double slNo;
    private String doseDescription;
    private Integer status;


}
