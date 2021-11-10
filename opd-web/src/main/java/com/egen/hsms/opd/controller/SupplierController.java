package com.egen.hsms.opd.controller;

import com.egen.hsms.annotation.ApiSetupController;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.SupplierDTO;
import com.egen.hsms.opd.entity.Supplier;
import com.egen.hsms.opd.service.SupplierService;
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
public class SupplierController {
    private static final String ERROR_MESSAGE = "Supplier server error";
    private final ApiResponseEntityFactory responseFactory;
    private final SupplierService supplierService;

    @PostMapping("/save-supplier")
    public ResponseEntity<?> saveOrUpdateSupplier(@RequestBody @Valid SupplierDTO supplierDTO) {
        try {
            Supplier supplier = supplierService.saveOrUpdateSupplier(supplierDTO);
            return responseFactory.saveResponse(String.format("Supplier save successfully with id {}", supplier.getId()));
        } catch (Exception ex) {
            log.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    @GetMapping("/get-all-with-pagination")
    @PreAuthorize("hasRole('ROLE_MANAGE_PATHOLOGY')")
    public ResponseEntity<?> getAllWithPagination(@RequestParam(defaultValue = "0") Integer page,
                                                  @RequestParam(defaultValue = "10") Integer size) {
        try {
            return responseFactory.getResponse(supplierService.getAllWithPagination(page, size));
        } catch (Exception ex) {
            log.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    @GetMapping("/get-all-without-pagination")
    @PreAuthorize("hasRole('ROLE_MANAGE_PATHOLOGY')")
    public ResponseEntity<?> getAllWithoutPagination() {
        try {
            return supplierService.getAllWithoutPagination();
        } catch (Exception ex) {
            log.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    @DeleteMapping("/delete-supplier/{supplierId}")
    @PreAuthorize("hasRole('ROLE_MANAGE_PATHOLOGY')")
    public ResponseEntity<?> deleteSupplier(@PathVariable("supplierId") Long supplierId) {
        try {
            return responseFactory.getResponse(supplierService.deleteSupplier(supplierId));
        } catch (Exception ex) {
            log.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }
}
