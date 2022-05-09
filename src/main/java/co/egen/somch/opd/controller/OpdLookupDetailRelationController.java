package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.OpdLookupDetailRelationSearchDto;
import co.egen.somch.opd.dto.OpdLookupDetailRelationDto;
import co.egen.somch.opd.service.OpdLookupDetailRelationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
@RequestMapping(path = "/lookup-detail-relation", produces = {"application/json"})
@Slf4j
public class OpdLookupDetailRelationController {
  private final ApiResponseEntityFactory responseFactory;
  private final OpdLookupDetailRelationService opdLookupDetailRelationService;

  public OpdLookupDetailRelationController(ApiResponseEntityFactory responseFactory, OpdLookupDetailRelationService opdLookupDetailRelationService) {
    this.responseFactory = responseFactory;
    this.opdLookupDetailRelationService = opdLookupDetailRelationService;
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<OpdLookupDetailRelationDto>> getById(@PathVariable("id") String id) {
    try {
      return responseFactory.getResponse(opdLookupDetailRelationService.getLookupDetailRelationById(id));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in getting lookup detail relation info by id {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<OpdLookupDetailRelationDto>>> searchLookupDetailRelation(@RequestBody OpdLookupDetailRelationSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(opdLookupDetailRelationService.searchLookupDetailRelationPage(searchDto));
      } else {
        return responseFactory.getResponse(opdLookupDetailRelationService.searchLookupDetailRelationList(searchDto));
      }

    } catch (Exception e) {
      log.error("Error in getting all lookup detail relation {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
