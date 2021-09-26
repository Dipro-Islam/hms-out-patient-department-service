package com.egen.hsms.common.controller;

import com.egen.hsms.annotation.ApiController;
import com.egen.hsms.common.dto.PersonDto;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.common.service.PersonService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@ApiController
public class EmployeeController {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);


    private final PersonService personService;
    private final ApiResponseEntityFactory responseFactory;

    @Autowired
    public EmployeeController(PersonService personService,
                              ApiResponseEntityFactory responseFactory) {
        this.personService = personService;
        this.responseFactory = responseFactory;
    }


    @PostMapping("/setup/employee")
    public ResponseEntity<?> save(@Valid @RequestBody PersonDto personDto) {

        try {
            personService.createPerson(personDto);
            return responseFactory.saveResponse("employee save success");
        } catch (Exception e) {
            logger.error("Error in employee save {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }


    @GetMapping("/setup/employee/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {

        try {
            PersonDto personDto = personService.getPersonById(id);
            return responseFactory.getResponse(personDto);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in getting employee info by id {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @PutMapping("/setup/employee/{id}")
    public ResponseEntity<?> update(@PathVariable("id") Long id,
                                    @Valid @RequestBody PersonDto personDto) {

        try {
            personService.updatePerson(id, personDto);
            return responseFactory.success("Successfully Updated", HttpStatus.OK);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in employee update {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @DeleteMapping("/setup/employee/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {

        try {
            personService.changePersonStatus(id);
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in employee delete {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @GetMapping("/setup/employee-active/all")
    public ResponseEntity<?> getAllActiveEmployee() {

        try {
            List<PersonDto> personDtoList = personService.getAllActiveEmployee();
            return responseFactory.getResponse(personDtoList);
        }  catch (Exception e) {
            logger.error("Error in getting active employee list {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }
}
