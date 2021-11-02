package com.egen.hsms.common.controller;

import com.egen.hsms.annotation.ApiController;
import com.egen.hsms.common.dto.LookupDto;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.common.service.LookupService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;

@ApiController
@Slf4j
public class LookupController {

    private static final Logger logger = LoggerFactory.getLogger(LookupController.class);

    private final LookupService lookupService;
    private final ApiResponseEntityFactory responseFactory;

    @Autowired
    public LookupController(LookupService lookupService,
                            ApiResponseEntityFactory responseFactory) {
        this.lookupService = lookupService;
        this.responseFactory = responseFactory;
    }

    @PostMapping("/setup/lookup")
    @PreAuthorize("hasAnyRole('MANAGE_LOOKUP')")
    public ResponseEntity<?> save(@Valid @RequestBody LookupDto lookupDto) {
        try {
            lookupService.saveLookup(lookupDto);
            return responseFactory.saveResponse("lookup save success");
        } catch (Exception e) {
            logger.error("Error in Lookup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }


    @GetMapping("/setup/lookup/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {

        try {
            LookupDto lookupDto = lookupService.getLookupById(id);
            return responseFactory.getResponse(lookupDto);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in Lookup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @PutMapping("/setup/lookup/{id}")
    @PreAuthorize("hasAnyRole('MANAGE_LOOKUP')")
    public ResponseEntity<?> update(@PathVariable("id") Long id,
                                    @Valid @RequestBody LookupDto lookupDto) {

        try {
            lookupService.updateLookup(id, lookupDto);
            return responseFactory.success("Successfully Updated", HttpStatus.OK);
        } catch (Exception e) {
            logger.error("Error in Lookup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }


    @DeleteMapping("/setup/lookup/{id}")
    @PreAuthorize("hasAnyRole('MANAGE_LOOKUP')")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {
        try {
            lookupService.changeLookupStatus(id);
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (Exception e) {
            logger.error("Error in Lookup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }


    @GetMapping("/setup/lookup-active/all")
    public ResponseEntity<?> getAllActive() {
        try {
            return responseFactory.getResponse(lookupService.findAllActiveLookup());
        } catch (Exception e) {
            logger.error("Error in lookup setup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }


    @GetMapping("/setup/lookup-active")
    public ResponseEntity<?> getAllActive(@RequestParam(required = false) Integer page,
                                          @RequestParam(required = false) Integer size) {

        try {
            logger.info("Retrieving data from active lookup....");
            if (Objects.nonNull(page)) {
                return responseFactory.getResponse(lookupService.getAllActiveLookup(page, size));
            } else {
                return responseFactory.getResponse(lookupService.findAllActiveLookup());
            }
        } catch (Exception e) {
            logger.error("Error in lookup setup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }


}
