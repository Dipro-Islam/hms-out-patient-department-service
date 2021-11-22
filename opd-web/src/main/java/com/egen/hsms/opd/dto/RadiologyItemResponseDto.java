package com.egen.hsms.opd.dto;

 public interface RadiologyItemResponseDto {

      Long getId();
      String getItemUid();
      String getItemName();
      Double getSalesPrice();
      Double getNormalDeliveryHour();
      Double getUrgentDeliveryHour();
      Integer getStatus();
      Long getServiceUnitPkNo();
      String getTestShortName();
      String getDepartmentName();
      Double getStatDeliveryHour();
      String getReportHeader();
}
