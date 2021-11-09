package com.egen.hsms.opd.dto;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class AdviceSetupSearchDTO {

    private Long serviceUnitId;
    private Long adviceGroupId;
    private int page = 0;
    private int size = 10;
}
