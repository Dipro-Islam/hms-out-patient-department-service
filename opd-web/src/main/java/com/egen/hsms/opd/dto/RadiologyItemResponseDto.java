package com.egen.hsms.opd.dto;

public interface RadiologyItemResponseDto {

    public String itemName();
    public String reportHeader();
    public String itemUid();
    public String testShortName();
    public Double normalDeliveryHour();
    public Double urgentDeliveryHour();
    public Double salesPrice();
    public Long serviceUnitPkNo();
    public String departmentName();
    public Double statDeliveryHour();
    public Integer status();
}
