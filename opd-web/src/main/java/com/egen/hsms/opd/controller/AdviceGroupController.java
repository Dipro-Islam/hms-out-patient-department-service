package com.egen.hsms.opd.controller;

import com.egen.hsms.annotation.ApiController;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.AdviceGroupDto;
import com.egen.hsms.opd.dto.AdviceGroupSearchDTO;
import com.egen.hsms.opd.dto.BedSearchDTO;
import com.egen.hsms.opd.entity.Bed;
import com.egen.hsms.opd.entity.QBed;
import com.egen.hsms.opd.service.AdviceGroupService;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;

@ApiController
public class AdviceGroupController {

    private static final Logger logger = LoggerFactory.getLogger(PrescriptionLookupController.class);

    private final AdviceGroupService adviceGroupService;
    private final ApiResponseEntityFactory responseFactory;

    @Autowired
    public AdviceGroupController(AdviceGroupService adviceGroupService,
                                        ApiResponseEntityFactory responseFactory) {
        this.adviceGroupService = adviceGroupService;
        this.responseFactory = responseFactory;
    }

    @PostMapping("/setup/advicegroup")
    public ResponseEntity<?> save(@Valid @RequestBody AdviceGroupDto adviceGroupDto) {

        try {
            adviceGroupService.saveAdviceGroup(adviceGroupDto);
            return responseFactory.saveResponse("adviceGroup save success");
        } catch (Exception e) {
            logger.error("Error in adviceGroup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @GetMapping("/setup/advicegroup/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {

        try {
            AdviceGroupDto adviceGroupDto = adviceGroupService.getAdviceGroupById(id);
            return responseFactory.getResponse(adviceGroupDto);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in adviceGroup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @PutMapping("/setup/advicegroup/{id}")
    public ResponseEntity<?> update(@PathVariable("id") Long id,
                                    @Valid @RequestBody AdviceGroupDto adviceGroupDto) {

        try {
            adviceGroupService.updateAdviceGroup(id, adviceGroupDto);
            return responseFactory.success("Successfully Updated", HttpStatus.OK);
        } catch (Exception e) {
            logger.error("Error in adviceGroup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }


    @DeleteMapping("/setup/advicegroup/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {
        try {
            adviceGroupService.changeAdviceGroupStatus(id);
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (Exception e) {
            logger.error("Error in adviceGroup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }


    @GetMapping("/setup/advicegroup-active/all")
    public ResponseEntity<?> getAllActive() {
        try {
            return responseFactory.getResponse(adviceGroupService.findAllActiveAdviceGroup());
        } catch (Exception e) {
            logger.error("Error in adviceGroup setup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }


    @GetMapping("/setup/advicegroup-active")
    public ResponseEntity<?> getAllActive(@RequestParam(required = false) Integer page,
                                          @RequestParam(required = false) Integer size) {

        try {
            if (Objects.nonNull(page)) {
                return responseFactory.getResponse(adviceGroupService.getAllActiveAdviceGroup(page, size));
            } else {
                return responseFactory.getResponse(adviceGroupService.findAllActiveAdviceGroup());
            }
        } catch (Exception e) {
            logger.error("Error in adviceGroup setup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @PostMapping("/setup/advicegroup/search")
    public ResponseEntity<?> searchAdviceGroupList(@RequestBody AdviceGroupSearchDTO adviceGroupSearchDTO) {

        try {
            logger.info("searching adviceGroup {} ", adviceGroupSearchDTO);

            return responseFactory.getResponse(adviceGroupService.searchAdviceGroupList(adviceGroupSearchDTO));
        } catch (Exception e) {
            logger.error("Error in AdviceGroup search {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }
}
