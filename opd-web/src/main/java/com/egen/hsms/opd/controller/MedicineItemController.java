package com.egen.hsms.opd.controller;


import com.egen.hsms.annotation.ApiSetupController;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.MedicineItemDto;
import com.egen.hsms.opd.entity.PathologyItem;
import com.egen.hsms.opd.service.MedicineItemService;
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
public class MedicineItemController {
    private static final String ERROR_MESSAGE = "Medicine item server error";
    private final MedicineItemService medicineItemService;
    private final ApiResponseEntityFactory responseFactory;


    @PostMapping("/save-update-medicine-item")
    @PreAuthorize("hasRole('ROLE_MANAGE_PHARMACY_ITEM')")
    private ResponseEntity<?> saveOrUpdateMedicineItem(@RequestBody @Valid MedicineItemDto medicineItemDto) {
        try {
            PathologyItem pathologyItem = medicineItemService.saveOrUpdateMedicineItem(medicineItemDto);
            return responseFactory.saveResponse(String.format("Medicine item save successfully with id {}", pathologyItem.getId()));
        } catch (Exception ex) {
            log.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    @GetMapping("/get-medicine-item-with-pagination")
    @PreAuthorize("hasRole('ROLE_MANAGE_PHARMACY_ITEM')")
    public ResponseEntity<?> getMedicineItemWithPagination(@RequestParam(defaultValue = "0") Integer page,
                                                           @RequestParam(defaultValue = "10") Integer size) {
        try {
            return responseFactory.getResponse(medicineItemService.getMedicineItemWithPagination(page, size));
        } catch (Exception ex) {
            log.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }


}