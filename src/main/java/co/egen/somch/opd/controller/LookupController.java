package co.egen.somch.opd.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.LookupSearchDto;
import co.egen.somch.opd.controller.response_dto.LookupResponse;
import co.egen.somch.opd.service.LookupService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
@RequestMapping(path = "/lookup", produces = {"application/json"})
@Slf4j
public class LookupController {

    private final ApiResponseEntityFactory responseFactory;
    private final LookupService lookupService;

    public LookupController(ApiResponseEntityFactory responseFactory, LookupService lookupService) {
        this.responseFactory = responseFactory;
        this.lookupService = lookupService;
    }

    @PostMapping("/search")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Page<LookupResponse>>> searchLookup(@RequestBody LookupSearchDto searchDto) {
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
