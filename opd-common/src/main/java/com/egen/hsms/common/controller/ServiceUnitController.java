package com.egen.hsms.common.controller;

import com.egen.hsms.common.dto.ServiceUnitDto;
import com.egen.hsms.common.entity.ServiceUnit;
import com.egen.hsms.common.exception.NotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.egen.hsms.annotation.ApiController;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.common.service.ServiceUnitService;

import javax.validation.Valid;
import java.util.List;
import java.util.Objects;


@ApiController
public class ServiceUnitController {

    private static final Logger logger = LoggerFactory.getLogger(ServiceUnitController.class);
    private final ApiResponseEntityFactory responseFactory;
    private final ServiceUnitService serviceUnitService;

    @Autowired
    public ServiceUnitController(ApiResponseEntityFactory responseFactory,
                                 ServiceUnitService serviceUnitService) {
        this.responseFactory = responseFactory;
        this.serviceUnitService = serviceUnitService;
    }

    @PostMapping("/setup/service-unit")
    public ResponseEntity<?> save(@Valid @RequestBody ServiceUnitDto serviceUnitDto) {

        try {
            serviceUnitService.createNewServiceUnit(serviceUnitDto);
            return responseFactory.saveResponse("service unit save success");
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in service unit {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }


    @GetMapping("/setup/service-unit/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {

        try {
            ServiceUnitDto serviceUnitDto = serviceUnitService.getServiceUnitById(id);
            return responseFactory.getResponse(serviceUnitDto);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in service unit {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @PutMapping("/setup/service-unit/{id}")
    public ResponseEntity<?> update(@PathVariable("id") Long id,
                                    @Valid @RequestBody ServiceUnitDto serviceUnitDto) {

        try {
            serviceUnitService.updateServiceUnit(id, serviceUnitDto);
            return responseFactory.success("Successfully Updated", HttpStatus.OK);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in service unit {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @DeleteMapping("/setup/service-unit/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {

        try {
            serviceUnitService.changeServiceUnitStatus(id);
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in service unit {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @GetMapping("/setup/service-unit/all")
    public ResponseEntity<?> getAll() {

        try {
            return responseFactory.getResponse(serviceUnitService.findAll());
        } catch (Exception e) {
            logger.error("Error in lookup setup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @GetMapping("/setup/service-units")
    public ResponseEntity<?> getAllActiveServiceUnitList(@RequestParam(required = false) Integer page,
                                                         @RequestParam(required = false) Integer size) {

        try {
            if(Objects.nonNull(page)) {
                Page<ServiceUnit> serviceUnits = serviceUnitService.getAllActiveServiceUnit(page, size);
                return responseFactory.getResponse(serviceUnits);
            } else {
                List<ServiceUnitDto> serviceUnitDtoList = serviceUnitService.getAllActiveServiceUnit();
                return responseFactory.getResponse(serviceUnitDtoList);
            }

        } catch (Exception e) {
            logger.error("Error in lookup setup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

}
