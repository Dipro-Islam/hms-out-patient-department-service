package com.egen.hsms.opd.dto.mapper;

import com.egen.hsms.opd.dto.HospitalDTO;
import com.egen.hsms.opd.entity.Hospital;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;


@Service
public class HospitalRequestMapper {


 public HospitalDTO hospitalDataResponse( Hospital hospital) {

     HospitalDTO dto = new ModelMapper().map(hospital, HospitalDTO.class);

     return dto;
    }


}
