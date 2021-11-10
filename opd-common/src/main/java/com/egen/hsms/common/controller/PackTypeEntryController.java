package com.egen.hsms.common.controller;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.egen.hsms.annotation.ApiController;
import com.egen.hsms.common.dto.PackTypeEntryDto;
import com.egen.hsms.common.entity.PackTypeEntry;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.common.service.PackTypeEntryService;
import lombok.extern.slf4j.Slf4j;

@ApiController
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
    @PreAuthorize("hasAnyRole('MANAGE_PATHOLOGY')")
    public ResponseEntity<?> saveOrUpdate(@Valid @RequestBody PackTypeEntryDto packTypeEntryDto) {

        try {
            PackTypeEntry packTypeEntry = packTypeEntryService.saveOrUpdate(packTypeEntryDto);
            return responseFactory.saveResponse(String.format("Packtype save/update successfully with id {}", packTypeEntry.getId()));
        } catch (Exception e) {
            log.error("Error in packtype {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @GetMapping("/setup/packtype-entry/get-all-without-pagination")
    @PreAuthorize("hasAnyRole('MANAGE_PATHOLOGY')")
    public ResponseEntity<?> getAll() {

        try {
            return responseFactory.getResponse(packTypeEntryService.getAllPackTypeWithoutPagination());
        } catch (Exception e) {
            log.error("Error {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @GetMapping("/setup/packtype-entry/get-all-with-pagination")
    @PreAuthorize("hasAnyRole('MANAGE_PATHOLOGY')")
    public ResponseEntity<?> getAll(@RequestParam(defaultValue = "0") Integer page,
                                    @RequestParam(defaultValue = "10") Integer size) {

        try {
            return responseFactory.getResponse(packTypeEntryService.getAllPackTypeWithPagination(page, size));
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

    @DeleteMapping("/setup/packtype-entry/delete/{id}")
    @PreAuthorize("hasAnyRole('MANAGE_PATHOLOGY')")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {

        try {
            packTypeEntryService.deletePackType(id);
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error in packtype delete {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

}
