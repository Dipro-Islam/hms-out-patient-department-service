package com.egen.hsms.opd.service;

import com.egen.hsms.opd.dto.MedicineItemDto;
import com.egen.hsms.opd.entity.PathologyItem;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;

@Slf4j
@Transactional
@Service
public class MedicineItemService {


    public PathologyItem saveMedicineItem(MedicineItemDto medicineItemDto) {
        return null;
    }
}
