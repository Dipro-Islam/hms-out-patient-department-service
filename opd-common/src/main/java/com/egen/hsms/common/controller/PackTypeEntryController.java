package com.egen.hsms.common.controller;

import com.egen.hsms.annotation.ApiController;
import com.egen.hsms.annotation.ApiSetupController;
import com.egen.hsms.common.dto.PackTypeEntryDto;
import com.egen.hsms.common.entity.PackTypeEntry;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.common.service.PackTypeEntryService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@ApiSetupController
@Slf4j
public class PackTypeEntryController {

    private final ApiResponseEntityFactory responseFactory;
    private final PackTypeEntryService packTypeEntryService;

    @Autowired
    public PackTypeEntryController(ApiResponseEntityFactory responseFactory, PackTypeEntryService packTypeEntryService) {
        this.responseFactory = responseFactory;
        this.packTypeEntryService = packTypeEntryService;
    }

    @PostMapping("/setup/packtype-entry")
    public ResponseEntity<?> saveOrUpdate(@Valid @RequestBody PackTypeEntryDto packTypeEntryDto) {

        try {
            PackTypeEntry packTypeEntry = packTypeEntryService.saveOrUpdate(packTypeEntryDto);
            return responseFactory.saveResponse("packtype save/update successful");
        } catch (Exception e) {
            log.error("Error in packtype {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @GetMapping("/setup/packtype-entry/all")
    public ResponseEntity<?> getAll() {

        try {
            return responseFactory.getResponse(packTypeEntryService.getAllPackType());
        } catch (Exception e) {
            log.error("Error {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

//    @GetMapping("/setup/packtype-entry/{id}")
//    public ResponseEntity<?> getById(@PathVariable("id") Long id){
//
//        try {
//            PackTypeEntryDto packTypeEntryDto =packTypeEntryService.getPackTypeById(id);
//            return responseFactory.getResponse(packTypeEntryDto);
//        }catch (Exception e) {
//            log.error("Error in packtype {}", e.getMessage());
//            return responseFactory.errorResponse("Error", e);
//        }
//
//    }

//    @DeleteMapping("/setup/packtype-entry/delete/{id}")
//    public ResponseEntity<?> delete(@PathVariable("id") Long id){
//
//        try {
//            packTypeEntryService.deletePackType(id);
//            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
//        }catch (Exception e) {
//            log.error("Error in packtype delete {}", e.getMessage());
//            return responseFactory.errorResponse("Error", e);
//        }
//
//    }



}
