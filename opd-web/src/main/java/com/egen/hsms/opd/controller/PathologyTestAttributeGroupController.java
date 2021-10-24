package com.egen.hsms.opd.controller;


import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.PathologyTestAttributeGroupDto;
import com.egen.hsms.opd.service.PathologyTestAttributeGroupService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("v1/opd")
public class PathologyTestAttributeGroupController {
    private static final Logger logger = LoggerFactory.getLogger(PathologyItemController.class);
    private static final String ERROR_MESSAGE = "Logger error";
    private final ApiResponseEntityFactory responseFactory;
    private final PathologyTestAttributeGroupService pathologyTestAttributeGroupService;

    @Autowired
    public PathologyTestAttributeGroupController(ApiResponseEntityFactory responseFactory, PathologyTestAttributeGroupService pathologyTestAttributeGroupService) {
        this.responseFactory = responseFactory;
        this.pathologyTestAttributeGroupService = pathologyTestAttributeGroupService;
    }

    @PostMapping("/save-or-update")
    public ResponseEntity<?> saveOrUpdate(@RequestBody PathologyTestAttributeGroupDto pathologyTestAttributeGroupDto) {
        try {
            return responseFactory.getResponse(pathologyTestAttributeGroupService.saveOrUpdate(pathologyTestAttributeGroupDto));
        } catch (Exception ex) {
            logger.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    @GetMapping("/get-all-pathology_group")
    public ResponseEntity<?> getAllPathologyGroup() {
        try {
            return responseFactory.getResponse(pathologyTestAttributeGroupService.getAll());
        } catch (Exception ex) {
            logger.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }
}
