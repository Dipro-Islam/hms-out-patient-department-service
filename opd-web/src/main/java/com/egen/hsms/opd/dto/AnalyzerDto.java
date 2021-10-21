package com.egen.hsms.opd.dto;

import lombok.Data;

@Data
public class AnalyzerDto {
    private Long id;
    //    @NotNull(message = "analyzer name may not be null")
    private String analyzerName;
    private String testStructNo;
    private String machineAttribute;
    private String analyzerNo;
    private String panelAttribute;
    private String normalResult;
    private String analyzerAttributeUid;
    private String unit;
    private Boolean status;
}
