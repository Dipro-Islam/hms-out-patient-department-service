package com.egen.hsms.opd.dto;

import lombok.Data;

@Data
public class RadiologyModalityTypeDto {

    private Long id;
    private Long itemId;
    private Long modalityId;
    private String itemName;
    private String modalityName;
    private Integer status;
}
