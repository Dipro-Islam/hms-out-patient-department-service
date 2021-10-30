package com.egen.hsms.opd.controller;

import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.WardDTO;
import com.egen.hsms.opd.service.WardService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

import java.util.List;

import static com.egen.hsms.opd.util.StaticData.*;

@RestController
@RequestMapping("/v1/api/ward")//api is should not there
public class WardController {

    private static final Logger logger = LoggerFactory.getLogger(WardController.class);

    private final WardService wardService;
    private final ApiResponseEntityFactory apiResponse;

    @Autowired
    public WardController(WardService wardService,
                          ApiResponseEntityFactory apiResponse) {
        this.wardService = wardService;
        this.apiResponse = apiResponse;
    }

    @PostMapping("/save")
    public ResponseEntity<Object> save(@Valid @RequestBody WardDTO wardDTO) {

        try {
            wardService.saveWard(wardDTO);
            return apiResponse.saveResponse(WARD_DATA_SAVE_MESSAGE);
        } catch (Exception e) {
            logger.error(WARD_SAVE_ERROR_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }

    }


    @GetMapping("/all")
    public ResponseEntity<?> getAll(@RequestParam(defaultValue = "0") int page,
                                    @RequestParam(defaultValue = "10") int size) {

        try {
            Page<WardDTO> wardList = wardService.getAllWard(page, size);
            return apiResponse.getResponse(wardList);
        } catch (Exception e) {
            logger.error(WARD_ALL_DATA_RETRIEVE_ERROR_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }
    }


    @GetMapping("/by/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {

        try {
            WardDTO wardDTO = wardService.getWardById(id);
            return apiResponse.getResponse(wardDTO);
        } catch (Exception e) {
            logger.error(WARD_SINGLE_DATA_RETRIEVE_ERROR_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }

    }

    @GetMapping("/search/by/WardName")
    public ResponseEntity<?> searchWardByName(@RequestParam String wardName) {

        try {

            List<WardDTO> searchedWord = wardService.searchWardByName(wardName);
            return apiResponse.getResponse(searchedWord);
        } catch (Exception e) {
            logger.error(WARD_DATA_SEARCH_ERROR_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }

    }


    @PutMapping()

    public ResponseEntity<?> updateWard(@RequestBody WardDTO wardDTO) {

        try {
            wardService.updateWard(wardDTO);

            return apiResponse.updateResponse(WARD_DATA_UPDATE);
        } catch (Exception e) {
            logger.error(WARD_DATA_UPDATE_ERROR_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }

    }

}
