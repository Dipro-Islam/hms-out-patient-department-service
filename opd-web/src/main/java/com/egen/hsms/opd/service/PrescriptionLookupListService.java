package com.egen.hsms.opd.service;

import com.egen.hsms.common.dto.LookupListDto;
import com.egen.hsms.common.entity.Department;
import com.egen.hsms.common.entity.QDepartment;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.opd.entity.PrescriptionLookup;
import com.egen.hsms.opd.entity.QPrescriptionLookupList;
import com.egen.hsms.opd.model.ApiConstants;
import com.egen.hsms.common.utill.common.ObjectUtils;
import com.egen.hsms.opd.dto.PrescriptionLookupListDto;
import com.egen.hsms.opd.entity.PrescriptionLookupList;
import com.egen.hsms.opd.repository.PrescriptionLookupListRepository;
import com.egen.hsms.opd.repository.PrescriptionLookupRepository;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import org.apache.commons.lang3.StringUtils;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class PrescriptionLookupListService {

    private final EntityManager entityManager;
    private final PrescriptionLookupRepository prescriptionLookupRepository;
    private final PrescriptionLookupListRepository prescriptionLookupListRepository;

    @Autowired
    public PrescriptionLookupListService(EntityManager entityManager,
                                         PrescriptionLookupRepository prescriptionLookupRepository,
                                         PrescriptionLookupListRepository prescriptionLookupListRepository) {
        this.entityManager = entityManager;
        this.prescriptionLookupRepository = prescriptionLookupRepository;
        this.prescriptionLookupListRepository = prescriptionLookupListRepository;
    }

    public void saveLookupList(PrescriptionLookupListDto prescriptionLookupListDto) {
        PrescriptionLookupList prescriptionLookupList = new ModelMapper().map(prescriptionLookupListDto, PrescriptionLookupList.class);
        PrescriptionLookup prescriptionLookup = validatePrescriptionLookup(prescriptionLookupListDto.getLookupId());
        prescriptionLookupList.setPrescriptionLookup(prescriptionLookup);
        prescriptionLookupList.setLookupListUid(UUID.randomUUID().toString());
        prescriptionLookupList.setStatus(ObjectUtils
                .requireNonNullElse(prescriptionLookupListDto.getStatus(), 1));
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
            //lookupUpdate.setLookupId(Objects.nonNull(lookupListDto.getLookupId()) ?
            //        lookupListDto.getLookupId() : null);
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


    public Page<PrescriptionLookupList> getActiveLookupList(String searchTerm, int page, int size) {

        final QPrescriptionLookupList prescriptionLookupList = QPrescriptionLookupList.prescriptionLookupList;
        BooleanBuilder whereCondition = new BooleanBuilder();

        if (!StringUtils.isEmpty(searchTerm)) {
            whereCondition.or(prescriptionLookupList.prescriptionLookup.lookupUid.containsIgnoreCase(searchTerm));
            whereCondition.or(prescriptionLookupList.prescriptionLookup.lookupName.containsIgnoreCase(searchTerm));
            whereCondition.or(prescriptionLookupList.lookupListName.containsIgnoreCase(searchTerm));
            whereCondition.or(prescriptionLookupList.lookupListUid.containsIgnoreCase(searchTerm));
        }

        Pageable pageable = PageRequest.of(page, size);
        final JPAQuery<PrescriptionLookupList> query = new JPAQuery<>(entityManager);
        query.from(prescriptionLookupList)
                .orderBy(prescriptionLookupList.prescriptionLookup.lookupName.asc(),
                        prescriptionLookupList.lookupListName.asc())
                .where(whereCondition)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        return new PageImpl<>(query.fetch(), pageable, query.fetchCount());
    }


    public List<PrescriptionLookupList> getLookupListByUid(String uid) {
        return prescriptionLookupListRepository.getListByUid(uid);
    }


    public List<PrescriptionLookupList> getLookupListByParentId(Long parentId) {
        return prescriptionLookupListRepository.findAllByLookupListParentIdAndStatus(parentId, 1);
    }

    public Map<String, Object> getLookupListByUidList(List<String> uidList) {

        Map<String, Object> lookupMap = new HashMap<>();

        if (uidList.contains(ApiConstants.ADVICE)) {
            lookupMap.put("adviceList", getLookupListByUid(ApiConstants.ADVICE));
        }

        if (uidList.contains(ApiConstants.ALERGY_ALERT)) {
            lookupMap.put("alergyAlertList", getLookupListByUid(ApiConstants.ALERGY_ALERT));
        }

        if (uidList.contains(ApiConstants.ALLERGY_CATEGORY)) {
            lookupMap.put("alertCategoryList", getLookupListByUid(ApiConstants.ALLERGY_CATEGORY));
        }

        if (uidList.contains(ApiConstants.ALLERGY_SEVERITY)) {
            lookupMap.put("allergySeverityList", getLookupListByUid(ApiConstants.ALLERGY_SEVERITY));
        }

        if (uidList.contains(ApiConstants.CHIEF_COMPLAINT)) {
            lookupMap.put("chiefComplaintList", getLookupListByUid(ApiConstants.CHIEF_COMPLAINT));
        }

        if (uidList.contains(ApiConstants.CHRONIC_DISEASE)) {
            lookupMap.put("chronicDiseaseList", getLookupListByUid(ApiConstants.CHRONIC_DISEASE));
        }

        if (uidList.contains(ApiConstants.CLINICAL_HISTORY)) {
            lookupMap.put("clinicalHistoryList", getLookupListByUid(ApiConstants.CLINICAL_HISTORY));
        }

        if (uidList.contains(ApiConstants.DISCHARGE_TYPE)) {
            lookupMap.put("dischargeTypeList", getLookupListByUid(ApiConstants.DISCHARGE_TYPE));
        }

        if (uidList.contains(ApiConstants.DISEASE)) {
            lookupMap.put("diseaseList", getLookupListByUid(ApiConstants.DISEASE));
        }

        if (uidList.contains(ApiConstants.DISPOSAL)) {
            lookupMap.put("disposalList", getLookupListByUid(ApiConstants.DISPOSAL));
        }

        if (uidList.contains(ApiConstants.DOSE)) {
            lookupMap.put("doseList", getLookupListByUid(ApiConstants.DOSE));
        }

        if (uidList.contains(ApiConstants.FAMILY_DISEASE)) {
            lookupMap.put("familyDiseaseList", getLookupListByUid(ApiConstants.FAMILY_DISEASE));
        }

        if (uidList.contains(ApiConstants.INSTRUCTION)) {
            lookupMap.put("instructionList", getLookupListByUid(ApiConstants.INSTRUCTION));
        }

        if (uidList.contains(ApiConstants.INVESTIGATION)) {
            lookupMap.put("investigationList", getLookupListByUid(ApiConstants.INVESTIGATION));
        }

        if (uidList.contains(ApiConstants.DIAGNOSIS)) {
            lookupMap.put("diagnosisList", getLookupListByUid(ApiConstants.DIAGNOSIS));
        }

        return lookupMap;
    }

    private PrescriptionLookup validatePrescriptionLookup(Long id) {
        return prescriptionLookupRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(String
                        .format("PrescriptionLookup not found with id [%s]", id)));
    }

    public ResponseEntity<?> findByLookupUid() {
        Map<String, List> dMap = new HashMap<>();
        PrescriptionLookup packType = prescriptionLookupRepository.findByLookupUid("pack-type");
        PrescriptionLookup mou = prescriptionLookupRepository.findByLookupUid("UOM-0001");
        PrescriptionLookup reportTemplate = prescriptionLookupRepository.findByLookupUid("ReportTemplate");
        PrescriptionLookup resultEntryPage = prescriptionLookupRepository.findByLookupUid("ResultEntryPage");

        List<PrescriptionLookupList> packTypeList = prescriptionLookupListRepository.findByPrescriptionLookup(packType);
        List<PrescriptionLookupList> mouList = prescriptionLookupListRepository.findByPrescriptionLookup(mou);
        List<PrescriptionLookupList> reportTemplateList = prescriptionLookupListRepository.findByPrescriptionLookup(reportTemplate);
        List<PrescriptionLookupList> resultEntryPageList = prescriptionLookupListRepository.findByPrescriptionLookup(resultEntryPage);

        dMap.put("packTypeList", packTypeList);
        dMap.put("mouList", mouList);
        dMap.put("reportTemplateList", reportTemplateList);
        dMap.put("resultEntryPageList", resultEntryPageList);
        return ResponseEntity.ok(dMap);
    }


}
