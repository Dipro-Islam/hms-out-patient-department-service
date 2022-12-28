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
  private final OpdLookupDetailService opdLookupDetailService;

  @PostMapping()
  public ResponseEntity<ApiResponse<OpdLookupDetailDto>> save(@RequestBody OpdLookupDetailDto opdLookupDetailDto) {
    try {
      return responseFactory.saveResponse(
        "Lookup detail save success",
        opdLookupDetailService.save(opdLookupDetailDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in department {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PutMapping()
  public ResponseEntity<ApiResponse<OpdLookupDetailDto>> update(
    @RequestParam("id") String id, @RequestBody OpdLookupDetailDto lookupDetailDto) {
    try {
      opdLookupDetailService.update(id, lookupDetailDto);
      return responseFactory.updateResponse("Lookup detail updated successfully");
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in LookupDetail {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @DeleteMapping()
  public ResponseEntity<ApiResponse<Object>> delete(@RequestParam("id") String id) {
    try {
      opdLookupDetailService.disable(id);
      return responseFactory.deleteResponse();
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in LookupDetail {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }


  @PostMapping("/byEnumKeyList")
  public ResponseEntity<ApiResponse<List<OpdLookupDetailByLookupEnumResponse<OpdLookupDetailDto>>>>
  searchLookupDetailByEnumKeyList(
    @RequestBody OpdLookupDetailSearchDto lookupDetailSearchDto) {
    try {
      return responseFactory.getResponse(opdLookupDetailService.getAllLookupDetailListByEnumKeyListAndSearch(lookupDetailSearchDto));
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in searchDepartment {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<OpdLookupDetailDto>>> searchLookupDetailPage(
    @RequestBody OpdLookupDetailSearchDto lookupDetailSearchDto) {
    try {
      if(Objects.nonNull(lookupDetailSearchDto.getPage())) {
        return responseFactory.getResponse(opdLookupDetailService.searchLookupDetail(lookupDetailSearchDto));
      } else {
        return responseFactory.getResponse(opdLookupDetailService.getAllLookupDetail(lookupDetailSearchDto));
      }
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in searchDepartment {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

}
