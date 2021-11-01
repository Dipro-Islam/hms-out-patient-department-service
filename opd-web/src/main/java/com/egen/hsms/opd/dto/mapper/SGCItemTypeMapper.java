package com.egen.hsms.opd.dto.mapper;

import com.egen.hsms.opd.dto.SGCItemTypeDTO;
import com.egen.hsms.opd.entity.SGCItemType;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class SGCItemTypeMapper {

    public SGCItemTypeDTO response(SGCItemType itemType) {

        SGCItemTypeDTO dto = new SGCItemTypeDTO();
        dto.setParItemTypeNo(itemType.getParItemTypeNo());
        dto.setItemTypeName(itemType.getItemTypeName());
        dto.setSlNo(itemType.getSlNo());
        dto.setAccountLedgerNo(itemType.getAccountLedgerNo());
        dto.setAutoConInd(itemType.getAutoConInd());
        dto.setItemTypeUid(itemType.getItemTypeUid());
//        dto.setEntrySession(itemType.getEntrySession());
//        dto.setEntryHospitalPk(itemType.getEntryHospitalPk());
//        dto.setAuUpdateSession(itemType.getAuUpdateSession());
//        dto.setUpdateHospitalPkNo(itemType.getUpdateHospitalPkNo());
//        dto.setSyncHospitalPkNo(itemType.getSyncHospitalPkNo());

        return dto;

    }

    public SGCItemType map( SGCItemTypeDTO dto) {

        SGCItemType itemType = new SGCItemType();

        itemType.setParItemTypeNo(dto.getParItemTypeNo());
        itemType.setItemTypeName(dto.getItemTypeName());
        itemType.setSlNo(dto.getSlNo());
        itemType.setAccountLedgerNo(dto.getAccountLedgerNo());
        itemType.setAutoConInd(dto.getAutoConInd());
        itemType.setItemTypeUid(dto.getItemTypeUid());
        itemType.setParItemTypeNo(dto.getParItemTypeNo());
        itemType.setAccountItemTypeNo(dto.getAccountItemTypeNo());
        // need to add status
//        itemType.setEntrySession(dto.getEntrySession());
//        itemType.setEntryHospitalPk(dto.getEntryHospitalPk());
//        itemType.setAuUpdateSession(dto.getAuUpdateSession());
//        itemType.setUpdateHospitalPkNo(dto.getUpdateHospitalPkNo());
//        itemType.setSyncHospitalPkNo(dto.getSyncHospitalPkNo());
//        itemType.setSyncAt(new Date());

        return itemType;

    }


}
