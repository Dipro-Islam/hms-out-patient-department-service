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
            return pathologyService.save(pathologyItemDto);
        } catch (Exception ex) {
            logger.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    @PutMapping("/update")
    public ResponseEntity<?> update(@RequestBody PathologyItemDto pathologyItemDto) {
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
            List<PathologyItemDto> pathologyItemDtoList = pathologyService.getAll(page, size);
            return responseFactory.getResponse(pathologyItemDtoList);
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

}
