package com.egen.hsms.opd.controller;

import com.egen.hsms.annotation.ApiController;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.AdviceSetupDto;
import com.egen.hsms.opd.entity.AdviceSetup;
import com.egen.hsms.opd.service.AdviceSetupService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;

@ApiController
public class AdviceSetupController {

    private static final Logger logger = LoggerFactory.getLogger(PrescriptionLookupController.class);

    private final AdviceSetupService adviceSetupService;
    private final ApiResponseEntityFactory responseFactory;

    @Autowired
    public AdviceSetupController(AdviceSetupService adviceSetupService,
                                 ApiResponseEntityFactory responseFactory) {
        this.adviceSetupService = adviceSetupService;
        this.responseFactory = responseFactory;
    }

    @PostMapping("/setup/advicesetup")
    @PreAuthorize("hasAnyRole('ROLE_MANAGE_ADVICE')")
    public ResponseEntity<?> save(@Valid @RequestBody AdviceSetupDto adviceSetupDto) {

        try {
            adviceSetupService.saveAdviceSetup(adviceSetupDto);
            return responseFactory.saveResponse("adviceSetup save success");
        } catch (Exception e) {
            logger.error("Error in adviceSetup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @GetMapping("/setup/advicesetup/{id}")
    @PreAuthorize("hasAnyRole('ROLE_MANAGE_ADVICE')")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {

        try {
            AdviceSetupDto adviceSetupDto = adviceSetupService.getAdviceSetupById(id);
            return responseFactory.getResponse(adviceSetupDto);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in adviceSetup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @PutMapping("/setup/advicesetup/{id}")
    @PreAuthorize("hasAnyRole('ROLE_MANAGE_ADVICE')")
    public ResponseEntity<?> update(@PathVariable("id") Long id,
                                    @Valid @RequestBody AdviceSetupDto adviceSetupDto) {

        try {
            adviceSetupService.updateAdviceSetup(id, adviceSetupDto);
            return responseFactory.success("Successfully Updated", HttpStatus.OK);
        } catch (Exception e) {
            logger.error("Error in adviceSetup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }


    @DeleteMapping("/setup/advicesetup/{id}")
    @PreAuthorize("hasAnyRole('ROLE_MANAGE_ADVICE')")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {
        try {
            adviceSetupService.changeAdviceSetupStatus(id);
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (Exception e) {
            logger.error("Error in adviceSetup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }


    @GetMapping("/setup/advicesetup-active/all")
    @PreAuthorize("hasAnyRole('ROLE_MANAGE_ADVICE')")
    public ResponseEntity<?> getAllActive() {
        try {
            return responseFactory.getResponse(adviceSetupService.findAllActiveAdviceSetup());
        } catch (Exception e) {
            logger.error("Error in adviceSetup setup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }


    @GetMapping("/setup/advicesetup-active")
    @PreAuthorize("hasAnyRole('ROLE_MANAGE_ADVICE')")
    public ResponseEntity<?> getAllActive(@RequestParam(required = false) Integer page,
                                          @RequestParam(required = false) Integer size) {

        try {
            if (Objects.nonNull(page)) {
                return responseFactory.getResponse(adviceSetupService.getAllActiveAdviceSetup(page, size));
            } else {
                return responseFactory.getResponse(adviceSetupService.findAllActiveAdviceSetup());
            }
        } catch (Exception e) {
            logger.error("Error in adviceSetup setup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }



    @GetMapping("/setup/advicesetup/search")
    @PreAuthorize("hasAnyRole('ROLE_MANAGE_ADVICE')")
    public ResponseEntity<?> searchAdviceSetupList(@RequestParam(required = false) Long departmentId,
                                                   @RequestParam(required = false) Long adviceGroupId,
                                                   @RequestParam(defaultValue = "0") Integer page,
                                                   @RequestParam(defaultValue = "20") Integer size) {

        try {
            logger.info("departmentId: {}, adviceGroupId: {} ", departmentId, adviceGroupId);
            Page<AdviceSetup> AdviceSetupList = adviceSetupService
                    .searchAdviceSetupList(departmentId, adviceGroupId, page, size);
            return responseFactory.getResponse(AdviceSetupList);
        } catch (Exception e) {
            logger.error("Error in AdviceSetup search {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

}
