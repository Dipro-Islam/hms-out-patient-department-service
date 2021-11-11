package com.egen.hsms.opd.controller;

import com.egen.hsms.annotation.ApiSetupController;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.SGCItemTypeDTO;
import com.egen.hsms.opd.service.SGCItemTypeService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import javax.validation.Valid;
import static com.egen.hsms.opd.util.StaticData.*;

@ApiSetupController
@Slf4j
public class SGCItemTypeController {

    //Logger logger = LoggerFactory.getLogger(SGCItemTypeController.class);

    private final SGCItemTypeService itemTypeService;
    private final ApiResponseEntityFactory apiResponse;

    public SGCItemTypeController(SGCItemTypeService itemTypeService,
                                 ApiResponseEntityFactory apiResponse) {
        this.itemTypeService = itemTypeService;
        this.apiResponse = apiResponse;
    }

    @PostMapping("/save")
    @PreAuthorize("hasRole('ROLE_MANAGE_PATHOLOGY')")
    public ResponseEntity<Object> save(@Valid @RequestBody SGCItemTypeDTO itemTypeDTO) {

        try {
            itemTypeService.saveSGCItemType(itemTypeDTO);

            return apiResponse.saveResponse(SGC_SAVE_MESSAGE);
        } catch (Exception e) {
            log.error(SGC_SAVE_ERROR_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }
    }


    @PutMapping("/update")
    @PreAuthorize("hasRole('ROLE_MANAGE_PATHOLOGY')")
    public ResponseEntity<Object> update(@Valid @RequestBody SGCItemTypeDTO itemTypeDTO) {

        try {
            itemTypeService.updateItemType(itemTypeDTO);

            return apiResponse.updateResponse(SGC_UPDATE_MESSAGE);
        } catch (Exception e) {
            log.error(SGC_ERROR_UPDATE_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }
    }


    @GetMapping("/by/{id}")
    @PreAuthorize("hasRole('ROLE_MANAGE_PATHOLOGY')")
    public ResponseEntity<Object> getById(@PathVariable("id") Long id) {

        try {
            SGCItemTypeDTO itemType = itemTypeService.getById(id);
            return apiResponse.getResponse(itemType);
        } catch (Exception e) {
            log.error(SGC_RETRIEVE_ERROR_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }
    }


    @GetMapping("/all")
    @PreAuthorize("hasRole('ROLE_MANAGE_PATHOLOGY')")
    public ResponseEntity<Object> getAll(@RequestParam int page, @RequestParam int size) {

        try {
            Page<SGCItemTypeDTO> itemTypeList = itemTypeService.getAll(page, size);
            return apiResponse.getResponse(itemTypeList);
        } catch (Exception e) {
            log.error(SGC_ALL_DATA_RETRIEVE_ERROR, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }
    }


    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('ROLE_MANAGE_PATHOLOGY')")
    public ResponseEntity<Object> delete(@PathVariable("id") Long id) {

        try {
            itemTypeService.deleteSGCItemType(id);
            return apiResponse.updateResponse(SGC_DELETE_MESSAGE);
        } catch (Exception e) {
            log.error(SGC_ERROR_DELETE_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }
    }


}
