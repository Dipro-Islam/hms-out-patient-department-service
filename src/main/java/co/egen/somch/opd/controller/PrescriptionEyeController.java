package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PrescriptionEyeSearchDto;
import co.egen.somch.opd.dto.PrescriptionEyeDto;
import co.egen.somch.opd.service.PrescriptionEyeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;

@RestController
@RequestMapping(path = "/prescription-eye", produces = {"application/json"})
@Slf4j
public class PrescriptionEyeController {
  private final ApiResponseEntityFactory responseFactory;
  private final PrescriptionEyeService prescriptionEyeService;

  public PrescriptionEyeController(ApiResponseEntityFactory responseFactory, PrescriptionEyeService prescriptionEyeService) {
    this.responseFactory = responseFactory;
    this.prescriptionEyeService = prescriptionEyeService;
  }

  @PostMapping()
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<PrescriptionEyeDto>> save(@Valid @RequestBody PrescriptionEyeDto prescriptionEyeDto) {
    try {
      return responseFactory.saveResponse(
          "prescription eye save success", prescriptionEyeService.savePrescriptionEye(prescriptionEyeDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in save prescription eye {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PutMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<PrescriptionEyeDto>> update(@PathVariable("id") String id, @Valid @RequestBody PrescriptionEyeDto prescriptionEyeDto) {
    try {
      return responseFactory.updateResponse("Successfully Updated", prescriptionEyeService.updatePrescriptionEyeById(id, prescriptionEyeDto));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in updating prescription eye {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @DeleteMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Object>> delete(@PathVariable("id") String id) {
    try {
      prescriptionEyeService.disablePrescriptionEye(id);
      return responseFactory.deleteResponse();
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in prescription eye {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<PrescriptionEyeDto>> getById(@PathVariable("id") String id) {
    try {
      return responseFactory.getResponse(prescriptionEyeService.getPrescriptionEyeById(id));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in getting prescription eye by id {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<PrescriptionEyeDto>>> searchPrescriptionEye(@RequestBody PrescriptionEyeSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(prescriptionEyeService.searchPrescriptionEyePage(searchDto));
      } else {
        return responseFactory.getResponse(prescriptionEyeService.searchPrescriptionEyeList(searchDto));
      }

    } catch (Exception e) {
      log.error("Error in getting all prescription eye {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
