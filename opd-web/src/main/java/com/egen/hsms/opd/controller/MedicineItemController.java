package com.egen.hsms.opd.controller;


import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.MedicineItemDto;
import com.egen.hsms.opd.entity.PathologyItem;
import com.egen.hsms.opd.service.MedicineItemService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/v1/opd")
public class MedicineItemController {
    private static final String ERROR_MESSAGE = "Medicine item server error";
    private final MedicineItemService medicineItemService;
    private final ApiResponseEntityFactory responseFactory;


    @PostMapping("/save-medicine-item")
    private ResponseEntity<?> saveMedicineItem(@RequestBody @Valid MedicineItemDto medicineItemDto) {
        try {
            PathologyItem pathologyItem = medicineItemService.saveMedicineItem(medicineItemDto);
            return responseFactory.saveResponse(String.format("Medicine item save successfully with id {}", pathologyItem.getId()));
        } catch (Exception ex) {
            log.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }


}