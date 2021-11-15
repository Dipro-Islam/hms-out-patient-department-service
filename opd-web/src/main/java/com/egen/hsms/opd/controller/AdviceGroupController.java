package com.egen.hsms.opd.controller;

import com.egen.hsms.annotation.ApiController;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.AdviceGroupDto;
import com.egen.hsms.opd.entity.AdviceGroup;
import com.egen.hsms.opd.service.AdviceGroupService;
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
public class AdviceGroupController {

    private static final Logger logger = LoggerFactory.getLogger(PrescriptionLookupController.class);

    private final AdviceGroupService adviceGroupService;
    private final ApiResponseEntityFactory responseFactory;

    @Autowired
    public AdviceGroupController(AdviceGroupService adviceGroupService,
                                        ApiResponseEntityFactory responseFactory) {
        this.adviceGroupService = adviceGroupService;
        this.responseFactory = responseFactory;
    }

    @PostMapping("/setup/advicegroup")
    @PreAuthorize("hasAnyRole('ROLE_MANAGE_ADVICE')")
    public ResponseEntity<?> save(@Valid @RequestBody AdviceGroupDto adviceGroupDto) {

        try {
            adviceGroupService.saveAdviceGroup(adviceGroupDto);
            return responseFactory.saveResponse("adviceGroup save success");
        } catch (Exception e) {
            logger.error("Error in adviceGroup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @GetMapping("/setup/advicegroup/{id}")
    @PreAuthorize("hasAnyRole('ROLE_MANAGE_ADVICE')")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {

        try {
            AdviceGroupDto adviceGroupDto = adviceGroupService.getAdviceGroupById(id);
            return responseFactory.getResponse(adviceGroupDto);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in adviceGroup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @PutMapping("/setup/advicegroup/{id}")
    @PreAuthorize("hasAnyRole('ROLE_MANAGE_ADVICE')")
    public ResponseEntity<?> update(@PathVariable("id") Long id,
                                    @Valid @RequestBody AdviceGroupDto adviceGroupDto) {

        try {
            adviceGroupService.updateAdviceGroup(id, adviceGroupDto);
            return responseFactory.success("Successfully Updated", HttpStatus.OK);
        } catch (Exception e) {
            logger.error("Error in adviceGroup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }


    @DeleteMapping("/setup/advicegroup/{id}")
    @PreAuthorize("hasAnyRole('ROLE_MANAGE_ADVICE')")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {
        try {
            adviceGroupService.changeAdviceGroupStatus(id);
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (Exception e) {
            logger.error("Error in adviceGroup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }


    @GetMapping("/setup/advicegroup-active/all")
    @PreAuthorize("hasAnyRole('ROLE_MANAGE_ADVICE')")
    public ResponseEntity<?> getAllActive() {
        try {
            return responseFactory.getResponse(adviceGroupService.findAllActiveAdviceGroup());
        } catch (Exception e) {
            logger.error("Error in adviceGroup setup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }


    @GetMapping("/setup/advicegroup-active")
    @PreAuthorize("hasAnyRole('ROLE_MANAGE_ADVICE')")
    public ResponseEntity<?> getAllActive(@RequestParam(required = false) Integer page,
                                          @RequestParam(required = false) Integer size) {

        try {
            if (Objects.nonNull(page)) {
                return responseFactory.getResponse(adviceGroupService.getAllActiveAdviceGroup(page, size));
            } else {
                return responseFactory.getResponse(adviceGroupService.findAllActiveAdviceGroup());
            }
        } catch (Exception e) {
            logger.error("Error in adviceGroup setup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @GetMapping("/setup/advicegroup/search")
    @PreAuthorize("hasAnyRole('ROLE_MANAGE_ADVICE')")
    public ResponseEntity<?> searchAdviceGroupList(@RequestParam(required = false) Long departmentId,
                                                   @RequestParam(defaultValue = "0") Integer page,
                                                   @RequestParam(defaultValue = "20") Integer size) {

        try {
            logger.info("departmentId: {} ", departmentId);
            if(Objects.nonNull(departmentId)) {
                Page<AdviceGroup> AdviceGroupList = adviceGroupService
                        .searchAdviceGroupList(departmentId, page, size);
                return responseFactory.getResponse(AdviceGroupList);
            }

            return responseFactory.getResponse(adviceGroupService.getAllActiveAdviceGroup(page, size));

        } catch (Exception e) {
            logger.error("Error in AdviceGroup search {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }
}
