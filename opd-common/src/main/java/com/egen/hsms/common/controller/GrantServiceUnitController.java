package com.egen.hsms.common.controller;

import com.egen.hsms.annotation.ApiController;
import com.egen.hsms.common.dto.GrantServiceUnitDto;
import com.egen.hsms.common.entity.GrantServiceUnit;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.common.service.GrantServiceUnitService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Objects;

@ApiController
public class GrantServiceUnitController {


    private static final Logger logger = LoggerFactory.getLogger(GrantServiceUnitController.class);

    private final GrantServiceUnitService grantServiceUnitService;
    private final ApiResponseEntityFactory responseFactory;

    @Autowired
    public GrantServiceUnitController(GrantServiceUnitService grantServiceUnitService,
                                      ApiResponseEntityFactory responseFactory) {
        this.grantServiceUnitService = grantServiceUnitService;
        this.responseFactory = responseFactory;
    }


    @PostMapping("/setup/grant-service-unit")
    public ResponseEntity<?> save(@Valid @RequestBody GrantServiceUnitDto grantServiceUnitDto) {

        try {
            grantServiceUnitService.createGrantServiceUnit(grantServiceUnitDto);
            return responseFactory.saveResponse("room save success");
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in grant service unit {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @GetMapping("/setup/grant-service-unit/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {

        try {
            GrantServiceUnitDto grantServiceUnitDto = grantServiceUnitService.getGrantServiceUnitById(id);
            return responseFactory.getResponse(grantServiceUnitDto);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in grant service unit by id {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @PutMapping("/setup/grant-service-unit/{id}")
    public ResponseEntity<?> update(@PathVariable("id") Long id,
                                    @Valid @RequestBody GrantServiceUnitDto grantServiceUnitDto) {

        try {
            grantServiceUnitService.updateServiceUnit(id, grantServiceUnitDto);
            return responseFactory.success("Successfully Updated", HttpStatus.OK);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in grant service unit update {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @DeleteMapping("/setup/grant-service-unit/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {

        try {
            grantServiceUnitService.changeGrantServiceUnitStatus(id);
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in grant service unit delete {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @GetMapping("/setup/grant-service-units")
    public ResponseEntity<?> getActiveList(@RequestParam(required = false) Integer page,
                                           @RequestParam(required = false) Integer size) {

        try {

            if (Objects.nonNull(page)) {
                Page<GrantServiceUnit> grantServiceUnitList = grantServiceUnitService
                        .getAllGrantServiceUnit(page, size);
                return responseFactory.getResponse(grantServiceUnitList);
            } else {
                List<GrantServiceUnitDto> grantServiceUnitDtoList = grantServiceUnitService
                        .getAllGrantServiceUnit();
                return responseFactory.getResponse(grantServiceUnitDtoList);
            }

        } catch (Exception e) {
            logger.error("Error in getting active grant service unit list {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @GetMapping("/setup/grant-service-unit/user/{userId}")
    public ResponseEntity<?> getUserGrantedServiceUnitList(@PathVariable Long userId) {

        try {
            List<GrantServiceUnitDto> grantServiceUnitDtoList = grantServiceUnitService
                    .getAllServiceUnitByUserId(userId);
            return responseFactory.getResponse(grantServiceUnitDtoList);
        } catch (Exception e) {
            logger.error("Error in getting user grant service unit list {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }
}
