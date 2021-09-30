package com.egen.hsms.opd.service;

import com.egen.hsms.common.dto.LookupListDto;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.ApiConstants;
import com.egen.hsms.common.utill.common.ObjectUtils;
import com.egen.hsms.opd.dto.PrescriptionLookupListDto;
import com.egen.hsms.opd.entity.PrescriptionLookupList;
import com.egen.hsms.opd.repository.PrescriptionLookupListRepository;
import com.egen.hsms.opd.repository.PrescriptionLookupRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class PrescriptionLookupListService {

    private final PrescriptionLookupRepository prescriptionLookupRepository;
    private final PrescriptionLookupListRepository prescriptionLookupListRepository;

    @Autowired
    public PrescriptionLookupListService(PrescriptionLookupRepository prescriptionLookupRepository,
                                         PrescriptionLookupListRepository prescriptionLookupListRepository) {
        this.prescriptionLookupRepository = prescriptionLookupRepository;
        this.prescriptionLookupListRepository = prescriptionLookupListRepository;
    }

    public void saveLookupList(PrescriptionLookupListDto prescriptionLookupListDto) {
        PrescriptionLookupList prescriptionLookupList = new ModelMapper().map(prescriptionLookupListDto, PrescriptionLookupList.class);
        prescriptionLookupRepository.findById(prescriptionLookupList.getLookupId())
                .orElseThrow(() -> new IllegalArgumentException(String
                        .format("Prescription Lookup not found with id [%s]", prescriptionLookupList.getLookupId())));

        prescriptionLookupList.setLookupListUid(UUID.randomUUID().toString());
        prescriptionLookupList.setStatus(ObjectUtils
                .requireNonNullElse(prescriptionLookupListDto.getStatus(),1));
        prescriptionLookupListRepository.save(prescriptionLookupList);
    }


    public PrescriptionLookupListDto getLookupListById(Long id) {
        Optional<PrescriptionLookupList> lookupListOptional = prescriptionLookupListRepository.findById(id);

        if (!lookupListOptional.isPresent()) {
            throw new NotFoundException(String.format("Prescription LookupList not found with id [%s]", id));
        }

        return lookupListOptional
                .map(lookupList -> new ModelMapper().map(lookupList, PrescriptionLookupListDto.class))
                .orElse(new PrescriptionLookupListDto());
    }

    public void updateLookupList(Long id, LookupListDto lookupListDto) {

        Optional<PrescriptionLookupList> lookupListOptional = prescriptionLookupListRepository.findById(id);

        if (!lookupListOptional.isPresent()) {
            throw new NotFoundException(String.format("Prescription LookupList not found with id [%s]", id));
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
            prescriptionLookupListRepository.save(lookupUpdate);
        });
    }


    public void deleteLookupList(Long id) {
        Optional<PrescriptionLookupList> lookupOptional = prescriptionLookupListRepository.findById(id);
        if (!lookupOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Prescription Lookup List not found with id %s", id));
        }
        prescriptionLookupListRepository.deleteById(id);
    }


    public void changeLookupListStatus(Long id) {
        Optional<PrescriptionLookupList> lookupOptional = prescriptionLookupListRepository.findById(id);
        if (!lookupOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Prescription Lookup List not found with id %s", id));
        }
        lookupOptional.ifPresent(lookupList -> {
            lookupList.setStatus(0);
            prescriptionLookupListRepository.save(lookupList);
        });
    }

    public List<PrescriptionLookupList> getLookupList() {
        return prescriptionLookupListRepository.findAll();
    }


    public List<PrescriptionLookupListDto> getAllActiveLookupList() {
        return prescriptionLookupListRepository.findAllByStatus(1).stream()
                .map(prescriptionLookupList -> new ModelMapper().map(prescriptionLookupList, PrescriptionLookupListDto.class))
                .collect(Collectors.toList());
    }


    public Page<PrescriptionLookupList> getActiveLookupList(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by("lookupListName"));
        return prescriptionLookupListRepository.findAll(pageRequest);
    }


    public List<PrescriptionLookupList> getLookupListByUid(String uid) {
        return prescriptionLookupListRepository.getListByUid(uid);
    }


    public List<PrescriptionLookupList> getLookupListByParentId(Long parentId) {
        return prescriptionLookupListRepository.findAllByLookupListParentIdAndStatus(parentId, 1);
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


        return lookupMap;
    }
}
