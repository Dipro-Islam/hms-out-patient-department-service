package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PrescriptionSearchDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.opd.service.PrescriptionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;

@RestController
@RequestMapping(path = "/prescription", produces = {"application/json"})
@RequiredArgsConstructor
@Slf4j
public class PrescriptionController {
  private final ApiResponseEntityFactory responseFactory;
  private final PrescriptionService prescriptionService;

  @PostMapping()
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<PrescriptionDto>> save(
      @Valid @RequestBody PrescriptionDto prescriptionDto) {
    try {
      return responseFactory.saveResponse("prescription save success",
        prescriptionService.savePrescription(prescriptionDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in save prescription {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PutMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<PrescriptionDto>> update(@PathVariable("id") String id, @Valid @RequestBody PrescriptionDto prescriptionDto) {
    try {
      return responseFactory.updateResponse("Successfully Updated", prescriptionService.updatePrescriptionById(id, prescriptionDto));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in updating prescription {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @DeleteMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Object>> delete(@PathVariable("id") String id) {
    try {
      prescriptionService.disablePrescription(id);
      return responseFactory.deleteResponse();
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in prescription {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<PrescriptionDto>> getById(@PathVariable("id") String id) {
    try {
      return responseFactory.getResponse(prescriptionService.getPrescriptionById(id));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in getting prescription by id {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<PrescriptionDto>>> searchPrescription(@RequestBody PrescriptionSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(prescriptionService.searchPrescriptionPage(searchDto));
      } else {
        return responseFactory.getResponse(prescriptionService.searchPrescriptionList(searchDto));
      }

    } catch (Exception e) {
      log.error("Error in getting all prescription {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/findOne")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<PrescriptionDto>> getOnePrescription(@RequestBody PrescriptionSearchDto searchDto) {
    try {
      return responseFactory.getResponse(prescriptionService.getOnePrescription(searchDto));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in getting prescription {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search-with-eye")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<PrescriptionDto>>> searchPrescriptionEye(@RequestBody PrescriptionSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(prescriptionService.searchPrescriptionEyePage(searchDto));
      } else {
        return responseFactory.getResponse(prescriptionService.searchPrescriptionEyeList(searchDto));
      }

    } catch (Exception e) {
      log.error("Error in getting all prescription with eye {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search-with-dental-clinical-finding")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<PrescriptionDto>>> searchPrescriptionDentalClinicalFinding(@RequestBody PrescriptionSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(prescriptionService.searchPrescriptionDentalClinicalFindingPage(searchDto));
      } else {
        return responseFactory.getResponse(prescriptionService.searchPrescriptionDentalClinicalFindingList(searchDto));
      }

    } catch (Exception e) {
      log.error("Error in getting all prescription with dental {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search-with-dental-treatment-plan")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<PrescriptionDto>>> searchPrescriptionDentalTreatmentPlan(@RequestBody PrescriptionSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(prescriptionService.searchPrescriptionDentalTreatmentPlanPage(searchDto));
      } else {
        return responseFactory.getResponse(prescriptionService.searchPrescriptionDentalTreatmentPlanList(searchDto));
      }

    } catch (Exception e) {
      log.error("Error in getting all prescription with dental treatment plan {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
