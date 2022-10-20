package co.egen.somch.opd.controller;

import co.egen.somch.common.dto.opd_service.OpdLookupDetailRelationDto;
import co.egen.somch.common.dto.opd_service.OpdLookupDetailRelationTypeEnumDto;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.OpdLookupDetailRelationSearchDto;
import co.egen.somch.opd.service.OpdLookupDetailRelationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping(path = "/lookup-detail-relation")
@RequiredArgsConstructor
@Slf4j
public class OpdLookupDetailRelationController {
  private final ApiResponseEntityFactory responseFactory;
  private final OpdLookupDetailRelationService opdLookupDetailRelationService;

    @GetMapping("/enum")
    public ResponseEntity<ApiResponse<List<OpdLookupDetailRelationTypeEnumDto>>> getEnumList() {
        try {
            return responseFactory.getResponse(opdLookupDetailRelationService.getEnumList());
        } catch (Exception e) {
            log.error("Error in OpdLookupDetailRelationController::getEnumList {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

  @PostMapping()
  public ResponseEntity<ApiResponse<OpdLookupDetailRelationDto>> saveLookupDetailRelation(@RequestBody OpdLookupDetailRelationDto opdLookupDetailRelationDto) {
    try {
      return responseFactory.saveResponse(
              "Lookup detail relation save success",
              opdLookupDetailRelationService.save(opdLookupDetailRelationDto));
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in OpdLookupDetailRelationController::saveLookupDetailRelation {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<OpdLookupDetailRelationDto>> updateLookupDetailRelation( @PathVariable String id,
          @RequestBody OpdLookupDetailRelationDto opdLookupDetailRelationDto) {
    try {
      return responseFactory.updateResponse("Lookup detail relation updated successfully",
          opdLookupDetailRelationService.update(id, opdLookupDetailRelationDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in OpdLookupDetailRelationController::updateLookupDetailRelation {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> deleteLookupDetailRelation(@PathVariable("id") String id) {
    try {
      opdLookupDetailRelationService.disable(id);
      return responseFactory.deleteResponse();
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in OpdLookupDetailRelationController::deleteLookupDetailRelation {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<OpdLookupDetailRelationDto>> getLookupDetailRelationById(@PathVariable("id") String id) {
    try {
      return responseFactory.getResponse(opdLookupDetailRelationService.getLookupDetailRelationById(id));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in OpdLookupDetailRelationController::getLookupDetailRelationById {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<OpdLookupDetailRelationDto>>> searchLookupDetailRelation(@RequestBody OpdLookupDetailRelationSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(opdLookupDetailRelationService.searchLookupDetailRelationPage(searchDto));
      }
      return responseFactory.getResponse(opdLookupDetailRelationService.searchLookupDetailRelationList(searchDto));
    } catch (Exception e) {
      log.error("Error in OpdLookupDetailRelationController::searchLookupDetailRelation {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
