package com.egen.hsms.opd.dto.mapper;

import com.egen.hsms.opd.dto.WardDTO;
import com.egen.hsms.opd.entity.Ward;
import org.springframework.stereotype.Service;

@Service
public class WardMapper {

    public WardDTO response(Ward ward) {
        WardDTO dto = new WardDTO();

        dto.setWardUid(ward.getWardUid());
        dto.setWardName(ward.getWardName());
        dto.setGenderInd(ward.getGenderInd());
        dto.setWardTypeLookupPkNo(ward.getWardTypeLookupPkNo());
        dto.setCategoryLookupPkNo(ward.getCategoryLookupPkNo());
        dto.setCcuInd(ward.getCcuInd());
        dto.setIcuInd(ward.getIcuInd());
        dto.setNicuInd(ward.getNicuInd());
        dto.setHduInd(ward.getHduInd());
        dto.setEmrInd(ward.getEmrInd());
        dto.setVipInd(ward.getVipInd());
        dto.setGender(ward.getGender());
//        dto.setRoomName();
        return dto;
    }

    public WardDTO searchWardName(Ward ward) {

        WardDTO dto = new WardDTO();

        dto.setId(ward.getId());
        dto.setWardUid(ward.getWardUid());
        dto.setWardName(ward.getWardName());
        dto.setCcuInd(ward.getCcuInd());
        dto.setIcuInd(ward.getIcuInd());
        dto.setNicuInd(ward.getNicuInd());
        dto.setHduInd(ward.getHduInd());
        dto.setEmrInd(ward.getEmrInd());
        dto.setVipInd(ward.getVipInd());
        dto.setGender(ward.getGender());
        return dto;
    }
}
