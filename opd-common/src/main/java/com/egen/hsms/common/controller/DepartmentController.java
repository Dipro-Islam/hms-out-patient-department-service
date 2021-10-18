package com.egen.hsms.common.controller;

import com.egen.hsms.annotation.ApiController;
import com.egen.hsms.common.dto.DepartmentDto;
import com.egen.hsms.common.entity.Department;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.common.service.DepartmentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Objects;


@ApiController
public class DepartmentController {

    private static final Logger logger = LoggerFactory.getLogger(DepartmentController.class);
    private final ApiResponseEntityFactory responseFactory;
    private final DepartmentService departmentService;

    @Autowired
    public DepartmentController(ApiResponseEntityFactory responseFactory,
                                DepartmentService departmentService) {
        this.responseFactory = responseFactory;
        this.departmentService = departmentService;
    }

    @PostMapping("/setup/department")
    @PreAuthorize("hasAnyRole('MANAGE_SERVICE_UNIT')")
    public ResponseEntity<?> save(@Valid @RequestBody DepartmentDto departmentDto) {

//        try {
//            departmentService.createNewDepartment(departmentDto);
//            return responseFactory.saveResponse("department save success");
//        } catch (NotFoundException e) {
//            logger.warn("{}", e.getMessage());
//            return responseFactory.notFound(e.getMessage());
//        } catch (Exception e) {
//            logger.error("Error in department {}", e.getMessage());
//            return responseFactory.errorResponse("Error", e);
//        }
        return null;
    }


    @GetMapping("/setup/department/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {

        try {
            DepartmentDto departmentDto = departmentService.getDepartmentById(id);
            return responseFactory.getResponse(departmentDto);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in department {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @PutMapping("/setup/department/{id}")
    @PreAuthorize("hasAnyRole('MANAGE_SERVICE_UNIT')")
    public ResponseEntity<?> update(@PathVariable("id") Long id,
                                    @Valid @RequestBody DepartmentDto departmentDto) {
        return null;
//        try {
//            departmentService.updateDepartment(id, departmentDto);
//            return responseFactory.success("Successfully Updated", HttpStatus.OK);
//        } catch (NotFoundException e) {
//            logger.warn("{}", e.getMessage());
//            return responseFactory.notFound(e.getMessage());
//        } catch (Exception e) {
//            logger.error("Error in department {}", e.getMessage());
//            return responseFactory.errorResponse("Error", e);
//        }

    }


    @DeleteMapping("/setup/department/{id}")
    @PreAuthorize("hasAnyRole('MANAGE_SERVICE_UNIT')")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {

        try {
            departmentService.changeDepartmentStatus(id);
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in department {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @GetMapping("/setup/department/all")
    public ResponseEntity<?> getAll() {

        try {
            return responseFactory.getResponse(departmentService.findAll());
        } catch (Exception e) {
            logger.error("Error in department {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @GetMapping("/setup/departments")
    public ResponseEntity<?> getAllActiveDepartment(@RequestParam(required = false) Integer page,
                                                    @RequestParam(required = false) Integer size) {

        try {

            if (Objects.nonNull(page)) {
                Page<Department> serviceUnits = departmentService.getServiceUnitList(page, size);
                return responseFactory.getResponse(serviceUnits);
            } else {
                List<DepartmentDto> departmentDtoList = departmentService.getAllActiveDepartment();
                return responseFactory.getResponse(departmentDtoList);
            }

        } catch (Exception e) {
            logger.error("Error in lookup setup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

}
