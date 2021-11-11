package com.egen.hsms.opd.dto;

 public interface RadiologyItemResponseDto {

     public String itemUid();
     public String itemName();
     public Double salesPrice();
     public Double normalDeliveryHour();
     public Double urgentDeliveryHour();
     public Integer status();
     public Long serviceUnitPkNo();
     public String testShortName();
     public String departmentName();
     public Double statDeliveryHour();
}
