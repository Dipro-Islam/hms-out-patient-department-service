package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.OpdLookupDetailSearchDto;
import co.egen.somch.opd.controller.response_dto.OpdLookupDetailByLookupEnumResponse;
import co.egen.somch.common.dto.opd_service.OpdLookupDetailDto;
import co.egen.somch.opd.service.OpdLookupDetailService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping(path = "/lookup-detail", produces = {"application/json"})
@Slf4j
@AllArgsConstructor
public class OpdLookupDetailController {
  private final ApiResponseEntityFactory responseFactory;
  private final OpdLookupDetailService lookupDetailService;

  @PostMapping()
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<OpdLookupDetailDto>> save(@RequestBody OpdLookupDetailDto lookupDetailDto) {
    try {
      return responseFactory.saveResponse(
        "Lookup detail save success",
        lookupDetailService.save(lookupDetailDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in department {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PutMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<OpdLookupDetailDto>> update(
    @PathVariable("id") String id, @RequestBody OpdLookupDetailDto lookupDetailDto) {
    try {
      lookupDetailService.update(id, lookupDetailDto);
      return responseFactory.updateResponse("Lookup detail updated successfully");
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in LookupDetail {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @DeleteMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Object>> delete(@PathVariable("id") String id) {
    try {
      lookupDetailService.disable(id);
      return responseFactory.deleteResponse();
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in LookupDetail {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<OpdLookupDetailDto>> getById(@PathVariable("id") String id) {
    try {
      return responseFactory.getResponse(lookupDetailService.getLookupDetailById(id));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in LookupDetail {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/byEnumKeyList")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<List<OpdLookupDetailByLookupEnumResponse<OpdLookupDetailDto>>>>
  searchLookupDetailByEnumKeyList(
    @RequestBody OpdLookupDetailSearchDto lookupDetailSearchDto) {
    try {
      return responseFactory.getResponse(lookupDetailService.getAllLookupDetailListByEnumKeyListAndSearch(lookupDetailSearchDto));
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in searchDepartment {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }


  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<OpdLookupDetailDto>>> searchLookupDetailPage(
    @RequestBody OpdLookupDetailSearchDto lookupDetailSearchDto) {
    try {
      if(Objects.nonNull(lookupDetailSearchDto.getPage())) {
        return responseFactory.getResponse(lookupDetailService.searchLookupDetail(lookupDetailSearchDto));
      } else {
        return responseFactory.getResponse(lookupDetailService.getAllLookupDetail(lookupDetailSearchDto));
      }
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in searchDepartment {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

}
