package co.egen.somch.opd.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PrescriptionMedicationDoseSearchDto;
import co.egen.somch.opd.dto.PrescriptionMedicationDoseDto;
import co.egen.somch.opd.service.PrescriptionMedicationDoseService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/prescription-medication-dose", produces = {"application/json"})
@Slf4j
public class PrescriptionMedicationDoseController {
  private final ApiResponseEntityFactory responseFactory;
  private final PrescriptionMedicationDoseService prescriptionMedicationDoseService;

  public PrescriptionMedicationDoseController(ApiResponseEntityFactory responseFactory, PrescriptionMedicationDoseService prescriptionMedicationDoseService) {
    this.responseFactory = responseFactory;
    this.prescriptionMedicationDoseService = prescriptionMedicationDoseService;
  }

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<PrescriptionMedicationDoseDto>>> searchPrescriptionMedicationDose(@RequestBody PrescriptionMedicationDoseSearchDto searchDto) {
    try {
      return responseFactory.getResponse(prescriptionMedicationDoseService.searchPrescriptionMedicationDoseList(searchDto));
    } catch (Exception e) {
      log.error("Error in getting all prescription medication dose {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
