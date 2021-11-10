package com.egen.hsms.opd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RadiologyTestItemDTO {

    private Long id;
    private String itemName;
    private String reportHeader;
    @NotEmpty
    private String itemUid;
    private String testShortName;
    private Double normalDeliveryHour;
    private Double urgentDeliveryHour;
    private Double salesPrice;
    private Long serviceUnitPkNo;
    private String departmentName;
    private Double statDeliveryHour;
    private Integer status;
}
