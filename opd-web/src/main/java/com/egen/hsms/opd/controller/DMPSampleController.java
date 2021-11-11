package com.egen.hsms.opd.controller;


import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.SampleDTO;
import com.egen.hsms.opd.service.DMPSampleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import javax.validation.Valid;
import static com.egen.hsms.opd.util.StaticData.*;

@RestController
@RequestMapping("/v1/dmp/sample")
public class DMPSampleController {

    Logger logger = LoggerFactory.getLogger(DMPSampleController.class);

    private final DMPSampleService sampleService;
    private final ApiResponseEntityFactory apiResponse;

    public DMPSampleController(DMPSampleService sampleService,
                               ApiResponseEntityFactory apiResponse) {
        this.sampleService = sampleService;
        this.apiResponse = apiResponse;
    }


    @PostMapping("/save")
    @PreAuthorize("hasRole('ROLE_MANAGE_PATHOLOGY')")
    public ResponseEntity<Object> save(@Valid @RequestBody SampleDTO sampleDTO) {

        try {
            sampleService.saveDmpSample(sampleDTO);

            return apiResponse.saveResponse(DMP_SAVE_MESSAGE);
        } catch (Exception e) {

            logger.error(DMP_SAVE_ERROR_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }
    }


    @PutMapping("/update")
    @PreAuthorize("hasRole('ROLE_MANAGE_PATHOLOGY')")
    public ResponseEntity<Object> updateSample(@Valid @RequestBody SampleDTO sampleDTO) {

        try {
            sampleService.updateDmpSample(sampleDTO);


            return apiResponse.updateResponse(DMP_UPDATE_MESSAGE);
        } catch (Exception e) {

            logger.error(DMP_UPDATE_ERROR_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }

    }

    @DeleteMapping("/delete/by/{id}")
    @PreAuthorize("hasRole('ROLE_MANAGE_PATHOLOGY')")
    public ResponseEntity<Object> deleteSample(@PathVariable("id") Long id) {

        try {
            sampleService.deleteDmpSample(id);

            return apiResponse.deleteResponse(DMP_UPDATE_MESSAGE);
        } catch (Exception e) {

            logger.error(DMP_UPDATE_ERROR_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }

    }


    @GetMapping("/by/{id}")
    @PreAuthorize("hasRole('ROLE_MANAGE_PATHOLOGY')")
    public ResponseEntity<Object> getById(@PathVariable("id") Long id) {

        try {
            SampleDTO sample = sampleService.getById(id);
            return apiResponse.getResponse(sample);
        } catch (Exception e) {

            logger.error(DMP_DATA_RETRIEVE_ERROR_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }

    }

    @GetMapping("/all")
    @PreAuthorize("hasRole('ROLE_MANAGE_PATHOLOGY')")
    public ResponseEntity<Object> getAll(@RequestParam int page, @RequestParam int size) {

        try {
            Page<SampleDTO> sampleList = sampleService.getAll(page, size);
            return apiResponse.getResponse(sampleList);
        } catch (Exception e) {

            logger.error(DMP_ALL_DATA_RETRIEVE_ERROR_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }

    }


}
