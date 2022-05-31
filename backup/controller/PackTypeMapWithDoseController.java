package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PackTypeMapWithDoseSearchDto;
import co.egen.somch.opd.dto.PackTypeMapWithDoseDto;
import co.egen.somch.opd.service.PackTypeMapWithDoseService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
@RequestMapping(path = "/pack-type-map-dose", produces = {"application/json"})
@Slf4j
public class PackTypeMapWithDoseController {
  private final ApiResponseEntityFactory responseFactory;
  private final PackTypeMapWithDoseService packTypeMapWithDoseService;

  public PackTypeMapWithDoseController(ApiResponseEntityFactory responseFactory, PackTypeMapWithDoseService packTypeMapWithDoseService) {
    this.responseFactory = responseFactory;
    this.packTypeMapWithDoseService = packTypeMapWithDoseService;
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<PackTypeMapWithDoseDto>> getById(@PathVariable("id") String id) {
    try {
      return responseFactory.getResponse(packTypeMapWithDoseService.getPackTypeMapWithDoseById(id));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in getting Pack Type Map With Dose info by id {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<PackTypeMapWithDoseDto>>> searchPackTypeMapWithDose(@RequestBody PackTypeMapWithDoseSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(packTypeMapWithDoseService.searchPackTypeMapWithDosePage(searchDto));
      } else {
        return responseFactory.getResponse(packTypeMapWithDoseService.searchPackTypeMapWithDoseList(searchDto));
      }

    } catch (Exception e) {
      log.error("Error in getting all Pack Type Map With Dose {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
