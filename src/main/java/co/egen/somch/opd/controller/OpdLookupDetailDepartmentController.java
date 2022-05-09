package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.OpdLookupDetailDepartmentSearchDto;
import co.egen.somch.opd.dto.OpdLookupDetailDepartmentDto;
import co.egen.somch.opd.service.OpdLookupDetailDepartmentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
@RequestMapping(path = "/lookup-detail-department", produces = {"application/json"})
@Slf4j
public class OpdLookupDetailDepartmentController {
  private final ApiResponseEntityFactory responseFactory;
  private final OpdLookupDetailDepartmentService opdLookupDetailDepartmentService;

  public OpdLookupDetailDepartmentController(ApiResponseEntityFactory responseFactory, OpdLookupDetailDepartmentService opdLookupDetailDepartmentService) {
    this.responseFactory = responseFactory;
    this.opdLookupDetailDepartmentService = opdLookupDetailDepartmentService;
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<OpdLookupDetailDepartmentDto>> getById(@PathVariable("id") String id) {
    try {
      return responseFactory.getResponse(opdLookupDetailDepartmentService.getLookupDetailDepartmentById(id));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in getting lookup detail department info by id {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<OpdLookupDetailDepartmentDto>>> searchLookupDetailDepartment(@RequestBody OpdLookupDetailDepartmentSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(opdLookupDetailDepartmentService.searchLookupDetailDepartmentPage(searchDto));
      } else {
        return responseFactory.getResponse(opdLookupDetailDepartmentService.searchLookupDetailDepartmentList(searchDto));
      }

    } catch (Exception e) {
      log.error("Error in getting all lookup detail department {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
