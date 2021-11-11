package com.egen.hsms.opd.controller;

import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.PathologyTestReferenceValueDto;
import com.egen.hsms.opd.dto.PathologyTestStructDto;
import com.egen.hsms.opd.entity.PathologyTestReferenceValue;
import com.egen.hsms.opd.entity.PathologyTestStruct;
import com.egen.hsms.opd.service.PathologyTestStructService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/v1/opd")//this is not opd this is lab setup
@Slf4j
public class PathologyTestController {
    private static final String ERROR_MESSAGE = "Logger error";
    private final PathologyTestStructService pathologyTestStructService;
    private final ApiResponseEntityFactory responseFactory;

    @Autowired
    public PathologyTestController(PathologyTestStructService pathologyTestStructService, ApiResponseEntityFactory responseFactory) {
        this.pathologyTestStructService = pathologyTestStructService;
        this.responseFactory = responseFactory;
    }

    @PostMapping("/save-pathology-test-attribute")
    @PreAuthorize("hasRole('ROLE_MANAGE_PATHOLOGY')")
    public ResponseEntity<?> savePathologyTest(@RequestBody @Valid PathologyTestStructDto pathologyTestStructDto) {//where is @valid
        try {
            PathologyTestStruct pathologyTestStruct = pathologyTestStructService.saveTestAttribute(pathologyTestStructDto);
            return responseFactory.saveResponse(String.format("Pathology test save successfully with id {}", pathologyTestStruct.getId()));
        } catch (Exception ex) {
            log.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    @GetMapping("/get-all-pathology-test-attribute/{pathologyItemId}")
    @PreAuthorize("hasRole('ROLE_MANAGE_PATHOLOGY')")
    public ResponseEntity<?> getAllPathologyTestAttribute(@PathVariable("pathologyItemId") Long pathologyItemId) {
        try {
            return responseFactory.getResponse(pathologyTestStructService.getAllPathologyTestAttribute(pathologyItemId));
        } catch (Exception ex) {
            log.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    @PostMapping("/save-pathology-test-reference-value")
    @PreAuthorize("hasRole('ROLE_MANAGE_PATHOLOGY')")
    public ResponseEntity<?> savePathologyTestReference(@RequestBody @Valid PathologyTestReferenceValueDto pathologyTestReferenceValueDto) {
        try {
            PathologyTestReferenceValue pathologyTestReferenceValue = pathologyTestStructService.savePathologyTestReference(pathologyTestReferenceValueDto);
            return responseFactory.saveResponse(String.format("Pathology test reference save successfully with id {}", pathologyTestReferenceValue.getId()));
        } catch (Exception ex) {
            log.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    @GetMapping("/get-all-pathology-reference-value/{pathologyTestStructId}")
    @PreAuthorize("hasRole('ROLE_MANAGE_PATHOLOGY')")
    public ResponseEntity<?> getAllPathologyReferenceValue(@PathVariable("pathologyTestStructId") Long pathologyTestStructId) {
        try {
            return responseFactory.getResponse(pathologyTestStructService.getAllPathologyReferenceValue(pathologyTestStructId));
        } catch (Exception ex) {
            log.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    @DeleteMapping("/delete-pathology-reference/{pathologyReferenceId}")
    @PreAuthorize("hasRole('ROLE_MANAGE_PATHOLOGY')")
    public ResponseEntity<?> deletePathologyReferenceValue(@PathVariable("pathologyReferenceId") Long pathologyReferenceId) {
        try {
            return pathologyTestStructService.deletePathologyReferenceValue(pathologyReferenceId);
        } catch (Exception ex) {
            log.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

}
