package com.egen.hsms.opd.controller;

import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.PathologyItemDto;
import com.egen.hsms.opd.service.PathologyService;

import lombok.extern.slf4j.Slf4j;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

import static com.egen.hsms.opd.util.StaticData.ERROR;
import static com.egen.hsms.opd.util.StaticData.LOGGER_GET_ALL_DATA;

@RestController
@RequestMapping("/v1/opd")
public class PathologyItemController {
	
    private static final Logger logger = LoggerFactory.getLogger(PathologyItemController.class);//use @Slf4j for clean code
    private static final String ERROR_MESSAGE = "PathologyItem Logger error";
    private final ApiResponseEntityFactory responseFactory;
    private final PathologyService pathologyService;

    @Autowired
    public PathologyItemController(PathologyService pathologyService, ApiResponseEntityFactory responseFactory) {
        this.pathologyService = pathologyService;
        this.responseFactory = responseFactory;
    }

    @PostMapping("/save")
    public ResponseEntity<?> save(@RequestBody PathologyItemDto pathologyItemDto) {//where is @valid
        try {
            return pathologyService.save(pathologyItemDto);
        } catch (Exception ex) {
            logger.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    @PutMapping("/update")
    public ResponseEntity<?> update(@RequestBody PathologyItemDto pathologyItemDto) {//where is @valid
        try {
            return pathologyService.update(pathologyItemDto);
        } catch (Exception ex) {
            logger.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    @GetMapping("/get-all")
    public ResponseEntity<?> getAll(@RequestParam(defaultValue = "0") Integer page,
                                    @RequestParam(defaultValue = "10") Integer size) {
        try {
            return responseFactory.getResponse(pathologyService.getAll(page, size));
        } catch (Exception ex) {
            logger.error(LOGGER_GET_ALL_DATA, ex.getMessage());
            return responseFactory.errorResponse(ERROR, ex);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") String id) {
        try {
            return pathologyService.delete(id);
        } catch (Exception ex) {
            logger.error(LOGGER_GET_ALL_DATA, ex.getMessage());
            return responseFactory.errorResponse(ERROR, ex);
        }
    }

    @PostMapping("/search-pathology-item")
    public ResponseEntity<?> searchAll(@RequestBody Map<String, String> dMap) {
        try {
            return responseFactory.getResponse(pathologyService.search(dMap));
        } catch (Exception ex) {
            logger.error(LOGGER_GET_ALL_DATA, ex.getMessage());
            return responseFactory.errorResponse(ERROR, ex);
        }
    }

}
