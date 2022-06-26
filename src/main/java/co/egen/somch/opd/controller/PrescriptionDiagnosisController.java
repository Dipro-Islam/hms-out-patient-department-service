package co.egen.somch.opd.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PrescriptionDiagnosisSearchDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDiagnosisDto;
import co.egen.somch.opd.service.PrescriptionDiagnosisService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
@RequestMapping(path = "/prescription-diagnosis", produces = {"application/json"})
@RequiredArgsConstructor
@Slf4j
public class PrescriptionDiagnosisController {
  private final ApiResponseEntityFactory responseFactory;
  private final PrescriptionDiagnosisService prescriptionDiagnosisService;

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<PrescriptionDiagnosisDto>>> searchPrescriptionDiagnosis(@RequestBody PrescriptionDiagnosisSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(prescriptionDiagnosisService.searchPrescriptionDiagnosisPage(searchDto));
      } else {
        return responseFactory.getResponse(prescriptionDiagnosisService.searchPrescriptionDiagnosisList(searchDto));
      }
    } catch (Exception e) {
      log.error("Error in getting all prescription diagnosis {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
