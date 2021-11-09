package com.egen.hsms.opd.dto;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class AdviceGroupSearchDTO {

    private Long serviceUnitId;
    private int page = 0;
    private int size = 10;
}
