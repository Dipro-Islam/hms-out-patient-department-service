package com.egen.hsms.opd.controller;

import com.egen.hsms.annotation.ApiController;
import com.egen.hsms.common.dto.LookupListDto;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.PrescriptionLookupListDto;
import com.egen.hsms.opd.entity.PrescriptionLookupList;
import com.egen.hsms.opd.service.PrescriptionLookupListService;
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
public class PrescriptionLookupListController {

    private static final Logger logger = LoggerFactory.getLogger(PrescriptionLookupListController.class);

    private final PrescriptionLookupListService prescriptionLookupListService;
    private final ApiResponseEntityFactory responseFactory;

    @Autowired
    public PrescriptionLookupListController(PrescriptionLookupListService prescriptionLookupListService,
                                            ApiResponseEntityFactory responseFactory) {
        this.prescriptionLookupListService = prescriptionLookupListService;
        this.responseFactory = responseFactory;
    }


    @PostMapping("/setup/preslookuplist")
    @PreAuthorize("hasRole('ROLE_MANAGE_LOOKUP')")
    public ResponseEntity<?> save(@Valid @RequestBody PrescriptionLookupListDto prescriptionLookupListDto) {

        try {
            prescriptionLookupListService.saveLookupList(prescriptionLookupListDto);
            return responseFactory.saveResponse("lookup list save success");
        } catch (Exception e) {
            logger.error("Error in PresLookupList {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @GetMapping("/setup/preslookuplist/{id}")
    @PreAuthorize("hasRole('ROLE_MANAGE_LOOKUP')")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {

        try {
            PrescriptionLookupListDto prescriptionLookupListDto = prescriptionLookupListService.getLookupListById(id);
            return responseFactory.getResponse(prescriptionLookupListDto);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in PresLookupList {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @PutMapping("/setup/preslookuplist/{id}")
    @PreAuthorize("hasRole('ROLE_MANAGE_LOOKUP')")
    public ResponseEntity<?> update(@PathVariable("id") Long id,
                                    @Valid @RequestBody LookupListDto lookupListDto) {
        try {
            prescriptionLookupListService.updateLookupList(id, lookupListDto);
            return responseFactory.success("Successfully Updated", HttpStatus.OK);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in PresLookupList {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @DeleteMapping("/setup/preslookuplist/{id}")
    @PreAuthorize("hasRole('ROLE_MANAGE_LOOKUP')")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {

        try {
            prescriptionLookupListService.changeLookupListStatus(id);
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in PresLookupList {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @GetMapping("/setup/preslookuplist-active/all")
    @PreAuthorize("hasRole('ROLE_MANAGE_LOOKUP')")
    public ResponseEntity<?> getList() {

        try {
            List<PrescriptionLookupListDto> lookupList = prescriptionLookupListService.getAllActiveLookupList();
            return responseFactory.getResponse(lookupList);
        } catch (Exception e) {
            logger.error("Error in PresLookupList {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @GetMapping("/setup/preslookuplist")
    @PreAuthorize("hasRole('ROLE_MANAGE_LOOKUP')")
    public ResponseEntity<?> getLookupList(@RequestParam(required = false) String searchTerm,
                                           @RequestParam(required = false) Integer page,
                                           @RequestParam(required = false) Integer size) {

        try {
            if (Objects.nonNull(page)) {
                Page<PrescriptionLookupList> lookupList = prescriptionLookupListService
                        .getActiveLookupList(searchTerm, page, size);
                return responseFactory.getResponse(lookupList);
            } else {
                List<PrescriptionLookupListDto> lookupList = prescriptionLookupListService.getAllActiveLookupList();
                return responseFactory.getResponse(lookupList);
            }
        } catch (Exception e) {
            logger.error("Error in PresLookupList {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @PostMapping("/setup/preslookuplist/uids")
    @PreAuthorize("hasRole('ROLE_MANAGE_LOOKUP')")
    public ResponseEntity<?> getListByLookupUidList(@RequestBody List<String> uidList) {

        try {
            return responseFactory.getResponse(prescriptionLookupListService
                    .getLookupListByUidList(uidList));
        } catch (Exception e) {
            logger.error("Error in PresLookupList {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @GetMapping("/setup/preslookuplist/parent/{parentId}")
    @PreAuthorize("hasRole('ROLE_MANAGE_LOOKUP')")
    public ResponseEntity<?> getListByParentId(@PathVariable("parentId") Long parentId) {

        try {
            return responseFactory.getResponse(prescriptionLookupListService
                    .getLookupListByParentId(parentId));
        } catch (Exception e) {
            logger.error("Error in PresLookupList {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @GetMapping("/setup/find-by-lookup-uid")
    @PreAuthorize("hasRole('ROLE_MANAGE_LOOKUP')")
    public ResponseEntity<?> findByLookupUid() {
        try {
            return prescriptionLookupListService.findByLookupUid();
        } catch (Exception ex) {
            logger.error("Error in PresLookupList {}", ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }
}
