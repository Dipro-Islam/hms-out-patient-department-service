package com.egen.hsms.opd.service;

import com.egen.hsms.opd.dto.RadiologyModalityDto;
import com.egen.hsms.opd.dto.mapper.RadiologyModalityMapper;
import com.egen.hsms.opd.entity.RadiologyModality;
import com.egen.hsms.opd.repository.RadiologyModalityRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import javax.transaction.Transactional;

import static com.egen.hsms.opd.util.StaticData.*;

@Service
@Slf4j
@Transactional
public class RadiologyModalityService {


    private final RadiologyModalityRepository modalityRepository;
    private final RadiologyModalityMapper radiologyModalityMapper;

    @Autowired
    public RadiologyModalityService(RadiologyModalityRepository modalityRepository,
                                    RadiologyModalityMapper radiologyModalityMapper) {
        this.modalityRepository = modalityRepository;
        this.radiologyModalityMapper = radiologyModalityMapper;
    }

    public void save(RadiologyModalityDto dto) {
        modalityRepository.save(radiologyModalityMapper.request(dto));
    }



    public void update(RadiologyModalityDto dto) {

        RadiologyModality radiologyModality = modalityRepository.findById(dto.getId()).orElseThrow(
                () -> new EntityNotFoundException(RADIOLOGY_MODALITY_NOT_FOUND)
        );

        radiologyModality.setModalityName(dto.getModalityName());
        radiologyModality.setModalityUid(dto.getModalityUid());
        radiologyModality.setDescription(dto.getDescription());
        radiologyModality.setStatus(dto.getStatus());

        modalityRepository.save(radiologyModality);
    }



    public void delete(Long id) {

        RadiologyModality radiologyModality = modalityRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException(RADIOLOGY_MODALITY_NOT_FOUND)
        );
        radiologyModality.setStatus(0);
        modalityRepository.save(radiologyModality);
    }



    public RadiologyModalityDto getById(Long id) {

        RadiologyModality radiologyModality = modalityRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException(RADIOLOGY_MODALITY_NOT_FOUND)
        );
        RadiologyModalityDto dto = new RadiologyModalityDto();

        dto.setId(radiologyModality.getId());
        dto.setModalityName(radiologyModality.getModalityName());
        dto.setModalityUid(radiologyModality.getModalityUid());
        dto.setDescription(radiologyModality.getDescription());
        dto.setStatus(radiologyModality.getStatus());

        return dto;
    }



    public Page<RadiologyModalityDto> getAll(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<RadiologyModality> radiologyModality = modalityRepository.findAll(pageable);

        return radiologyModality.map(radiologyModalityMapper::response);
    }


}
