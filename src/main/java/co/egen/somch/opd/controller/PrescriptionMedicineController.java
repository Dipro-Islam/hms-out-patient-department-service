package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PrescriptionMedicineSearchDto;
import co.egen.somch.opd.dto.PrescriptionMedicineDto;
import co.egen.somch.opd.service.PrescriptionMedicineService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;

@RestController
@RequestMapping(path = "/prescription-medicine", produces = {"application/json"})
@Slf4j
public class PrescriptionMedicineController {
  private final ApiResponseEntityFactory responseFactory;
  private final PrescriptionMedicineService prescriptionMedicineService;

  public PrescriptionMedicineController(ApiResponseEntityFactory responseFactory, PrescriptionMedicineService prescriptionMedicineService) {
    this.responseFactory = responseFactory;
    this.prescriptionMedicineService = prescriptionMedicineService;
  }

  @PostMapping()
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<PrescriptionMedicineDto>> save(@Valid @RequestBody PrescriptionMedicineDto prescriptionMedicineDto) {
    try {
      return responseFactory.saveResponse(
          "prescription medicine save success", prescriptionMedicineService.savePrescriptionMedicine(prescriptionMedicineDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in save prescription medicine {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PutMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<PrescriptionMedicineDto>> update(@PathVariable("id") String id, @Valid @RequestBody PrescriptionMedicineDto prescriptionMedicineDto) {
    try {
      return responseFactory.updateResponse("Successfully Updated", prescriptionMedicineService.updatePrescriptionMedicineById(id, prescriptionMedicineDto));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in updating prescription medicine {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @DeleteMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Object>> delete(@PathVariable("id") String id) {
    try {
      prescriptionMedicineService.disablePrescriptionMedicine(id);
      return responseFactory.deleteResponse();
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in prescription medicine {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<PrescriptionMedicineDto>> getById(@PathVariable("id") String id) {
    try {
      return responseFactory.getResponse(prescriptionMedicineService.getPrescriptionMedicineById(id));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in getting prescription medicine by id {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<PrescriptionMedicineDto>>> searchPrescriptionMedicine(@RequestBody PrescriptionMedicineSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(prescriptionMedicineService.searchPrescriptionMedicinePage(searchDto));
      } else {
        return responseFactory.getResponse(prescriptionMedicineService.searchPrescriptionMedicineList(searchDto));
      }

    } catch (Exception e) {
      log.error("Error in getting all prescription medicine {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
