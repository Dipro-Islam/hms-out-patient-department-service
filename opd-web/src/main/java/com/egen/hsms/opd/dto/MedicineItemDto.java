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
    private String itemUid;
    private String departmentId;
    private String supplierId;
    private String itemName;
    private String genericId;
    private String manufacturerId;
    private String itemUomName;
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
