package com.egen.hsms.opd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PathologyItemDto {

    private String id;
    private String itemName;
    private Long department;
    private String departmentName;
    private String testShortName;
    private Integer dynamicRateInd;

    private Double normalDeliveryHour;
    private Double urgentDeliveryHour;
    private Integer numberOfSampleCollection;
    private String specialInstructions;

    private Integer numberOfLabel;
    private String testMethod;
    private String examByGender;
    private String minimumCollectionVolume;

    private Long analyzer;
    private String analyzerName;
    private Long dmpSample;
    private String sampleName;
    private Integer containerIndicator;
    private Long testTemporaryId;

    private String reportHeader;
    private String interpretation;
    private String note;
    private String plainText;

}
