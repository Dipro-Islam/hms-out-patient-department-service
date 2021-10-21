package com.egen.hsms.opd.dto;

import lombok.Data;
@Data
public class SGCItemTypeDTO {

    private Long itemId;
    private Double parItemTypeNo;
    private String itemTypeName;
    private Double slNo;
    private Double accountLedgerNo;
    private Double accountItemTypeNo;
    private Integer autoConInd;
    private String itemTypeUid;
    private Integer status;
    private String entrySession;
    private Long entryHospitalPk;
    private String auUpdateSession;
    private Long updateHospitalPkNo;
    private Long syncHospitalPkNo;
}
