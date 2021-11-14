package com.egen.hsms.opd.controller;

import com.egen.hsms.annotation.ApiSetupController;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.DrugDiseaseInteractionDto;
import com.egen.hsms.opd.dto.SGCItemTypeDTO;
import com.egen.hsms.opd.service.DrugDiseaseInteractionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

import java.util.List;

import static com.egen.hsms.opd.util.StaticData.*;

@RestController
@ApiSetupController
@Slf4j
public class DrugDiseaseInteractionController {


    private final DrugDiseaseInteractionService drugDiseaseInteractionService;
    private final ApiResponseEntityFactory apiResponse;

    @Autowired
    public DrugDiseaseInteractionController(DrugDiseaseInteractionService drugDiseaseInteractionService,
                                            ApiResponseEntityFactory apiResponse) {
        this.drugDiseaseInteractionService = drugDiseaseInteractionService;
        this.apiResponse = apiResponse;
    }


    @PostMapping("/drug/disease")
    public ResponseEntity<Object> save(@Valid @RequestBody DrugDiseaseInteractionDto dto) {

        try {
            drugDiseaseInteractionService.save(dto);
            return apiResponse.saveResponse(DRUG_DISEASE_INTERACTION_SAVE);
        } catch (Exception e) {
            log.error(DRUG_DISEASE_INTERACTION_SAVE_ERROR_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }
    }


    @PutMapping("/drug/disease")
    public ResponseEntity<Object> update(@Valid @RequestBody DrugDiseaseInteractionDto dto) {

        try {
            drugDiseaseInteractionService.update(dto);
            return apiResponse.updateResponse(DRUG_DISEASE_INTERACTION_UPDATE_MESSAGE);
        } catch (Exception e) {
            log.error(DRUG_DISEASE_INTERACTION_ERROR_UPDATE_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }
    }


    @GetMapping("/drug/disease/{id}")
    public ResponseEntity<Object> getById(@PathVariable("id") Long id) {

        try {
            DrugDiseaseInteractionDto drugDiseaseInteraction = drugDiseaseInteractionService.getById(id);
            return apiResponse.getResponse(drugDiseaseInteraction);
        } catch (Exception e) {
            log.error(DRUG_DISEASE_INTERACTION_RETRIEVE_ERROR_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }
    }


    @GetMapping("/drug/disease")
    public ResponseEntity<Object> getAll(@RequestParam int page, @RequestParam int size) {

        try {
            Page<DrugDiseaseInteractionDto> drugDiseaseInteractionDtoPage = drugDiseaseInteractionService.getAllWithPagination(page, size);
            return apiResponse.getResponse(drugDiseaseInteractionDtoPage);
        } catch (Exception e) {
            log.error(DRUG_DISEASE_INTERACTION_ALL_DATA_RETRIEVE_ERROR, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }
    }
    @GetMapping("/drug/disease/list")
    public ResponseEntity<Object> getList() {

        try {
            List<DrugDiseaseInteractionDto> drugDiseaseInteractionDtoPage = drugDiseaseInteractionService.getAll();
            return apiResponse.getResponse(drugDiseaseInteractionDtoPage);
        } catch (Exception e) {
            log.error(DRUG_DISEASE_INTERACTION_ALL_DATA_RETRIEVE_ERROR, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }
    }


    @DeleteMapping("/drug/disease/{id}")
    public ResponseEntity<Object> delete(@PathVariable("id") Long id) {

        try {
            drugDiseaseInteractionService.delete(id);
            return apiResponse.updateResponse(DRUG_DISEASE_INTERACTION_DELETE_MESSAGE);
        } catch (Exception e) {
            log.error(DRUG_DISEASE_INTERACTION_ERROR_DELETE_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }
    }

}
