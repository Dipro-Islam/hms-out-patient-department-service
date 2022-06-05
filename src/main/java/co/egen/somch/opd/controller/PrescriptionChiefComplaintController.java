package co.egen.somch.opd.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PrescriptionAdviceSearchDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionChiefComplaintSearchDto;
import co.egen.somch.opd.dto.PrescriptionAdviceDto;
import co.egen.somch.opd.dto.PrescriptionChiefComplaintDto;
import co.egen.somch.opd.service.PrescriptionChiefComplaintService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/prescription-chief-complaint", produces = {"application/json"})
@Slf4j
public class PrescriptionChiefComplaintController {
  private final ApiResponseEntityFactory responseFactory;
  private final PrescriptionChiefComplaintService prescriptionChiefComplaintService;

  public PrescriptionChiefComplaintController(ApiResponseEntityFactory responseFactory, PrescriptionChiefComplaintService prescriptionChiefComplaintService) {
    this.responseFactory = responseFactory;
    this.prescriptionChiefComplaintService = prescriptionChiefComplaintService;
  }

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<PrescriptionChiefComplaintDto>>> searchPrescriptionChiefComplaint(@RequestBody PrescriptionChiefComplaintSearchDto searchDto) {
    try {
      return responseFactory.getResponse(prescriptionChiefComplaintService.searchPrescriptionChiefComplaintList(searchDto));
    } catch (Exception e) {
      log.error("Error in getting all prescription chief complaint {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
