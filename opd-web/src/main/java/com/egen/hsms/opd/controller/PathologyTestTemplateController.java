package com.egen.hsms.opd.controller;


import com.egen.hsms.annotation.ApiSetupController;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.PathologyTestTemplateDTO;
import com.egen.hsms.opd.entity.DiagnosticTestTemplate;
import com.egen.hsms.opd.service.PathologyTestTemplateService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import javax.validation.Valid;

import static com.egen.hsms.opd.util.StaticData.ERROR;
import static com.egen.hsms.opd.util.StaticData.LOGGER_GET_ALL_DATA;

@ApiSetupController
@Slf4j
@RequiredArgsConstructor
public class PathologyTestTemplateController {
    private static final String ERROR_MESSAGE = "Pathology template server error";
    private final ApiResponseEntityFactory responseFactory;
    private final PathologyTestTemplateService pathologyTestTemplateService;

    @PostMapping("/save-pathology-template")
    public ResponseEntity<?> saveOrUpdatePathologyTemplate(@RequestBody @Valid PathologyTestTemplateDTO pathologyTestTemplateDTO) {
        try {
            DiagnosticTestTemplate diagnosticTestTemplate = pathologyTestTemplateService.saveOrUpdatePathologyTemplate(pathologyTestTemplateDTO);
            return responseFactory.saveResponse(String.format("Pathology template save successfully with id {}", diagnosticTestTemplate.getId()));
        } catch (Exception ex) {
            log.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    @GetMapping("/get-all-pathology-test-template-with-pagination")
    public ResponseEntity<?> getAllWithPagination(@RequestParam(defaultValue = "0") Integer page,
                                                  @RequestParam(defaultValue = "10") Integer size) {
        try {
            return responseFactory.getResponse(pathologyTestTemplateService.getAllWithPagination(page, size));
        } catch (Exception ex) {
            log.error(LOGGER_GET_ALL_DATA, ex.getMessage());
            return responseFactory.errorResponse(ERROR, ex);
        }
    }

    @GetMapping("/get-all-pathology-test-template-without-pagination")
    public ResponseEntity<?> getAllWithoutPagination() {
        try {
            return responseFactory.getResponse(pathologyTestTemplateService.getAllWithoutPagination());
        } catch (Exception ex) {
            log.error(LOGGER_GET_ALL_DATA, ex.getMessage());
            return responseFactory.errorResponse(ERROR, ex);
        }
    }


}
