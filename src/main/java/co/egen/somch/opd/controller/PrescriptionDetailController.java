package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PrescriptionDetailSearchDto;
import co.egen.somch.opd.dto.PrescriptionDetailDto;
import co.egen.somch.opd.service.PrescriptionDetailService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;

@RestController
@RequestMapping(path = "/prescription-detail", produces = {"application/json"})
@Slf4j
public class PrescriptionDetailController {
  private final ApiResponseEntityFactory responseFactory;
  private final PrescriptionDetailService prescriptionDetailService;

  public PrescriptionDetailController(ApiResponseEntityFactory responseFactory, PrescriptionDetailService prescriptionDetailService) {
    this.responseFactory = responseFactory;
    this.prescriptionDetailService = prescriptionDetailService;
  }

  @PostMapping()
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<PrescriptionDetailDto>> save(@Valid @RequestBody PrescriptionDetailDto prescriptionDetailDto) {
    try {
      return responseFactory.saveResponse(
          "prescription detail save success", prescriptionDetailService.savePrescriptionDetail(prescriptionDetailDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in save prescription detail {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PutMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<PrescriptionDetailDto>> update(@PathVariable("id") String id, @Valid @RequestBody PrescriptionDetailDto prescriptionDetailDto) {
    try {
      return responseFactory.updateResponse("Successfully Updated", prescriptionDetailService.updatePrescriptionDetailById(id, prescriptionDetailDto));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in updating prescription detail {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @DeleteMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Object>> delete(@PathVariable("id") String id) {
    try {
      prescriptionDetailService.disablePrescriptionDetail(id);
      return responseFactory.deleteResponse();
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in prescription detail {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<PrescriptionDetailDto>> getById(@PathVariable("id") String id) {
    try {
      return responseFactory.getResponse(prescriptionDetailService.getPrescriptionDetailById(id));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in getting prescription detail by id {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<PrescriptionDetailDto>>> searchPrescriptionDetail(@RequestBody PrescriptionDetailSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(prescriptionDetailService.searchPrescriptionDetailPage(searchDto));
      } else {
        return responseFactory.getResponse(prescriptionDetailService.searchPrescriptionDetailList(searchDto));
      }

    } catch (Exception e) {
      log.error("Error in getting all prescription detail {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
