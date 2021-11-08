package com.egen.hsms.opd.service;

import com.egen.hsms.common.entity.Department;
import com.egen.hsms.opd.dto.RadiologyTestItemEntryDTO;
import com.egen.hsms.opd.entity.*;
import com.egen.hsms.opd.repository.SGCItemTypeRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@Slf4j
public class RadiologyTestItemEntryService {



    private final SGCItemTypeRepository sgcItemTypeRepository;

    @Autowired
    public RadiologyTestItemEntryService(SGCItemTypeRepository sgcItemTypeRepository) {
        this.sgcItemTypeRepository = sgcItemTypeRepository;
    }

    public ResponseEntity<?> saveAndUpdate(RadiologyTestItemEntryDTO radiologyDTO) {

        PathologyItem pathologyItem = new PathologyItem();
        Department department = null;

        SGCItemType sgcItemType = sgcItemTypeRepository.findByItemTypeUid("RAD");

        return null;
    }
}
