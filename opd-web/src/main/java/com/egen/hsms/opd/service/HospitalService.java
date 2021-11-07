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
        }//this validation already should be on controller with @va
        // lid

        Hospital dupHospital = hospitalRepository.findByHospitalNameIgnoreCase(hospitalDTO.getHospitalName())
        									  .orElseThrow(() ->  new EntityNotFoundException("Duplicate Hospital Entered"));
        Hospital hospital = new Hospital();
        hospital.setHospitalUid(hospitalDTO.getHospitalUid());
        hospital.setHospitalName(hospitalDTO.getHospitalName());
        hospital.setHospitalAlias(hospitalDTO.getHospitalAlias());
        hospital.setEmail(hospitalDTO.getEmail());
        hospital.setWebsite(hospitalDTO.getWebsite());
        hospital.setSerialNo(hospitalDTO.getSerialNo());
        hospital.setHospitalInd(hospitalDTO.getHospitalInd());
        hospital.setStatus(hospitalDTO.getStatus());
        hospitalRepository.save(hospital);

        // Hospital destals

        HospitalDetails hospitalDetails = new HospitalDetails();
        hospitalDetails.setHospitalSlogan(hospitalDTO.getHospitalSlogan());
        hospitalDetails.setAddressOne(hospitalDTO.getAddressOne());
        hospitalDetails.setAddressTwo(hospitalDTO.getAddressTwo());
        hospitalDetails.setVillage(hospitalDTO.getVillage());
        hospitalDetails.setThana(hospitalDTO.getThana());
        hospitalDetails.setDistrict(hospitalDTO.getDistrict());
        hospitalDetails.setDivision(hospitalDTO.getDivision());
        hospitalDetails.setCountry(hospitalDTO.getCountry());
        hospitalDetails.setTelephoneOne(hospitalDTO.getTelephoneOne());
        hospitalDetails.setTelephoneTwo(hospitalDTO.getTelephoneTwo());
        hospitalDetails.setLogo(hospitalDTO.getLogo());
        hospitalDetails.setReportFooterOne(hospitalDTO.getReportFooterOne());
        hospitalDetails.setReportFooterTwo(hospitalDTO.getReportFooterTwo());
        hospitalDetails.setLogOnURL(hospitalDTO.getLogOnURL());
        hospitalDetails.setMailAuthEmailPassword(hospitalDTO.getMailAuthEmailPassword());
        hospitalDetails.setMailAuthEmail(hospitalDTO.getMailAuthEmail());
        hospitalDetails.setMailSMTPHost(hospitalDTO.getMailSMTPHost());
        hospitalDetails.setMailSMTPPort(hospitalDTO.getMailSMTPPort());
        hospitalDetails.setPictureArchiveURL(hospitalDTO.getPictureArchiveURL());
        hospitalDetails.setHospital(hospital);
        hospitalDetails.setStatus(hospitalDTO.getStatus());
        hospitalDetailsRepository.save(hospitalDetails);

    }


    public List<HospitalDTO> getAllHospital() {

        List<Hospital> hospitalList = hospitalRepository.findAll();
        return hospitalList.stream().map(hospitalMapper::hospitalDataResponse)
                .collect(Collectors.toList());

    }




    public HospitalDTO getHospitalById(Long id) {

        Hospital hospital = hospitalRepository.findById(id).orElseThrow(
                () ->  new EntityNotFoundException("Hospital with this Id is not found"));

        if (hospital == null) {
            throw new EntityNotFoundException(ENTITY_NOT_FOUND);
        }
        return hospitalMapper.hospitalDataResponse(hospital);
    }




    public void updateHospitalById(Long id, HospitalDTO hospitalDTO) {

        Hospital hospital = hospitalRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException(ENTITY_NOT_FOUND)
        );

        if (hospital == null) {
            throw new BadRequestException(ENTITY_NOT_FOUND);
        }

        hospital.setHospitalName(hospitalDTO.getHospitalName());
        hospital.setHospitalAlias(hospitalDTO.getHospitalAlias());
        hospital.setHospitalAlias(hospitalDTO.getHospitalAlias());
        hospital.setEmail(hospitalDTO.getEmail());
        hospital.setWebsite(hospitalDTO.getWebsite());
        hospital.setSerialNo(hospitalDTO.getSerialNo());
        hospital.setHospitalInd(hospitalDTO.getHospitalInd());
        hospital.setStatus(hospitalDTO.getStatus());

        hospitalRepository.save(hospital);

        HospitalDetails hospitalDetails = hospitalDetailsRepository.findHospitalDetailsByHospitalId(hospital.getId());

        hospitalDetails.setHospitalSlogan(hospitalDTO.getHospitalSlogan());
        hospitalDetails.setAddressOne(hospitalDTO.getAddressOne());
        hospitalDetails.setAddressTwo(hospitalDTO.getAddressTwo());
        hospitalDetails.setVillage(hospitalDTO.getVillage());
        hospitalDetails.setThana(hospitalDTO.getThana());
        hospitalDetails.setDistrict(hospitalDTO.getDistrict());
        hospitalDetails.setDivision(hospitalDTO.getDivision());
        hospitalDetails.setCountry(hospitalDTO.getCountry());
        hospitalDetails.setTelephoneOne(hospitalDTO.getTelephoneOne());
        hospitalDetails.setTelephoneTwo(hospitalDTO.getTelephoneTwo());
        hospitalDetails.setLogo(hospitalDTO.getLogo());
        hospitalDetails.setReportFooterOne(hospitalDTO.getReportFooterOne());
        hospitalDetails.setReportFooterTwo(hospitalDTO.getReportFooterTwo());
        hospitalDetails.setLogOnURL(hospitalDTO.getLogOnURL());
        hospitalDetails.setMailAuthEmailPassword(hospitalDTO.getMailAuthEmailPassword());
        hospitalDetails.setMailAuthEmail(hospitalDTO.getMailAuthEmail());
        hospitalDetails.setMailSMTPHost(hospitalDTO.getMailSMTPHost());
        hospitalDetails.setMailSMTPPort(hospitalDTO.getMailSMTPPort());
        hospitalDetails.setPictureArchiveURL(hospitalDTO.getPictureArchiveURL());
        hospitalDetails.setStatus(hospitalDTO.getStatus());

        hospitalDetailsRepository.save(hospitalDetails);
    }




    public void deleteHospitalById(Long id) {

        Hospital hospital = hospitalRepository.findById(id).get();//plz orElseThrow
        if (hospital == null) {
            throw new EntityNotFoundException(ENTITY_NOT_FOUND);
        }
        hospital.setStatus(0);
        HospitalDetails hospitalDetails = hospitalDetailsRepository.findHospitalDetailsByHospitalId(hospital.getId());
        hospitalDetails.setStatus(0);
        hospitalRepository.delete(hospital);
        hospitalDetailsRepository.save(hospitalDetails);

    }


}
