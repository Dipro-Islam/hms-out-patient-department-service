package co.egen.somch.opd.controller;

import co.egen.somch.common.dto.opd_service.PrescriptionTreatmentDto;
import co.egen.somch.common.dto.opd_service.PrescriptionVitalDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PrescriptionTreatmentSearchDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionVitalSearchDto;
import co.egen.somch.opd.service.PrescriptionTreatmentService;
import co.egen.somch.opd.service.PrescriptionVitalService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Objects;


@RestController
@RequestMapping(path = "/prescription-treatment")
@RequiredArgsConstructor
@Slf4j
public class PrescriptionTreatmentController {

  private final ApiResponseEntityFactory responseFactory;
  private final PrescriptionTreatmentService prescriptionTreatmentService;

  @PostMapping()
  public ResponseEntity<ApiResponse<PrescriptionTreatmentDto>> save(
    @RequestBody PrescriptionTreatmentDto prescriptionTreatmentDto) {
    try {
        return responseFactory.getResponse(prescriptionTreatmentService.saveList( List.of(prescriptionTreatmentDto)));

    } catch (Exception e) {
      log.error("Error in getting all prescription vital {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<PrescriptionTreatmentDto>>> search(
    @RequestBody PrescriptionTreatmentSearchDto prescriptionTreatmentSearchDto) {
    try {

        return responseFactory.getResponse(prescriptionTreatmentService.search(prescriptionTreatmentSearchDto));

    } catch (Exception e) {
      log.error("Error in getting all prescription vital {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
