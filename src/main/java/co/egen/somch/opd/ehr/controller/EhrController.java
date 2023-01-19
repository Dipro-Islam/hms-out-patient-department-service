package co.egen.somch.opd.ehr.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.ehr.controller.request_dto.EhrSearchDto;
import co.egen.somch.opd.ehr.controller.response_dto.EhrResponseDto;
import co.egen.somch.opd.ehr.controller.response_dto.PatientTimelineResponseDto;
import co.egen.somch.opd.ehr.service.EhrService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/ehr", produces = {"application/json"})
@RequiredArgsConstructor
@Slf4j
public class EhrController {
  private final ApiResponseEntityFactory responseFactory;
  private final EhrService ehrService;

  @PostMapping("/search")
  public ResponseEntity<ApiResponse<EhrResponseDto>> searchPrescriptionData(@RequestBody EhrSearchDto searchDto) {
    try {
      return responseFactory.getResponse(ehrService.searchPrescriptionData(searchDto));
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in getting ehr info {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search/by-patient")
  public ResponseEntity<ApiResponse<EhrResponseDto>> searchPrescriptionDataByPatient(@RequestBody EhrSearchDto searchDto) {
    try {
      return responseFactory.getResponse(ehrService.searchPrescriptionDataByPatient(searchDto));
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in getting ehr info {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/patient-timeline")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<List<PatientTimelineResponseDto>>> getPatientTimeline(@RequestBody EhrSearchDto searchDto) {
    try {
      return responseFactory.getResponse(ehrService.getPatientTimeline(searchDto));
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in getting ehr info {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
