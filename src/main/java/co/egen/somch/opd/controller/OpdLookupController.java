package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.OpdLookupSearchDto;
import co.egen.somch.opd.dto.OpdLookupDto;
import co.egen.somch.opd.service.OpdLookupService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
@RequestMapping(path = "/lookup", produces = {"application/json"})
@Slf4j
public class OpdLookupController {

    private final ApiResponseEntityFactory responseFactory;
    private final OpdLookupService lookupService;

    public OpdLookupController(ApiResponseEntityFactory responseFactory, OpdLookupService lookupService) {
        this.responseFactory = responseFactory;
        this.lookupService = lookupService;
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<OpdLookupDto>> getById(@PathVariable("id") String id) {
        try {
            return responseFactory.getResponse(lookupService.getLookupById(id));
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in getting lookup info by id {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PostMapping("/search")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Page<OpdLookupDto>>> searchLookup(@RequestBody OpdLookupSearchDto searchDto) {
        try {
            if (Objects.nonNull(searchDto.getPage())) {
                return responseFactory.getResponse(lookupService.searchLookupPage(searchDto));
            } else {
                return responseFactory.getResponse(lookupService.searchLookupList(searchDto));
            }

        } catch (Exception e) {
            log.error("Error in getting all lookup {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
}
