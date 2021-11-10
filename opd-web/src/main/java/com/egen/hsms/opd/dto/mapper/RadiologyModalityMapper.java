package com.egen.hsms.opd.dto.mapper;

import com.egen.hsms.opd.dto.RadiologyModalityDto;
import com.egen.hsms.opd.entity.RadiologyModality;
import org.springframework.stereotype.Service;

@Service
public class RadiologyModalityMapper {

    public RadiologyModalityDto response(RadiologyModality radiologyModality) {

        RadiologyModalityDto dto = new RadiologyModalityDto();

        dto.setModalityName(radiologyModality.getModalityName());
        dto.setModalityUid(radiologyModality.getModalityUid());
        dto.setDescription(radiologyModality.getDescription());
        dto.setStatus(radiologyModality.getStatus());

        return dto;
    }

    public RadiologyModality request( RadiologyModalityDto dto) {

        RadiologyModality radiologyModality = new RadiologyModality();

        radiologyModality.setModalityName(dto.getModalityName());
        radiologyModality.setModalityUid(dto.getModalityUid());
        radiologyModality.setDescription(dto.getDescription());
        radiologyModality.setStatus(dto.getStatus());

        return radiologyModality;
    }
}
