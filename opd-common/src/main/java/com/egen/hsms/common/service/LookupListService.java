package com.egen.hsms.common.service;

import com.egen.hsms.common.dto.LookupListDto;
import com.egen.hsms.common.entity.LookupList;
import com.egen.hsms.common.entity.LookupSetupView;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.ApiConstants;
import com.egen.hsms.common.repository.LookupListRepository;
import com.egen.hsms.common.repository.LookupRepository;
import com.egen.hsms.common.repository.LookupSetupViewRepository;
import com.egen.hsms.common.utill.common.ObjectUtils;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class LookupListService {

    private final LookupRepository lookupRepository;
    private final LookupListRepository lookupListRepository;
    private final LookupSetupViewRepository lookupSetupViewRepository;

    @Autowired
    public LookupListService(LookupRepository lookupRepository,
                             LookupListRepository lookupListRepository,
                             LookupSetupViewRepository lookupSetupViewRepository) {
        this.lookupRepository = lookupRepository;
        this.lookupListRepository = lookupListRepository;
        this.lookupSetupViewRepository = lookupSetupViewRepository;
    }

    public void saveLookupList(LookupListDto lookupListDto) {
        LookupList lookupList = new ModelMapper().map(lookupListDto, LookupList.class);
        lookupRepository.findById(lookupList.getLookupId())
                .orElseThrow(() -> new IllegalArgumentException(String
                        .format("Lookup not found with id [%s]", lookupList.getLookupId())));

        lookupList.setLookupListUid(UUID.randomUUID().toString());
        lookupList.setStatus(ObjectUtils
                .requireNonNullElse(lookupListDto.getStatus(),1));
        lookupListRepository.save(lookupList);
    }


    public LookupListDto getLookupListById(Long id) {
        Optional<LookupList> lookupListOptional = lookupListRepository.findById(id);

        if (!lookupListOptional.isPresent()) {
            throw new NotFoundException(String.format("LookupList not found with id [%s]", id));
        }

        return lookupListOptional
                .map(lookupList -> new ModelMapper().map(lookupList, LookupListDto.class))
                .orElse(new LookupListDto());
    }

    public void updateLookupList(Long id, LookupListDto lookupListDto) {

        Optional<LookupList> lookupListOptional = lookupListRepository.findById(id);

        if (!lookupListOptional.isPresent()) {
            throw new NotFoundException(String.format("LookupList not found with id [%s]", id));
        }

        lookupListOptional.ifPresent(lookupUpdate -> {
            lookupUpdate.setLookupListName(Objects.nonNull(lookupListDto.getLookupListName()) ?
                    lookupListDto.getLookupListName() : null);
            lookupUpdate.setLookupListDesc(Objects.nonNull(lookupListDto.getLookupListDesc()) ?
                    lookupListDto.getLookupListDesc() : null);
            lookupUpdate.setLookupId(Objects.nonNull(lookupListDto.getLookupId()) ?
                    lookupListDto.getLookupId() : null);
            lookupUpdate.setLookupListParentId(Objects.nonNull(lookupListDto.getLookupListParentId()) ?
                    lookupListDto.getLookupListParentId() : null);
            lookupUpdate.setSerialNo(Objects.nonNull(lookupListDto.getSerialNo()) ?
                    lookupListDto.getSerialNo() : null);
            lookupUpdate.setDefaultInd(Objects.nonNull(lookupListDto.getDefaultInd()) ?
                    lookupListDto.getDefaultInd() : null);
            lookupUpdate.setStatus(ObjectUtils
                    .requireNonNullElse(lookupListDto.getStatus(), 1));
            lookupListRepository.save(lookupUpdate);
        });
    }


    public void deleteLookupList(Long id) {
        Optional<LookupList> lookupOptional = lookupListRepository.findById(id);
        if (!lookupOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Lookup List not found with id %s", id));
        }
        lookupListRepository.deleteById(id);
    }


    public void changeLookupListStatus(Long id) {
        Optional<LookupList> lookupOptional = lookupListRepository.findById(id);
        if (!lookupOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Lookup List not found with id %s", id));
        }
        lookupOptional.ifPresent(lookupList -> {
            lookupList.setStatus(0);
            lookupListRepository.save(lookupList);
        });
    }

    public List<LookupList> getLookupList() {
        return lookupListRepository.findAll();
    }


    public List<LookupListDto> getAllActiveLookupList() {
        return lookupListRepository.findAllByStatus(1).stream()
                .map(lookupList -> new ModelMapper().map(lookupList, LookupListDto.class))
                .collect(Collectors.toList());
    }


    public Page<LookupSetupView> getActiveLookupList(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by("lookupName", "lookupListName"));
        return lookupSetupViewRepository.findAll(pageRequest);
    }


    public List<LookupList> getLookupListByUid(String uid) {
        return lookupListRepository.getListByUid(uid);
    }


    public List<LookupList> getLookupListByParentId(Long parentId) {
        return lookupListRepository.findAllByLookupListParentIdAndStatus(parentId, 1);
    }

    public Map<String, Object> getLookupListByUidList(List<String> uidList) {

        Map<String, Object> lookupMap = new HashMap<>();

        if (uidList.contains(ApiConstants.GENDER)) {
            lookupMap.put("genderList", getLookupListByUid(ApiConstants.GENDER));
        }

        if (uidList.contains(ApiConstants.BLOOD_GROUP)) {
            lookupMap.put("bloodGroupList", getLookupListByUid(ApiConstants.BLOOD_GROUP));
        }

        if (uidList.contains(ApiConstants.MARITAL_STATUS)) {
            lookupMap.put("maritalStatusList", getLookupListByUid(ApiConstants.MARITAL_STATUS));
        }

        if (uidList.contains(ApiConstants.REG_TYPE)) {
            lookupMap.put("regTypeList", getLookupListByUid(ApiConstants.REG_TYPE));
        }

        if (uidList.contains(ApiConstants.DISTRICT)) {
            lookupMap.put("districtList", getLookupListByUid(ApiConstants.DISTRICT));
        }
        
        if (uidList.contains(ApiConstants.NATIONALITY)) {
            lookupMap.put("nationalityList", getLookupListByUid(ApiConstants.NATIONALITY));
        }

        if (uidList.contains(ApiConstants.RELIGION)) {
            lookupMap.put("religionList", getLookupListByUid(ApiConstants.RELIGION));
        }

        if (uidList.contains(ApiConstants.OCCUPATION)) {
            lookupMap.put("occupationList", getLookupListByUid(ApiConstants.OCCUPATION));
        }

        if (uidList.contains(ApiConstants.RELATIONSHIP)) {
            lookupMap.put("relationshipList", getLookupListByUid(ApiConstants.RELATIONSHIP));
        }

        if (uidList.contains(ApiConstants.DIVISION)) {
            lookupMap.put("divisionList", getLookupListByUid(ApiConstants.DIVISION));
        }

        if (uidList.contains(ApiConstants.FLOOR)) {
            lookupMap.put("floorList", getLookupListByUid(ApiConstants.FLOOR));
        }

        if (uidList.contains(ApiConstants.SALUTATION)) {
            lookupMap.put("salutationList", getLookupListByUid(ApiConstants.SALUTATION));
        }
        
        if (uidList.contains(ApiConstants.JOB_TYPE)) {
            lookupMap.put("jobTypeList", getLookupListByUid(ApiConstants.JOB_TYPE));
        }

        if (uidList.contains(ApiConstants.JOB_TITLE)) {
            lookupMap.put("jobTitleList", getLookupListByUid(ApiConstants.JOB_TITLE));
        }

        if (uidList.contains(ApiConstants.EMPLOYEE_TYPE)) {
            lookupMap.put("employeeTypeList", getLookupListByUid(ApiConstants.EMPLOYEE_TYPE));
        }

        if (uidList.contains(ApiConstants.HR_TYPE)) {
            lookupMap.put("hrTypeList", getLookupListByUid(ApiConstants.HR_TYPE));
        }

        if (uidList.contains(ApiConstants.CHIEF_COMPLAINT)) {
            lookupMap.put("chiefComplaintList", getLookupListByUid(ApiConstants.CHIEF_COMPLAINT));
        }

        if (uidList.contains(ApiConstants.ADVICE)) {
            lookupMap.put("adviceList", getLookupListByUid(ApiConstants.ADVICE));
        }


        return lookupMap;
    }
}
