package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.BadRequestHandler;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PrescriptionSearchDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.opd.controller.request_dto.TicketSearchDto;
import co.egen.somch.opd.service.PrescriptionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;
import java.util.UUID;

@RestController
@RequestMapping(path = "/prescription")
@RequiredArgsConstructor
@Slf4j
public class PrescriptionController extends BadRequestHandler {

  private final ApiResponseEntityFactory responseFactory;
  private final PrescriptionService prescriptionService;

  @PostMapping()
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

  @PutMapping("/update")
  public ResponseEntity<ApiResponse<PrescriptionDto>> update(
    @Valid @RequestBody PrescriptionDto prescriptionDto) {
    try {
      return responseFactory.updateResponse("Successfully Updated",
        prescriptionService.updatePrescription(prescriptionDto));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in updating prescription {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @DeleteMapping()
  public ResponseEntity<ApiResponse<Object>> delete(@RequestParam("id") String id) {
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

  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<PrescriptionDto>>> searchPrescription(
    @RequestBody PrescriptionSearchDto searchDto) {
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
  public ResponseEntity<ApiResponse<Page<PrescriptionDto>>> searchPrescriptionEye(
    @RequestBody PrescriptionSearchDto searchDto) {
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
  public ResponseEntity<ApiResponse<Page<PrescriptionDto>>> searchPrescriptionDentalClinicalFinding(
    @RequestBody PrescriptionSearchDto searchDto) {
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
  public ResponseEntity<ApiResponse<Page<PrescriptionDto>>> searchPrescriptionDentalTreatmentPlan(
    @RequestBody PrescriptionSearchDto searchDto) {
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

  //todo move to prescription report controller
  @PostMapping("/generate-emergency-prescription-list-report")
  public ResponseEntity<?> generateEmergencyPrescriptionListReport(@RequestBody PrescriptionSearchDto searchDto) {
    try {
      String fileName = UUID.randomUUID().toString().concat(".pdf");
      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_PDF);
      headers.setContentDispositionFormData("filename", fileName);
      return ResponseEntity.status(HttpStatus.OK).headers(headers)
          .body(prescriptionService.generateEmergencyPrescriptionListReport(searchDto));
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in PrescriptionController:: generateEmergencyPrescriptionListReport [{}]", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
