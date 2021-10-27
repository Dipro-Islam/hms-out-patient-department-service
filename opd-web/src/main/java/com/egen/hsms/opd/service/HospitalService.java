package com.egen.hsms.opd.service;

import com.egen.hsms.opd.dto.HospitalDTO;
import com.egen.hsms.opd.dto.mapper.HospitalRequestMapper;
import com.egen.hsms.opd.entity.Hospital;
import com.egen.hsms.opd.entity.HospitalDetails;
import com.egen.hsms.opd.repository.HospitalDetailsRepository;
import com.egen.hsms.opd.repository.HospitalRepository;

import lombok.experimental.Accessors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import javax.transaction.Transactional;
import javax.ws.rs.BadRequestException;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static com.egen.hsms.opd.util.StaticData.*;

@Service
@Transactional
public class HospitalService {

    private static final Logger logger = LoggerFactory.getLogger(HospitalService.class);

    private final HospitalRepository hospitalRepository;
    private final HospitalDetailsRepository hospitalDetailsRepository;
    private final HospitalRequestMapper hospitalMapper;

    @Autowired
    public HospitalService(HospitalRepository hospitalRepository,
                           HospitalDetailsRepository hospitalDetailsRepository,
                           HospitalRequestMapper hospitalMapper) {
        this.hospitalRepository = hospitalRepository;
        this.hospitalDetailsRepository = hospitalDetailsRepository;
        this.hospitalMapper = hospitalMapper;
    }




    public void saveHospitalInformation(HospitalDTO hospitalDTO) {

        if (Objects.isNull(hospitalDTO.getHospitalName()) || Objects.isNull(hospitalDTO.getHospitalUid())) {
            throw new BadRequestException(HOSPITAL_DATA_SAVE_ERROR_MESSAGE);
        }//this validation already should be on controller with @valid

        Hospital hospital = hospitalRepository.findByHospitalNameIgnoreCase(hospitalDTO.getHospitalName())
        									  .orElseThrow(() ->  new EntityNotFoundException("Duplicate Hospital Entered"));

        try {
            HospitalDetails hospitalDetails = new HospitalDetails(hospitalDTO.getHospitalSlogan(),
                    hospitalDTO.getAddressOne(), hospitalDTO.getAddressTwo(), hospitalDTO.getVillage(),
                    hospitalDTO.getThana(), hospitalDTO.getDistrict(), hospitalDTO.getDivision(),
                    hospitalDTO.getCountry(), hospitalDTO.getTelephoneOne(), hospitalDTO.getTelephoneTwo(),
                    hospitalDTO.getLogo(), hospitalDTO.getReportFooterOne(), hospitalDTO.getReportFooterTwo(),
                    hospitalDTO.getLogOnURL(), hospitalDTO.getMailAuthEmailPassword(), hospitalDTO.getMailAuthEmail(),
                    hospitalDTO.getMailSMTPHost(), hospitalDTO.getMailSMTPPort(), hospitalDTO.getPictureArchiveURL());
            /*use builder pattern @Accessors(chain = true) then onject.set properties 
            what will happened if hospital detail store but get exception on saving hospital
            so mapping should be hospital detail onetoOne hospital for loozly couple
            */
            HospitalDetails hospitalDetailsFromDb = hospitalDetailsRepository.save(hospitalDetails);
            Hospital newHospital = new Hospital(hospitalDTO.getHospitalUid(), hospitalDTO.getHospitalName(),
                    hospitalDTO.getHospitalAlias(), hospitalDTO.getEmail(), hospitalDTO.getWebsite(),
                    hospitalDTO.getSerialNo(), hospitalDTO.getHospitalInd(), hospitalDetailsFromDb);


            hospitalRepository.save(newHospital);
        }catch(RuntimeException re){
            throw new RuntimeException("");
        }

    }


    public List<HospitalDTO> getAllHospital() {

        List<Hospital> hospitalList = hospitalRepository.findAll();
        return hospitalList.stream().map(hospitalMapper::hospitalDataResponse)
                .collect(Collectors.toList());

    }




    public HospitalDTO getHospitalById(Long id) {

        Hospital hospital = hospitalRepository.findById(id).orElseThrow(
                () ->  new EntityNotFoundException("Hospital with this Id is not found"));

        if (hospital == null) {//this is redundant
            throw new EntityNotFoundException(ENTITY_NOT_FOUND);
        }
        return hospitalMapper.hospitalDataResponse(hospital);
    }




    public void updateHospitalById(Long id, HospitalDTO dto) {

        Hospital hospital = hospitalRepository.findById(id).get();//plz orElseThrow
        if (hospital == null) {
            throw new BadRequestException(ENTITY_NOT_FOUND);
        }

        hospital.setHospitalName(dto.getHospitalName());
        hospital.setHospitalAlias(dto.getHospitalAlias());
        hospitalRepository.save(hospital);

    }




    public void deleteHospitalById(Long id) {

        Hospital hospital = hospitalRepository.findById(id).get();//plz orElseThrow
        if (hospital == null) {
            throw new EntityNotFoundException(ENTITY_NOT_FOUND);
        }
        hospitalRepository.delete(hospital);
    }


}
