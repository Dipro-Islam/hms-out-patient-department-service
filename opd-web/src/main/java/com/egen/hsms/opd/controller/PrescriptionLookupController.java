package com.egen.hsms.opd.controller;

import com.egen.hsms.annotation.ApiController;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.ApiResponseEntityFactory;

import javax.validation.Valid;

import com.egen.hsms.opd.dto.PrescriptionLookupDto;
import com.egen.hsms.opd.service.PrescriptionLookupService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@ApiController
public class PrescriptionLookupController {

    private static final Logger logger = LoggerFactory.getLogger(PrescriptionLookupController.class);

    private final PrescriptionLookupService prescriptionLookupService;
    private final ApiResponseEntityFactory responseFactory;

    @Autowired
    public PrescriptionLookupController(PrescriptionLookupService prescriptionLookupService,
                            			ApiResponseEntityFactory responseFactory) {
        this.prescriptionLookupService = prescriptionLookupService;
        this.responseFactory = responseFactory;
    }

    @PostMapping("/setup/preslookup")
    @PreAuthorize("hasRole('ROLE_MANAGE_LOOKUP')")
    public ResponseEntity<?> save(@Valid @RequestBody PrescriptionLookupDto prescriptionLookupDto) {
    	
        try {
            prescriptionLookupService.saveLookup(prescriptionLookupDto);
            return responseFactory.saveResponse("lookup save success");
        } catch (Exception e) {
            logger.error("Error in presLookup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
        
    }


    @GetMapping("/setup/preslookup/{id}")
    @PreAuthorize("hasRole('ROLE_MANAGE_LOOKUP')")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {

        try {
            PrescriptionLookupDto prescriptionLookupDto = prescriptionLookupService.getLookupById(id);
            return responseFactory.getResponse(prescriptionLookupDto);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in presLookup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @PutMapping("/setup/preslookup/{id}")
    @PreAuthorize("hasRole('ROLE_MANAGE_LOOKUP')")
    public ResponseEntity<?> update(@PathVariable("id") Long id,
                                    @Valid @RequestBody PrescriptionLookupDto prescriptionLookupDto) {

        try {
            prescriptionLookupService.updateLookup(id, prescriptionLookupDto);
            return responseFactory.success("Successfully Updated", HttpStatus.OK);
        } catch (Exception e) {
            logger.error("Error in presLookup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }


    @DeleteMapping("/setup/preslookup/{id}")
    @PreAuthorize("hasRole('ROLE_MANAGE_LOOKUP')")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {
        try {
            prescriptionLookupService.changeLookupStatus(id);
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (Exception e) {
            logger.error("Error in presLookup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }


    @GetMapping("/setup/preslookup-active/all")
    @PreAuthorize("hasRole('ROLE_MANAGE_LOOKUP')")
    public ResponseEntity<?> getAllActive() {
        try {
            return responseFactory.getResponse(prescriptionLookupService.findAllActiveLookup());
        } catch (Exception e) {
            logger.error("Error in presLookup setup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }


    @GetMapping("/setup/preslookup-active")
    @PreAuthorize("hasRole('ROLE_MANAGE_LOOKUP')")
    public ResponseEntity<?> getAllActive(@RequestParam(required = false) String searchTerm,
                                          @RequestParam(required = false) Integer page,
                                          @RequestParam(required = false) Integer size) {

        try {
            if (Objects.nonNull(page)) {
                return responseFactory.getResponse(prescriptionLookupService
                        .getAllActiveLookup(searchTerm, page, size));
            } else {
                return responseFactory.getResponse(prescriptionLookupService.findAllActiveLookup());
            }
        } catch (Exception e) {
            logger.error("Error in presLookup setup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
}
