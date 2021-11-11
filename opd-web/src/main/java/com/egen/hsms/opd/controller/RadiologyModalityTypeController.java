package com.egen.hsms.opd.controller;

import com.egen.hsms.annotation.ApiSetupController;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.RadiologyModalityTypeDto;
import com.egen.hsms.opd.dto.RadiologyModalityTypeResponseDto;
import com.egen.hsms.opd.service.RadiologyModalityTypeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

import static com.egen.hsms.opd.util.StaticData.*;

@RestController
@ApiSetupController
@Slf4j
public class RadiologyModalityTypeController {

    private final RadiologyModalityTypeService modalityTypeService;
    private final ApiResponseEntityFactory apiResponse;

    @Autowired
    public RadiologyModalityTypeController(RadiologyModalityTypeService modalityTypeService,
                                           ApiResponseEntityFactory apiResponse) {
        this.modalityTypeService = modalityTypeService;
        this.apiResponse = apiResponse;
    }

    @PostMapping("/modality/type")
    @PreAuthorize("hasRole('ROLE_MANAGE_RADIOLOGY')")
    public ResponseEntity<Object> save(@Valid @RequestBody RadiologyModalityTypeDto dto) {

        try {
            modalityTypeService.save(dto);
            return apiResponse.saveResponse(RADIOLOGY_MODALITY_TYPE_SAVE);
        } catch (Exception e) {

            log.error(RADIOLOGY_MODALITY_TYPE_SAVE_ERROR, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }
    }


    @PutMapping("/modality/type")
    @PreAuthorize("hasRole('ROLE_MANAGE_RADIOLOGY')")
    public ResponseEntity<Object> update(@Valid @RequestBody RadiologyModalityTypeDto dto) {

        try {
            modalityTypeService.update(dto);
            return apiResponse.updateResponse(RADIOLOGY_MODALITY_TYPE_UPDATE);
        } catch (Exception e) {
            log.error(RADIOLOGY_MODALITY_TYPE_UPDATE_ERROR, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }
    }



    @DeleteMapping("/modality/type/{id}")
    @PreAuthorize("hasRole('ROLE_MANAGE_RADIOLOGY')")
    public ResponseEntity<Object> delete(@PathVariable("id") Long id) {

        try {
            modalityTypeService.delete(id);
            return apiResponse.deleteResponse(RADIOLOGY_MODALITY_TYPE_DELETE);
        } catch (Exception e) {
            log.error(RADIOLOGY_MODALITY_TYPE_DELETE_ERROR, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }
    }

    @GetMapping("/modality/type/{id}")
    @PreAuthorize("hasRole('ROLE_MANAGE_RADIOLOGY')")
    public ResponseEntity<Object> getById(@PathVariable("id") Long id) {

        try {
            RadiologyModalityTypeResponseDto modalityType = modalityTypeService.getById(id);
            return apiResponse.getResponse(modalityType);
        } catch (Exception e) {

            log.error(RADIOLOGY_MODALITY_TYPE_DATA_RETRIEVE_ERROR_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }
    }



    @GetMapping("/modality/type")
    @PreAuthorize("hasRole('ROLE_MANAGE_RADIOLOGY')")
    public ResponseEntity<Object> getAll(@RequestParam int page, @RequestParam int size) {

        try {
            Page<RadiologyModalityTypeResponseDto> modalityTypePage = modalityTypeService.getAll(page, size);
            return apiResponse.getResponse(modalityTypePage);
        } catch (Exception e) {

            log.error(RADIOLOGY_MODALITY_TYPE_DATA_RETRIEVE_ERROR_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }

    }



}
