package co.egen.somch.opd.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.dto.OpdLookupEnumDto;
import co.egen.somch.opd.service.LookupEnumService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping(path = "/lookup-enum", produces = {"application/json"})
@Slf4j
public class LookupEnumController {
    
    private final LookupEnumService lookupEnumService;
    private final ApiResponseEntityFactory responseFactory;
    
    @Autowired
    public LookupEnumController(
        LookupEnumService lookupEnumService,
        ApiResponseEntityFactory responseFactory) {
        this.lookupEnumService = lookupEnumService;
        this.responseFactory = responseFactory;
    }
    
    @GetMapping()
    public ResponseEntity<ApiResponse<List<OpdLookupEnumDto>>> getAll() {
        try {
            return responseFactory.getResponse(lookupEnumService.getAllLookupEnum());
        } catch (Exception e) {
            log.error("Error in lookup enum {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
    
}
