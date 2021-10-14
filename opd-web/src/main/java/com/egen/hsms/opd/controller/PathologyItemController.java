package com.egen.hsms.opd.controller;

import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.PathologyItemDto;
import com.egen.hsms.opd.service.PathologyService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.egen.hsms.opd.util.StaticData.ERROR;
import static com.egen.hsms.opd.util.StaticData.LOGGER_GET_ALL_DATA;

@RestController
@RequestMapping("/v1/opd")
public class PathologyItemController {
    private static final Logger logger = LoggerFactory.getLogger(PathologyItemController.class);
    private static final String ERROR_MESSAGE = "Logger error";
    private final ApiResponseEntityFactory responseFactory;
    private final PathologyService pathologyService;

    @Autowired
    public PathologyItemController(PathologyService pathologyService, ApiResponseEntityFactory responseFactory) {
        this.pathologyService = pathologyService;
        this.responseFactory = responseFactory;
    }

    @PostMapping("/save")
    public ResponseEntity<?> save(@RequestBody PathologyItemDto pathologyItemDto) {
        try {
            String successMessage = pathologyService.save(pathologyItemDto);
            return responseFactory.saveResponse(successMessage);
        } catch (Exception ex) {
            logger.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    @PutMapping("/update")
    public ResponseEntity<?> update() {
        return null;
    }

    @GetMapping("/get-all")
    public ResponseEntity<?> getAll() {
        try {
            List<PathologyItemDto> pathologyItemDtoList = pathologyService.getAll();
            return responseFactory.getResponse(pathologyItemDtoList);
        } catch (Exception e) {
            logger.error(LOGGER_GET_ALL_DATA, e.getMessage());
            return responseFactory.errorResponse(ERROR, e);
        }
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> delete() {
        return null;
    }
}
