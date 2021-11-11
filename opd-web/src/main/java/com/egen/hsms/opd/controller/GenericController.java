package com.egen.hsms.opd.controller;

import com.egen.hsms.annotation.ApiSetupController;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.GenericDTO;
import com.egen.hsms.opd.entity.Generic;
import com.egen.hsms.opd.service.GenericService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@Slf4j
@RequiredArgsConstructor
@ApiSetupController
public class GenericController {
    private static final String ERROR_MESSAGE = "Generic server error";
    private final ApiResponseEntityFactory responseFactory;
    private final GenericService genericService;

    @PostMapping("/save-generic")
    @PreAuthorize("hasRole('ROLE_MANAGE_PATHOLOGY')")
    public ResponseEntity<?> saveGeneric(@RequestBody @Valid GenericDTO genericDTO) {
        try {
            Generic generic = genericService.saveGeneric(genericDTO);
            return responseFactory.saveResponse(String.format("Generic save successfully with id {}", generic.getId()));
        } catch (Exception ex) {
            log.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    @GetMapping("/get-all-generic-with-pagination")
    @PreAuthorize("hasRole('ROLE_MANAGE_PATHOLOGY')")
    public ResponseEntity<?> getAllWithPagination(@RequestParam(defaultValue = "0") Integer page,
                                                  @RequestParam(defaultValue = "10") Integer size) {
        try {
            return responseFactory.getResponse(genericService.getAllWithPagination(page, size));
        } catch (Exception ex) {
            log.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    @GetMapping("/get-all-generic-without-pagination")
    @PreAuthorize("hasRole('ROLE_MANAGE_PATHOLOGY')")
    public ResponseEntity<?> getAllWithoutPagination() {
        try {
            return genericService.getAllWithoutPagination();
        } catch (Exception ex) {
            log.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

}
