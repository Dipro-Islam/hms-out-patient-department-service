package com.egen.hsms.opd.controller;

import com.egen.hsms.annotation.ApiSetupController;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.RadiologyModalityDto;
import com.egen.hsms.opd.service.RadiologyModalityService;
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
public class RadiologyModalityController {


    private final RadiologyModalityService radiologyModalityService;
    private final ApiResponseEntityFactory apiResponse;

    @Autowired
    public RadiologyModalityController(RadiologyModalityService radiologyModalityService,
                                       ApiResponseEntityFactory apiResponse) {
        this.radiologyModalityService = radiologyModalityService;
        this.apiResponse = apiResponse;
    }

    @PostMapping("/save/modality")
    @PreAuthorize("hasRole('ROLE_MANAGE_RADIOLOGY')")
    public ResponseEntity<Object> save(@Valid @RequestBody RadiologyModalityDto dto) {

        try {
            radiologyModalityService.save(dto);
            return apiResponse.saveResponse(RADIOLOGY_MODALITY_SAVE);
        } catch (Exception e) {

            log.error(RADIOLOGY_MODALITY_SAVE_ERROR, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }
    }



    @PutMapping("/update/modality")
    @PreAuthorize("hasRole('ROLE_MANAGE_RADIOLOGY')")
    public ResponseEntity<Object> update(@Valid @RequestBody RadiologyModalityDto dto) {

        try {
            radiologyModalityService.update(dto);
            return apiResponse.updateResponse(RADIOLOGY_MODALITY_UPDATE);

        } catch (Exception e) {

            log.error(RADIOLOGY_MODALITY_UPDATE_ERROR, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }
    }


    @DeleteMapping("/modality/delete/by/{id}")
    @PreAuthorize("hasRole('ROLE_MANAGE_RADIOLOGY')")
    public ResponseEntity<Object> delete(@PathVariable("id") Long id) {

        try {
            radiologyModalityService.delete(id);
            return apiResponse.deleteResponse(RADIOLOGY_MODALITY_DELETE);
        } catch (Exception e) {
            log.error(RADIOLOGY_MODALITY_DELETE_ERROR, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }
    }



    @GetMapping("/modality/by/{id}")
    @PreAuthorize("hasRole('ROLE_MANAGE_RADIOLOGY')")
    public ResponseEntity<Object> getById(@PathVariable("id") Long id) {

        try {
            RadiologyModalityDto modality = radiologyModalityService.getById(id);
            return apiResponse.getResponse(modality);
        } catch (Exception e) {

            log.error(RADIOLOGY_MODALITY_DATA_RETRIEVE_ERROR_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }

    }


    @GetMapping("/modality/all")
    @PreAuthorize("hasRole('ROLE_MANAGE_RADIOLOGY')")
    public ResponseEntity<Object> getAll(@RequestParam int page, @RequestParam int size) {

        try {
            Page<RadiologyModalityDto> modalityPage = radiologyModalityService.getAll(page, size);
            return apiResponse.getResponse(modalityPage);
        } catch (Exception e) {

            log.error(RADIOLOGY_MODALITY_DATA_RETRIEVE_ERROR_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }

    }


}
