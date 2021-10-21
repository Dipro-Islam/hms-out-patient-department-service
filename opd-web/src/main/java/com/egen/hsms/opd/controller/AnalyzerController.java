package com.egen.hsms.opd.controller;


import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.AnalyzerDto;
import com.egen.hsms.opd.service.AnalyzerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/v1/opd")
public class AnalyzerController {
    private static final String ERROR_MESSAGE = "Logger error";
    private static final Logger logger = LoggerFactory.getLogger(PathologyItemController.class);
    private final ApiResponseEntityFactory responseFactory;
    private final AnalyzerService analyzerService;


    @Autowired
    public AnalyzerController(ApiResponseEntityFactory responseFactory, AnalyzerService analyzerService) {
        this.responseFactory = responseFactory;
        this.analyzerService = analyzerService;
    }

    @PostMapping("/save-analyzer")
    @PreAuthorize("hasRole('ROLE_MANAGE_REGISTRATION')")
    public ResponseEntity<?> save(@RequestBody @Valid AnalyzerDto analyzerDto) {
        try {
            return analyzerService.save(analyzerDto);
        } catch (Exception ex) {
            logger.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    @PutMapping("/update-analyzer")
    @PreAuthorize("hasRole('ROLE_MANAGE_REGISTRATION')")
    public ResponseEntity<?> update(@RequestBody @Valid AnalyzerDto analyzerDto) {
        try {
            return analyzerService.update(analyzerDto);
        } catch (Exception ex) {
            logger.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    @GetMapping("/get-all-analyzer")
    @PreAuthorize("hasRole('ROLE_MANAGE_REGISTRATION')")
    public ResponseEntity<?> getAll(@RequestParam(name = "page", defaultValue = "0") int page,
                                    @RequestParam(name = "size", defaultValue = "10") int size) {
        try {
            return responseFactory.getResponse(analyzerService.getAll(page, size));
        } catch (Exception ex) {
            logger.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    @DeleteMapping("/delete-analyzer/{id}")
    @PreAuthorize("hasRole('ROLE_MANAGE_REGISTRATION')")
    public ResponseEntity<?> delete(@PathVariable("id") String id) {
        try {
            return analyzerService.delete(id);
        } catch (Exception ex) {
            logger.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }
}
