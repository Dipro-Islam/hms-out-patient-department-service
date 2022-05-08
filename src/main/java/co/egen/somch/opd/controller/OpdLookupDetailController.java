package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.OpdLookupDetailSearchDto;
import co.egen.somch.opd.dto.OpdLookupDetailDto;
import co.egen.somch.opd.service.OpdLookupDetailService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
@RequestMapping(path = "/lookup-detail", produces = {"application/json"})
@Slf4j
public class OpdLookupDetailController {
  private final ApiResponseEntityFactory responseFactory;
  private final OpdLookupDetailService lookupDetailService;

  public OpdLookupDetailController(ApiResponseEntityFactory responseFactory, OpdLookupDetailService lookupDetailService) {
    this.responseFactory = responseFactory;
    this.lookupDetailService = lookupDetailService;
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<OpdLookupDetailDto>> getById(@PathVariable("id") String id) {
    try {
      return responseFactory.getResponse(lookupDetailService.getLookupDetailById(id));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in getting lookup detail info by id {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<OpdLookupDetailDto>>> searchLookup(@RequestBody OpdLookupDetailSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(lookupDetailService.searchLookupDetailPage(searchDto));
      } else {
        return responseFactory.getResponse(lookupDetailService.searchLookupDetailList(searchDto));
      }

    } catch (Exception e) {
      log.error("Error in getting all lookup detail {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
