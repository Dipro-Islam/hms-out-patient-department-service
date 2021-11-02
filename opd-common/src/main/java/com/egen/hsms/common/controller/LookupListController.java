package com.egen.hsms.common.controller;

import com.egen.hsms.annotation.ApiController;
import com.egen.hsms.common.dto.LookupListDto;
import com.egen.hsms.common.entity.LookupSetupView;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.common.service.LookupListService;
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
public class LookupListController {

    private static final Logger logger = LoggerFactory.getLogger(LookupListController.class);

    private final LookupListService lookupListService;
    private final ApiResponseEntityFactory responseFactory;

    @Autowired
    public LookupListController(LookupListService lookupListService,
                                ApiResponseEntityFactory responseFactory) {
        this.lookupListService = lookupListService;
        this.responseFactory = responseFactory;
    }


    @PostMapping("/setup/lookuplist")
    @PreAuthorize("hasAnyRole('MANAGE_LOOKUP')")
    public ResponseEntity<?> save(@Valid @RequestBody LookupListDto lookupListDto) {

        try {
            lookupListService.saveLookupList(lookupListDto);
            return responseFactory.saveResponse("lookup list save success");
        } catch (Exception e) {
            logger.error("Error in LookupList {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @GetMapping("/setup/lookuplist/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {

        try {
            LookupListDto lookupListDto = lookupListService.getLookupListById(id);
            return responseFactory.getResponse(lookupListDto);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in LookupList {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @PutMapping("/setup/lookuplist/{id}")
    @PreAuthorize("hasAnyRole('MANAGE_LOOKUP')")
    public ResponseEntity<?> update(@PathVariable("id") Long id,
                                    @Valid @RequestBody LookupListDto lookupListDto) {
        try {
            lookupListService.updateLookupList(id, lookupListDto);
            return responseFactory.success("Successfully Updated", HttpStatus.OK);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in LookupList {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @DeleteMapping("/setup/lookuplist/{id}")
    @PreAuthorize("hasAnyRole('MANAGE_LOOKUP')")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {

        try {
            lookupListService.changeLookupListStatus(id);
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in LookupList {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @GetMapping("/setup/lookuplist-active/all")
    public ResponseEntity<?> getList() {

        try {
            List<LookupListDto> lookupList = lookupListService.getAllActiveLookupList();
            return responseFactory.getResponse(lookupList);
        } catch (Exception e) {
            logger.error("Error in LookupList {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @GetMapping("/setup/lookuplist")
    public ResponseEntity<?> getLookupList(@RequestParam(required = false) Integer page,
                                           @RequestParam(required = false) Integer size) {

        try {
            if(Objects.nonNull(page)) {
                Page<LookupSetupView> lookupList = lookupListService
                        .getActiveLookupList(page, size);
                return responseFactory.getResponse(lookupList);
            } else {
                List<LookupListDto> lookupList = lookupListService.getAllActiveLookupList();
                return responseFactory.getResponse(lookupList);
            }
        } catch (Exception e) {
            logger.error("Error in LookupList {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @PostMapping("/setup/lookuplist/uids")
    public ResponseEntity<?> getListByLookupUidList(@RequestBody List<String> uidList) {

        try {
            return responseFactory.getResponse(lookupListService
                    .getLookupListByUidList(uidList));
        } catch (Exception e) {
            logger.error("Error in LookupList {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @GetMapping("/setup/lookuplist/parent/{parentId}")
    public ResponseEntity<?> getListByParentId(@PathVariable("parentId") Long parentId) {

        try {
            return responseFactory.getResponse(lookupListService
                    .getLookupListByParentId(parentId));
        } catch (Exception e) {
            logger.error("Error in LookupList {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


}
