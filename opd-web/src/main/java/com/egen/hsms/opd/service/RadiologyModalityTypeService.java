package com.egen.hsms.opd.service;

import com.egen.hsms.opd.dto.RadiologyModalityTypeDto;
import com.egen.hsms.opd.dto.RadiologyModalityTypeResponseDto;
import com.egen.hsms.opd.entity.PathologyItem;
import com.egen.hsms.opd.entity.RadiologyModality;
import com.egen.hsms.opd.entity.RadiologyModalityType;
import com.egen.hsms.opd.repository.PathologyItemRepository;
import com.egen.hsms.opd.repository.RadiologyModalityRepository;
import com.egen.hsms.opd.repository.RadiologyModalityTypeRepository;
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

public class RadiologyModalityTypeService {

    private final RadiologyModalityTypeRepository modalityTypeRepository;
    private final PathologyItemRepository pathologyItemRepository;
    private final RadiologyModalityRepository radiologyModalityRepository;

    @Autowired
    public RadiologyModalityTypeService(RadiologyModalityTypeRepository modalityTypeRepository,
                                        PathologyItemRepository pathologyItemRepository,
                                        RadiologyModalityRepository radiologyModalityRepository) {
        this.modalityTypeRepository = modalityTypeRepository;
        this.pathologyItemRepository = pathologyItemRepository;
        this.radiologyModalityRepository = radiologyModalityRepository;
    }

    public void save(RadiologyModalityTypeDto modalityTypeDto) {

        RadiologyModalityType radiologyModalityType = new RadiologyModalityType();

        PathologyItem pathologyItem = pathologyItemRepository.findById(modalityTypeDto.getItemId()).orElseThrow(
                () -> new EntityNotFoundException(SERVICE_ITEM_NOT_FOUND)
        );
        pathologyItem.setItemName(modalityTypeDto.getItemName());
        pathologyItemRepository.save(pathologyItem);

        RadiologyModality radiologyModality = radiologyModalityRepository.findById(modalityTypeDto.getModalityId())
                .orElseThrow(
                        () -> new EntityNotFoundException(RADIOLOGY_MODALITY_NOT_FOUND)
                );
        radiologyModality.setModalityName(modalityTypeDto.getModalityName());
        radiologyModalityRepository.save(radiologyModality);

        radiologyModalityType.setPathologyItem(pathologyItem);
        radiologyModalityType.setRadiologyModality(radiologyModality);
        radiologyModalityType.setStatus(modalityTypeDto.getStatus());

        modalityTypeRepository.save(radiologyModalityType);

    }

    public void update(RadiologyModalityTypeDto modalityTypeDto) {

        RadiologyModalityType radiologyModalityType = modalityTypeRepository.findById(modalityTypeDto.getId())
                .orElseThrow(
                        () -> new EntityNotFoundException(RADIOLOGY_MODALITY_NOT_FOUND)
                );

        PathologyItem pathologyItem = pathologyItemRepository.findById(modalityTypeDto.getItemId()).orElseThrow(
                () -> new EntityNotFoundException(SERVICE_ITEM_NOT_FOUND)
        );

        pathologyItem.setItemName(modalityTypeDto.getItemName());
        pathologyItemRepository.save(pathologyItem);

        RadiologyModality radiologyModality = radiologyModalityRepository.findById(modalityTypeDto.getModalityId())
                .orElseThrow(
                        () -> new EntityNotFoundException(RADIOLOGY_MODALITY_NOT_FOUND)
                );
        radiologyModality.setModalityName(modalityTypeDto.getModalityName());
        radiologyModalityRepository.save(radiologyModality);

        radiologyModalityType.setPathologyItem(pathologyItem);
        radiologyModalityType.setRadiologyModality(radiologyModality);
        radiologyModalityType.setStatus(modalityTypeDto.getStatus());

        modalityTypeRepository.save(radiologyModalityType);

    }

    public void delete(Long id) {

        RadiologyModalityType radiologyModalityType = modalityTypeRepository.findById(id)
                .orElseThrow(
                        () -> new EntityNotFoundException(RADIOLOGY_MODALITY_NOT_FOUND)
                );

        radiologyModalityType.setStatus(0);
        modalityTypeRepository.save(radiologyModalityType);

    }


    public RadiologyModalityTypeResponseDto getById(Long id) {
        return modalityTypeRepository.findRadiologyModalityTypeById(id);
    }



    public Page<RadiologyModalityTypeResponseDto> getAll(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<RadiologyModalityTypeResponseDto> allRadiologyModalityType = modalityTypeRepository
                .findAllRadiologyModalityType(pageable);
        return allRadiologyModalityType;
    }


}
