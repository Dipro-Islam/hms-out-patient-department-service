package com.egen.hsms.common.mapper;

import com.egen.hsms.common.dto.PackDoseDto;
import com.egen.hsms.common.entity.PackDose;
import org.springframework.stereotype.Component;

@Component
public class PackDoseMapper {
    public PackDoseDto packDoseDto(PackDose packDose){
        PackDoseDto packDoseDto = new PackDoseDto();
        packDoseDto.setId(packDose.getId());
        packDoseDto.setDose(packDose.getDose() == null?"":packDose.getDose().getId().toString());
        packDoseDto.setDoseName(packDose.getDose() == null?"":packDose.getDose().getDoseName());
        packDoseDto.setPackTypeEntry(packDose.getDose() == null?"":packDose.getPackTypeEntry().getId().toString());
        packDoseDto.setPackTypeEntryName(packDose.getDose() == null?"":packDose.getPackTypeEntry().getPackTypeName());
        packDoseDto.setSerialNo(packDose.getSerialNo());
        packDoseDto.setStatus(packDose.getStatus());
        return packDoseDto;
    }

}
