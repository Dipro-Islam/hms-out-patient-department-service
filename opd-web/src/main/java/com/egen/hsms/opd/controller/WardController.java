package com.egen.hsms.opd.controller;

import com.egen.hsms.annotation.ApiSetupController;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.WardDTO;
import com.egen.hsms.opd.dto.WardRoomDepartmentDTO;
import com.egen.hsms.opd.service.WardService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

import java.util.List;

import static com.egen.hsms.opd.util.StaticData.*;

@RestController
@RequestMapping("/v1/ward")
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

    @PostMapping("/ward")
    @PreAuthorize("hasRole('ROLE_MANAGE_WARD')")
    public ResponseEntity<Object> save(@Valid @RequestBody WardDTO wardDTO) {

        try {
            wardService.saveWard(wardDTO);
            return apiResponse.saveResponse(WARD_DATA_SAVE_MESSAGE);
        } catch (Exception e) {
            logger.error(WARD_SAVE_ERROR_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }

    }



    @GetMapping("/ward/all")
    @PreAuthorize("hasRole('ROLE_MANAGE_WARD')")
    public ResponseEntity<?> getAll(@RequestParam(required = false) String searchTerm,
                                    @RequestParam(defaultValue = "0") int page,
                                    @RequestParam(defaultValue = "10") int size) {

        try {
//            Page<WardDTO> wardList = wardService.getAllWard(page, size);
            return apiResponse.getResponse(wardService.getAllWard(searchTerm, page, size));
        } catch (Exception e) {
            logger.error(WARD_ALL_DATA_RETRIEVE_ERROR_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }
    }


    @GetMapping("/by/{id}")
    @PreAuthorize("hasRole('ROLE_MANAGE_WARD')")
    public ResponseEntity<Object> getById(@PathVariable("id") Long id) {

        try {
            WardDTO wardDTO = wardService.getWardById(id);
            return apiResponse.getResponse(wardDTO);
        } catch (Exception e) {
            logger.error(WARD_SINGLE_DATA_RETRIEVE_ERROR_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }

    }

    @GetMapping("/search/by/WardName")
    @PreAuthorize("hasRole('ROLE_MANAGE_WARD')")
    public ResponseEntity<Object> searchWardByName(@RequestParam String wardName) {

        try {

            List<WardDTO> searchedWord = wardService.searchWardByName(wardName);
            return apiResponse.getResponse(searchedWord);
        } catch (Exception e) {
            logger.error(WARD_DATA_SEARCH_ERROR_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }

    }



    @PutMapping("/update")
    @PreAuthorize("hasRole('ROLE_MANAGE_WARD')")
    public ResponseEntity<Object> updateWard(@Valid @RequestBody WardDTO wardDTO) {


        try {
            wardService.updateWard(wardDTO);

            return apiResponse.updateResponse(WARD_DATA_UPDATE);
        } catch (Exception e) {
            logger.error(WARD_DATA_UPDATE_ERROR_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }

    }


    @DeleteMapping("/delete/by/{id}")
    @PreAuthorize("hasRole('ROLE_MANAGE_WARD')")
    public ResponseEntity<Object> deleteWard(@PathVariable Long id) {

        try {
            wardService.deleteWard(id);
            return apiResponse.deleteResponse(WARD_DATA_UPDATE);
        } catch (Exception e) {
            logger.error(WARD_DATA_UPDATE_ERROR_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }

    }


    @GetMapping("/view")
    @PreAuthorize("hasRole('ROLE_MANAGE_WARD')")
    public ResponseEntity<Object> getWardRoomServiceUnitData() {

        try {
            System.out.println("inside view try");

            List<WardRoomDepartmentDTO> viewList = wardService.getWardRoomServiceUnitData();
            return apiResponse.getResponse(viewList);
        } catch (Exception e) {
            logger.error(WARD_ALL_DATA_RETRIEVE_ERROR_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }
    }

}
