package com.egen.hsms.opd.service;

import com.egen.hsms.opd.dto.SGCItemTypeDTO;
import com.egen.hsms.opd.dto.mapper.SGCItemTypeMapper;
import com.egen.hsms.opd.entity.SGCItemType;
import com.egen.hsms.opd.repository.SGCItemTypeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import javax.transaction.Transactional;

@Service
@Transactional
public class SGCItemTypeService {

    Logger logger = LoggerFactory.getLogger(SGCItemTypeService.class);

    private final SGCItemTypeRepository itemTypeRepository;
    private final SGCItemTypeMapper itemTypeMapper;

    @Autowired
    public SGCItemTypeService(SGCItemTypeRepository itemTypeRepository,
                              SGCItemTypeMapper itemTypeMapper) {
        this.itemTypeRepository = itemTypeRepository;
        this.itemTypeMapper = itemTypeMapper;
    }


    public void saveSGCItemType(SGCItemTypeDTO itemTypeDTO) {

        itemTypeRepository.save(itemTypeMapper.map(itemTypeDTO));
    }


    public void updateItemType(SGCItemTypeDTO itemTypeDTO) {

        SGCItemType itemType = itemTypeRepository.findById(itemTypeDTO.getItemId())
                .orElseThrow(() -> new EntityNotFoundException("ItemType with this id is not found"));
        logger.info("itemType: {}" + itemType);

        itemType.setParItemTypeNo(itemTypeDTO.getParItemTypeNo());
        itemType.setItemTypeName(itemTypeDTO.getItemTypeName());
        itemType.setSlNo(itemTypeDTO.getSlNo());
        itemType.setAccountLedgerNo(itemTypeDTO.getAccountLedgerNo());
        itemType.setAutoConInd(itemTypeDTO.getAutoConInd());
        itemType.setItemTypeUid(itemTypeDTO.getItemTypeUid());
        itemType.setStatus(itemTypeDTO.getStatus());

        itemTypeRepository.save(itemType);
    }

    public void deleteSGCItemType(Long id) {

        SGCItemType itemType = itemTypeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("ItemType with this id is not found"));

            itemType.setStatus(0);

        itemTypeRepository.save(itemType);
    }

    public SGCItemTypeDTO getById(Long id) {

        SGCItemType itemType = itemTypeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("ItemType with this id is not found"));
        return itemTypeMapper.response(itemType);
    }


    public Page<SGCItemTypeDTO> getAll(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<SGCItemType> itemTypes = itemTypeRepository.findAll(pageable);
        //Page<SGCItemType> itemTypes = itemTypeRepository.findAllByStatusTrue(pageable);
        return itemTypes.map(itemTypeMapper::response);
    }
}
