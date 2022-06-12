package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PrescriptionSearchDto;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.service.PrescriptionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.security.Principal;
import java.util.Objects;

@RestController
@RequestMapping(path = "/prescription", produces = {"application/json"})
@Slf4j
public class PrescriptionController {
  private final ApiResponseEntityFactory responseFactory;
  private final PrescriptionService prescriptionService;

  public PrescriptionController(ApiResponseEntityFactory responseFactory, PrescriptionService prescriptionService) {
    this.responseFactory = responseFactory;
    this.prescriptionService = prescriptionService;
  }

  @PostMapping()
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<PrescriptionDto>> save(
    @Valid @RequestBody PrescriptionDto prescriptionDto, Principal principal) {
    try {
          //todo: need to rewrite the service. value is fixed now. need employee id form security.
      System.out.println(principal.getName());
      prescriptionDto.setPrescribedById(principal.getName());
      prescriptionDto.setPrescribedByName("Doctor Name");


      return responseFactory.saveResponse(
          "prescription save success", prescriptionService.savePrescription(prescriptionDto));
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
}
