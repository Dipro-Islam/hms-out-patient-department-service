package com.egen.hsms.opd.controller;

import com.egen.hsms.annotation.ApiController;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.BedDTO;
import com.egen.hsms.opd.dto.BedSearchDTO;
import com.egen.hsms.opd.service.BedService;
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
public class BedController {

    private static final Logger logger = LoggerFactory.getLogger(PrescriptionLookupController.class);

    private final BedService bedService;
    private final ApiResponseEntityFactory responseFactory;

    @Autowired
    public BedController(BedService bedService,
                                        ApiResponseEntityFactory responseFactory) {
        this.bedService = bedService;
        this.responseFactory = responseFactory;
    }

    @PostMapping("/setup/bed")
    @PreAuthorize("hasRole('ROLE_MANAGE_BED')")
    public ResponseEntity<?> save(@Valid @RequestBody BedDTO bedDTO) {
        //System.out.println("saving out"+bedDTO);
        try {
            System.out.println("saving into controller");
            bedService.saveBed(bedDTO);
            return responseFactory.saveResponse("bed save success");
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Error in bed {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @GetMapping("/setup/bed/{id}")
    @PreAuthorize("hasRole('ROLE_MANAGE_BED')")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {

        try {
            BedDTO bedDTO = bedService.getBedById(id);
            return responseFactory.getResponse(bedDTO);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in bed {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @PutMapping("/setup/bed/{id}")
    @PreAuthorize("hasRole('ROLE_MANAGE_BED')")
    public ResponseEntity<?> update(@PathVariable("id") Long id,
                                    @Valid @RequestBody BedDTO bedDTO) {

        try {
            bedService.updateBed(id, bedDTO);
            return responseFactory.success("Successfully Updated", HttpStatus.OK);
        } catch (Exception e) {
            logger.error("Error in bed {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @DeleteMapping("/setup/bed/{id}")
    @PreAuthorize("hasRole('ROLE_MANAGE_BED')")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {
        try {
            bedService.changeBedStatus(id);
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (Exception e) {
            logger.error("Error in bed {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @GetMapping("/setup/bed-active/all")
    @PreAuthorize("hasRole('ROLE_MANAGE_BED')")
    public ResponseEntity<?> getAllActive() {
        try {
            return responseFactory.getResponse(bedService.findAllActiveBed());
        } catch (Exception e) {
            logger.error("Error in bed setup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @GetMapping("/setup/bed-active")
    @PreAuthorize("hasRole('ROLE_MANAGE_BED')")
    public ResponseEntity<?> getAllActive(@RequestParam(required = false) String searchTerm,
                                          @RequestParam(required = false) Integer page,
                                          @RequestParam(required = false) Integer size) {

        try {
            if (Objects.nonNull(page)) {
                return responseFactory.getResponse(bedService
                        .getAllActiveBed(searchTerm, page, size));
            } else {
                return responseFactory.getResponse(bedService.findAllActiveBed());
            }
        } catch (Exception e) {
            logger.error("Error in bed setup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @PostMapping("/setup/bed/search")
    @PreAuthorize("hasRole('ROLE_MANAGE_BED')")
    public ResponseEntity<?> searchBedList(@RequestBody BedSearchDTO bedSearchDTO) {

        try {
            logger.info("searching bed {} ", bedSearchDTO);

            return responseFactory.getResponse(bedService.searchBedList(bedSearchDTO));
        } catch (Exception e) {
            logger.error("Error in bed search {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }
}
