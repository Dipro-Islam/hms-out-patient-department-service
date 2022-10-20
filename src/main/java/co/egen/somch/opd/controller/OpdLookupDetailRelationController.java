package co.egen.somch.opd.controller;

import co.egen.somch.common.dto.opd_service.OpdLookupDetailDto;
import co.egen.somch.common.dto.opd_service.OpdLookupDetailRelationTypeEnumDto;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.OpdLookupDetailRelationSearchDto;
import co.egen.somch.common.dto.opd_service.OpdLookupDetailRelationDto;
import co.egen.somch.opd.service.OpdLookupDetailRelationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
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
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in getting lookup detail relation info by id {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

  @PostMapping()
  public ResponseEntity<ApiResponse<OpdLookupDetailRelationDto>> save(@RequestBody OpdLookupDetailRelationDto opdLookupDetailRelationDto) {
    try {
      return responseFactory.saveResponse(
              "Lookup detail relation save success",
              opdLookupDetailRelationService.save(opdLookupDetailRelationDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in Lookup detail relation {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PutMapping()
  public ResponseEntity<ApiResponse<OpdLookupDetailRelationDto>> update(
          @RequestBody OpdLookupDetailRelationDto opdLookupDetailRelationDto) {
    try {
      return responseFactory.updateResponse("Lookup detail relation updated successfully", opdLookupDetailRelationService.update(opdLookupDetailRelationDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in Lookup detail relation {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> delete(@PathVariable("id") String id) {
    try {
      opdLookupDetailRelationService.disable(id);
      return responseFactory.deleteResponse();
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in Lookup detail relation {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @GetMapping("/{id}")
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
