package co.egen.somch.opd.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PrescriptionMedicationSearchDto;
import co.egen.somch.opd.dto.PrescriptionMedicationDto;
import co.egen.somch.opd.service.PrescriptionMedicationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/prescription-medication", produces = {"application/json"})
@Slf4j
public class PrescriptionMedicationController {
  private final ApiResponseEntityFactory responseFactory;
  private final PrescriptionMedicationService prescriptionMedicationService;

  public PrescriptionMedicationController(ApiResponseEntityFactory responseFactory, PrescriptionMedicationService prescriptionMedicationService) {
    this.responseFactory = responseFactory;
    this.prescriptionMedicationService = prescriptionMedicationService;
  }

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<PrescriptionMedicationDto>>> searchPrescriptionMedication(@RequestBody PrescriptionMedicationSearchDto searchDto) {
    try {
      return responseFactory.getResponse(prescriptionMedicationService.searchPrescriptionMedicationList(searchDto));
    } catch (Exception e) {
      log.error("Error in getting all prescription medication {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
