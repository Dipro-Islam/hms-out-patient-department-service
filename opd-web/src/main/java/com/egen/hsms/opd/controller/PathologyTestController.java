package com.egen.hsms.opd.controller;

import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.PathologyTestReferenceValueDto;
import com.egen.hsms.opd.dto.PathologyTestStructDto;
import com.egen.hsms.opd.service.PathologyTestStructService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.method.P;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/opd")
public class PathologyTestController {
    private static final Logger logger = LoggerFactory.getLogger(PathologyItemController.class);
    private static final String ERROR_MESSAGE = "Logger error";
    private final PathologyTestStructService pathologyTestStructService;
    private final ApiResponseEntityFactory responseFactory;

    @Autowired
    public PathologyTestController(PathologyTestStructService pathologyTestStructService, ApiResponseEntityFactory responseFactory) {
        this.pathologyTestStructService = pathologyTestStructService;
        this.responseFactory = responseFactory;
    }

    @PostMapping("/save-pathology-test-attribute")
    public ResponseEntity<?> savePathologyTest(@RequestBody PathologyTestStructDto pathologyTestStructDto) {//where is @valid
        try {
            return pathologyTestStructService.saveTestAttribute(pathologyTestStructDto);
        } catch (Exception ex) {
            logger.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    @GetMapping("/get-all-pathology-test-attribute/{pathologyItemId}")
    public ResponseEntity<?> getAllPathologyTestAttribute(@PathVariable("pathologyItemId") Long pathologyItemId) {
        try {
            return responseFactory.getResponse(pathologyTestStructService.getAllPathologyTestAttribute(pathologyItemId));
        } catch (Exception ex) {
            logger.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    @PostMapping("/save-pathology-test-reference-value")
    public ResponseEntity<?> savePathologyTestReference(@RequestBody PathologyTestReferenceValueDto pathologyTestReferenceValueDto) {
        try {
            return pathologyTestStructService.savePathologyTestReference(pathologyTestReferenceValueDto);
        } catch (Exception ex) {
            logger.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    @GetMapping("/get-all-pathology-reference-value/{pathologyTestStructId}")
    public ResponseEntity<?> getAllPathologyReferenceValue(@PathVariable("pathologyTestStructId") Long pathologyTestStructId) {
        try {
            return responseFactory.getResponse(pathologyTestStructService.getAllPathologyReferenceValue(pathologyTestStructId));
        } catch (Exception ex) {
            logger.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    @DeleteMapping("/delete-pathology-reference/{pathologyReferenceId}")
    public ResponseEntity<?> deletePathologyReferenceValue(@PathVariable("pathologyReferenceId") Long pathologyReferenceId) {
        try {
            return pathologyTestStructService.deletePathologyReferenceValue(pathologyReferenceId);
        } catch (Exception ex) {
            logger.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

}
