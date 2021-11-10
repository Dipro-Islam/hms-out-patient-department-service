package com.egen.hsms.opd.dto;

import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Data
public class RadiologyModalityDto {

    private Long id;
    @NotEmpty
    private String modalityUid;
    private String modalityName;
    private String description;
    private Integer status;
}
