package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PhysicalFindingSearchDto;
import co.egen.somch.opd.dto.PhysicalFindingDto;
import co.egen.somch.opd.service.PhysicalFindingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
@RequestMapping(path = "/physical-finding", produces = {"application/json"})
@Slf4j
public class PhysicalFindingController {
  private final ApiResponseEntityFactory responseFactory;
  private final PhysicalFindingService physicalFindingService;

  public PhysicalFindingController(ApiResponseEntityFactory responseFactory, PhysicalFindingService physicalFindingService) {
    this.responseFactory = responseFactory;
    this.physicalFindingService = physicalFindingService;
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<PhysicalFindingDto>> getById(@PathVariable("id") String id) {
    try {
      return responseFactory.getResponse(physicalFindingService.getPhysicalFindingById(id));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in getting physical finding info by id {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<PhysicalFindingDto>>> searchPhysicalFinding(@RequestBody PhysicalFindingSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(physicalFindingService.searchPhysicalFinding(searchDto));
      } else {
        return responseFactory.getResponse(physicalFindingService.searchPhysicalFindingList(searchDto));
      }

    } catch (Exception e) {
      log.error("Error in getting all physical finding {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
