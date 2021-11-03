package com.egen.hsms.opd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MedicineItemDto {
    private String id;
    private String packType;
    private String packTypeName;
    private String itemUid;
    private String department;
    private String departmentName;
    private String supplier;
    private String supplierName;
    private String itemName;
    private String generic;
    private String genericName;
    private String manufacturer;
    private String manufacturerName;
    private String unitOfMeasurement;
    private String unitOfMeasurementName;
    private String salesPrice;
    private String reOrderLevel;
    private Boolean foreignInd;
    private Boolean singleMedicineQtyIndicator;
    private Boolean demandIndicator;
    private Boolean edsimsFlag;
    private Boolean expireable;
    private Boolean quantityAdjustExcludeIndicator;
    private Boolean status;
}
