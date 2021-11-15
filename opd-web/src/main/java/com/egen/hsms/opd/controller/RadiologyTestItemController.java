package com.egen.hsms.opd.controller;

import com.egen.hsms.annotation.ApiSetupController;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.RadiologyItemResponseDto;
import com.egen.hsms.opd.dto.RadiologyTestItemDTO;
import com.egen.hsms.opd.entity.PathologyItem;
import com.egen.hsms.opd.service.RadiologyTestItemService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

import java.util.List;

import static com.egen.hsms.opd.util.StaticData.*;

@ApiSetupController
@Slf4j
public class RadiologyTestItemController {

    private final RadiologyTestItemService radiologyTestItemService;
    private final ApiResponseEntityFactory apiResponse;

    @Autowired
    public RadiologyTestItemController(RadiologyTestItemService radiologyTestItemService,
                                       ApiResponseEntityFactory apiResponse) {
        this.radiologyTestItemService = radiologyTestItemService;
        this.apiResponse = apiResponse;
    }


    @PostMapping("/item")
    @PreAuthorize("hasRole('ROLE_MANAGE_RADIOLOGY')")
    public ResponseEntity<Object> save(@Valid @RequestBody RadiologyTestItemDTO dto) {

        try {
            PathologyItem pathologyItem = radiologyTestItemService.save(dto);
            return apiResponse.saveResponse(String.format("Pathology saved!", pathologyItem.getId()));
        } catch (Exception e) {

            log.error(RADIOLOGY_SAVE_ERROR, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }
    }

//    @PutMapping("/item")
//    @PreAuthorize("hasRole('ROLE_MANAGE_RADIOLOGY')")
//
//    public ResponseEntity<Object> update(@Valid @RequestBody RadiologyTestItemDTO dto) {
//
//        try {
//            radiologyTestItemService.update(dto);
//            return apiResponse.updateResponse(RADIOLOGY_UPDATE);
//        } catch (Exception e) {
//            log.error(RADIOLOGY_UPDATE_ERROR, e.getMessage());
//            return apiResponse.errorResponse(ERROR, e);
//        }
//    }

    @DeleteMapping("/item/{id}")
    @PreAuthorize("hasRole('ROLE_MANAGE_RADIOLOGY')")
    public ResponseEntity<Object> delete(@PathVariable("id") Long id) {

        try {
            radiologyTestItemService.delete(id);
            return apiResponse.deleteResponse(RADIOLOGY_DELETE);
        } catch (Exception e) {
            log.error(RADIOLOGY_DELETE_ERROR, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }
    }

    @GetMapping("/item/{id}")
    @PreAuthorize("hasRole('ROLE_MANAGE_RADIOLOGY')")
    public ResponseEntity<Object> getById(@PathVariable("id") Long id) {

        try {
            RadiologyTestItemDTO radiologyTestItem = radiologyTestItemService.getById(id);
            return apiResponse.getResponse(radiologyTestItem);
        } catch (Exception e) {

            log.error(RADIOLOGY_DATA_RETRIEVE_ERROR_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }
    }

    @GetMapping("/item")
    @PreAuthorize("hasRole('ROLE_MANAGE_RADIOLOGY')")
    public ResponseEntity<Object> getAll(@RequestParam int page, @RequestParam int size) {

        try {
            Page<RadiologyItemResponseDto> radiologyTestItemList = radiologyTestItemService.getAllRadiologyItem(page, size);
            return apiResponse.getResponse(radiologyTestItemList);
        } catch (Exception e) {

            log.error(RADIOLOGY_DATA_RETRIEVE_ERROR_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }
    }

    @GetMapping("/radiology/item/list")
    @PreAuthorize("hasRole('ROLE_MANAGE_RADIOLOGY')")
    public ResponseEntity<Object> getAll() {

        try {
            List<RadiologyItemResponseDto> radiologyTestItemList = radiologyTestItemService.getAllRadiologyItem();
            return apiResponse.getResponse(radiologyTestItemList);
        } catch (Exception e) {

            log.error(RADIOLOGY_DATA_RETRIEVE_ERROR_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }

    }



}
