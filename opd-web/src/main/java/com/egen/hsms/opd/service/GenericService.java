package com.egen.hsms.opd.service;

import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.GenericDTO;
import com.egen.hsms.opd.entity.Generic;
import com.egen.hsms.opd.repository.GenericRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class GenericService {
    private static final String GENERIC_NAME_IS_REQUIRED = "Generic name is required !";
    private final ApiResponseEntityFactory responseFactory;
    private final GenericRepository genericRepository;

    public Generic saveGeneric(GenericDTO genericDTO) throws Exception {
        Generic generic = null;
        if (!genericDTO.getId().equals("")) {
            generic = genericRepository.findById(Long.parseLong(genericDTO.getId())).get();
        } else {
            generic = new Generic();
        }
        if (genericDTO.getGenericName().trim().equals("")) {
            throw new Exception(GENERIC_NAME_IS_REQUIRED);
        }
        generic.setGenericName(genericDTO.getGenericName());
        generic.setGenericUid(genericDTO.getGenericName().substring(0, 3).toUpperCase());
        generic.setGenericDescription(genericDTO.getGenericDescription());
        generic.setContent(genericDTO.getContent());
        generic.setUsage(genericDTO.getUsage());
        generic.setPrecaution(genericDTO.getPrecaution());
        generic.setSideEffect(genericDTO.getSideEffect());
        generic.setOthers(genericDTO.getOthers());
        generic.setRedAllert(genericDTO.getRedAllert());
        generic.setRedAlertInd(genericDTO.getRedAlertInd().equals("") ? 0 : Integer.parseInt(genericDTO.getRedAlertInd()));
        generic.setRedAlertText(genericDTO.getRedAlertText());
        generic.setInstruction(genericDTO.getInstruction());
        generic.setContraIndication(genericDTO.getContraIndication());
        generic.setDescription(genericDTO.getDescription());
        generic.setComposition(genericDTO.getComposition());
        generic.setPharmacology(genericDTO.getPharmacology());
        generic.setDosesAdministration(genericDTO.getDosesAdministration());
        generic.setPregnancyLactation(genericDTO.getPregnancyLactation());
        generic.setDrugInteraction(genericDTO.getDrugInteraction());
        generic.setWarning(genericDTO.getWarning());
        generic.setColorCode(genericDTO.getColorCode());
        generic.setStatus(genericDTO.getStatus() ? 1 : 0);
        return genericRepository.save(generic);
    }

    public Page<Generic> getAllWithPagination(Integer page, Integer size) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by("id").descending());
        Page<Generic> genericPage = genericRepository.findAll(pageRequest);
        return genericPage;
    }

    public ResponseEntity<?> getAllWithoutPagination() {
        return responseFactory.getResponse(genericRepository.findAll());
    }
}
