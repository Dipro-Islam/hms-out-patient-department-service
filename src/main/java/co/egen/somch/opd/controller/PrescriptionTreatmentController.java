package co.egen.somch.opd.controller;

import co.egen.somch.common.dto.opd_service.PrescriptionTreatmentDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.config.controller_config.BadRequestHandler;
import co.egen.somch.opd.controller.request_dto.PrescriptionTreatmentSearchDto;
import co.egen.somch.opd.service.PrescriptionTreatmentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping(path = "/prescription-treatment")
@RequiredArgsConstructor
@Slf4j
public class PrescriptionTreatmentController extends BadRequestHandler {

  private final ApiResponseEntityFactory responseFactory;
  private final PrescriptionTreatmentService prescriptionTreatmentService;

  @PostMapping()
  public ResponseEntity<ApiResponse<PrescriptionTreatmentDto>> save(
    @RequestBody List<PrescriptionTreatmentDto> prescriptionTreatmentDtoList) {
    try {
        return responseFactory.getResponse(prescriptionTreatmentService.saveList( prescriptionTreatmentDtoList));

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
