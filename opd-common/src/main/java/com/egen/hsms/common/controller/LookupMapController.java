package com.egen.hsms.common.controller;

import com.egen.hsms.annotation.ApiController;
import com.egen.hsms.common.dto.LookupMapDto;
import com.egen.hsms.common.entity.GrantedUserRoomView;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.common.service.LookupMapService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@ApiController//if this class not use plz remove
public class LookupMapController {

    private static final Logger logger = LoggerFactory.getLogger(LookupMapController.class);

    private final LookupMapService lookupMapService;
    private final ApiResponseEntityFactory responseFactory;


    @Autowired
    public LookupMapController(LookupMapService lookupMapService,
                               ApiResponseEntityFactory responseFactory) {
        this.lookupMapService = lookupMapService;
        this.responseFactory = responseFactory;
    }


    @PostMapping("/setup/lookup-map")
    @PreAuthorize("hasAnyRole('MANAGE_USER_PERMISSION')")
    public ResponseEntity<?> save(@Valid @RequestBody LookupMapDto lookupMapDto) {

        try {
            lookupMapService.createLookupMap(lookupMapDto);
            return responseFactory.saveResponse("lookup map save success");
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Error in Lookup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @GetMapping("/setup/lookup-map/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {

        try {
            LookupMapDto lookupMapDto = lookupMapService.getLookupMapById(id);
            return responseFactory.getResponse(lookupMapDto);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Error in getting lookup-map info by id {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @PutMapping("/setup/lookup-map/{id}")
    @PreAuthorize("hasAnyRole('MANAGE_USER_PERMISSION')")
    public ResponseEntity<?> update(@PathVariable("id") Long id,
                                    @Valid @RequestBody LookupMapDto lookupMapDto) {

        try {
            lookupMapService.updateLookupMap(id, lookupMapDto);
            return responseFactory.success("Successfully Updated", HttpStatus.OK);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in Lookup Map update {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @DeleteMapping("/setup/lookup-map/{id}")
    @PreAuthorize("hasAnyRole('MANAGE_USER_PERMISSION')")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {

        try {
            lookupMapService.changeLookupMapStatus(id);
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in lookup map delete {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @GetMapping("/setup/lookup-map-active")
    public ResponseEntity<?> getActiveList(@RequestParam(value = "page", required = false) Integer page,
                                           @RequestParam(value = "size", required = false) Integer size) {

        try {
            Page<GrantedUserRoomView> lookupMapDtoList = lookupMapService.getLookupMapList(page, size);
            return responseFactory.getResponse(lookupMapDtoList);
        } catch (Exception e) {
            logger.error("Error in getting active room list {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }
}
