package com.egen.hsms.opd.controller;


import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.PathologyTestAttributeGroupDto;
import com.egen.hsms.opd.entity.PathologyTestAttributeGroup;
import com.egen.hsms.opd.service.PathologyTestAttributeGroupService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("v1/opd")//this is not opd this is lab setup
@Slf4j
public class PathologyTestAttributeGroupController {
    private static final String ERROR_MESSAGE = "Logger error";
    private final ApiResponseEntityFactory responseFactory;
    private final PathologyTestAttributeGroupService pathologyTestAttributeGroupService;

    @Autowired
    public PathologyTestAttributeGroupController(ApiResponseEntityFactory responseFactory, PathologyTestAttributeGroupService pathologyTestAttributeGroupService) {
        this.responseFactory = responseFactory;
        this.pathologyTestAttributeGroupService = pathologyTestAttributeGroupService;
    }

    @PostMapping("/save-or-update")
    @PreAuthorize("hasRole('ROLE_MANAGE_PATHOLOGY')")
    public ResponseEntity<?> saveOrUpdate(@RequestBody @Valid PathologyTestAttributeGroupDto pathologyTestAttributeGroupDto) {
        try {
            PathologyTestAttributeGroup pathologyTestAttributeGroup = pathologyTestAttributeGroupService.saveOrUpdate(pathologyTestAttributeGroupDto);
            return responseFactory.saveResponse(String.format("Pathology item save/update successfully with id {}", pathologyTestAttributeGroup.getId()));
        } catch (Exception ex) {
            log.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    @GetMapping("/get-all-pathology_group")
    @PreAuthorize("hasRole('ROLE_MANAGE_PATHOLOGY')")
    public ResponseEntity<?> getAllPathologyGroup() {
        try {
            return responseFactory.getResponse(pathologyTestAttributeGroupService.getAll());
        } catch (Exception ex) {
            log.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }
}
