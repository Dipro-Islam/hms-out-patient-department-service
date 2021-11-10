package com.egen.hsms.opd.dto.mapper;

import com.egen.hsms.opd.dto.SampleDTO;
import com.egen.hsms.opd.entity.DMPSample;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
public class DMPSampleMapper {

    public SampleDTO response(DMPSample sample) {

        SampleDTO dto = new SampleDTO();
        dto.setSampleId(sample.getId());
        dto.setSampleUid(sample.getSampleUid());
        dto.setSampleName(sample.getSampleName());
        dto.setStatus(sample.getStatus());
        return dto;
    }
}
