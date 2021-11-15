package com.egen.hsms.common.controller;

import com.egen.hsms.annotation.ApiController;
import com.egen.hsms.common.dto.PackDoseDto;
import com.egen.hsms.common.entity.PackDose;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.common.service.PackDoseService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import javax.validation.Valid;

@ApiController
@Slf4j
public class PackDoseController {

    private final ApiResponseEntityFactory responseFactory;
    private final PackDoseService packDoseService;

    public PackDoseController(ApiResponseEntityFactory responseFactory, PackDoseService packDoseService) {
        this.responseFactory = responseFactory;
        this.packDoseService = packDoseService;
    }

    @PostMapping("/setup/pack-dose")
    public ResponseEntity<?> saveOrUpdate(@Valid @RequestBody PackDoseDto packDoseDto) {

        try {
            PackDose packDose = packDoseService.saveOrUpdate(packDoseDto);
            return responseFactory.saveResponse(String.format("PackDose save/update successfully with id {}", packDose.getId()));
        } catch (Exception e) {
            log.error("Error in packdose {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @GetMapping("/setup/pack-dose/get-all-with-pagination")
    public ResponseEntity<?> getAll(@RequestParam(defaultValue = "0") Integer page,
                                    @RequestParam(defaultValue = "10") Integer size) {

        try {
            return responseFactory.getResponse(packDoseService.getAllPackDoseWithPagination(page, size));
        } catch (Exception e) {
            log.error("Error {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @GetMapping("/setup/pack-dose/get-all-without-pagination")
    public ResponseEntity<?> getAll() {

        try {
            return responseFactory.getResponse(packDoseService.getAllPackDoseWithoutPagination());
        } catch (Exception e) {
            log.error("Error {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @GetMapping("/setup/pack-dose/search-by-packtype-id")
    public ResponseEntity<?> getPackDoseListByPacktypeId(@RequestParam(defaultValue = "0") Integer page,
                                                         @RequestParam(defaultValue = "10") Integer size,
                                                         @RequestParam Long id) {

        try {
            return responseFactory.getResponse(packDoseService.getPackDoseByPackTypeId(id, page, size));
        } catch (Exception e) {
            log.error("Error {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }


}
