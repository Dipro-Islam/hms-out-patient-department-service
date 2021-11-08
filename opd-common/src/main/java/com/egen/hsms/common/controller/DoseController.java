package com.egen.hsms.common.controller;


import com.egen.hsms.annotation.ApiController;
import com.egen.hsms.common.dto.DoseDto;
import com.egen.hsms.common.entity.Dose;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.common.service.DoseService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@ApiController
@Slf4j
public class DoseController {

    private final ApiResponseEntityFactory responseFactory;
    private final DoseService doseService;

    public DoseController(ApiResponseEntityFactory responseFactory, DoseService doseService) {
        this.responseFactory = responseFactory;
        this.doseService = doseService;
    }

    @PostMapping("/setup/dose")
    public ResponseEntity<?> saveOrUpdate(@Valid @RequestBody DoseDto doseDto) {

        try {
            Dose dose = doseService.saveOrUpdate(doseDto);
            return responseFactory.saveResponse(String.format("Dose save/update successfully with id {}", dose.getId()));
        } catch (Exception e) {
            log.error("Error in dose {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @GetMapping("/setup/dose/get-all-with-pagination")
    public ResponseEntity<?> getAll(@RequestParam(defaultValue = "0") Integer page,
                                    @RequestParam(defaultValue = "10") Integer size) {

        try {
            return responseFactory.getResponse(doseService.getAllDoseWithPagination(page,size));
        } catch (Exception e) {
            log.error("Error {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @GetMapping("/setup/dose/get-all-without-pagination")
    public ResponseEntity<?> getAll() {

        try {
            return responseFactory.getResponse(doseService.getAllDoseWithoutPagination());
        } catch (Exception e) {
            log.error("Error {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

//    @GetMapping("/setup/dose/{id}")
//    public ResponseEntity<?> getById(@PathVariable("id") Long id){
//
//        try {
//            DoseDto doseDto =doseService.getDoseById(id);
//            return responseFactory.getResponse(doseDto);
//        }catch (Exception e) {
//            log.error("Error in dose {}", e.getMessage());
//            return responseFactory.errorResponse("Error", e);
//        }
//
//    }

    @DeleteMapping("/setup/dose/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Long id){

        try {
            doseService.deleteDose(id);
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        }catch (Exception e) {
            log.error("Error in dose delete {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }







}
