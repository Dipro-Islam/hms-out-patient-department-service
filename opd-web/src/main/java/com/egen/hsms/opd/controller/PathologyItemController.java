package com.egen.hsms.opd.controller;

import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.PathologyItemDto;
import com.egen.hsms.opd.entity.PathologyItem;
import com.egen.hsms.opd.service.PathologyService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import javax.validation.Valid;

import static com.egen.hsms.opd.util.StaticData.ERROR;
import static com.egen.hsms.opd.util.StaticData.LOGGER_GET_ALL_DATA;

@RestController
@RequestMapping("/v1/opd")//this is not opd this is lab setup
@Slf4j
public class PathologyItemController {

    private static final String ERROR_MESSAGE = "Pathology item Logger error";
    private final ApiResponseEntityFactory responseFactory;
    private final PathologyService pathologyService;

    @Autowired
    public PathologyItemController(PathologyService pathologyService, ApiResponseEntityFactory responseFactory) {
        this.pathologyService = pathologyService;
        this.responseFactory = responseFactory;
    }

    @PostMapping("/save")
    @PreAuthorize("hasRole('ROLE_MANAGE_PATHOLOGY')")
    public ResponseEntity<?> save(@RequestBody @Valid PathologyItemDto pathologyItemDto) {
        try {
            PathologyItem pathologyItem = pathologyService.save(pathologyItemDto);
            return responseFactory.saveResponse(String.format("Pathology item save successfully with id {}", pathologyItem.getId()));
        } catch (Exception ex) {
            log.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    @PutMapping("/update")
    @PreAuthorize("hasRole('ROLE_MANAGE_PATHOLOGY')")
    public ResponseEntity<?> update(@RequestBody @Valid PathologyItemDto pathologyItemDto) {//where is @valid
        try {
            PathologyItem pathologyItem = pathologyService.update(pathologyItemDto);
            return responseFactory.updateResponse(String.format("Pathology item update successfully with id {}", pathologyItem.getId()));
        } catch (Exception ex) {
            log.error(ERROR_MESSAGE, ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    @GetMapping("/get-all")
    @PreAuthorize("hasRole('ROLE_MANAGE_PATHOLOGY')")
    public ResponseEntity<?> getAll(@RequestParam(defaultValue = "0") Integer page,
                                    @RequestParam(defaultValue = "10") Integer size) {
        try {
            return responseFactory.getResponse(pathologyService.getAll(page, size));
        } catch (Exception ex) {
            log.error(LOGGER_GET_ALL_DATA, ex.getMessage());
            return responseFactory.errorResponse(ERROR, ex);
        }
    }

    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('ROLE_MANAGE_PATHOLOGY')")
    public ResponseEntity<?> delete(@PathVariable("id") String id) {
        try {
            return pathologyService.delete(id);
        } catch (Exception ex) {
            log.error(LOGGER_GET_ALL_DATA, ex.getMessage());
            return responseFactory.errorResponse(ERROR, ex);
        }
    }

    @PostMapping("/search-pathology-item")
    @PreAuthorize("hasRole('ROLE_MANAGE_PATHOLOGY')")
    public ResponseEntity<?> searchAll(@RequestBody Map<String, String> dMap) {
        try {
            return responseFactory.getResponse(pathologyService.search(dMap));
        } catch (Exception ex) {
            log.error(LOGGER_GET_ALL_DATA, ex.getMessage());
            return responseFactory.errorResponse(ERROR, ex);
        }
    }

}
