package com.egen.hsms.opd.controller;


import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.entity.PrescriptionTemplate;
import com.egen.hsms.opd.service.PrescriptionTemplateService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/v1/opd")
public class PrescriptionTemplateController {
    private static final String ERROR_MESSAGE = "Logger error";
    private static final Logger logger = LoggerFactory.getLogger(PathologyItemController.class);
    private final PrescriptionTemplateService prescriptionTemplateService;
    private final ApiResponseEntityFactory responseFactory;

    @Autowired
    public PrescriptionTemplateController(PrescriptionTemplateService prescriptionTemplateService, ApiResponseEntityFactory responseFactory) {
        this.prescriptionTemplateService = prescriptionTemplateService;
        this.responseFactory = responseFactory;
    }

    @GetMapping("/get-all-template")
    public ResponseEntity<?> getAll() {
        try {
            return  ResponseEntity.ok(prescriptionTemplateService.getAll());
        } catch (Exception ex) {
            logger.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }
}
