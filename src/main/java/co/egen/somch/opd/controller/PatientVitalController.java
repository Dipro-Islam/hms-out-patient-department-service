package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PatientVitalSearchDto;
import co.egen.somch.opd.dto.PrescriptionPatientVitalDto;
import co.egen.somch.opd.service.PatientVitalService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
@RequestMapping(path = "/patient-vital", produces = {"application/json"})
@Slf4j
public class PatientVitalController {
  private final ApiResponseEntityFactory responseFactory;
  private final PatientVitalService patientVitalService;

  public PatientVitalController(ApiResponseEntityFactory responseFactory, PatientVitalService patientVitalService) {
    this.responseFactory = responseFactory;
    this.patientVitalService = patientVitalService;
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<PrescriptionPatientVitalDto>> getById(@PathVariable("id") String id) {
    try {
      return responseFactory.getResponse(patientVitalService.getPatientVitalById(id));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in getting patient vital info by id {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<PrescriptionPatientVitalDto>>> searchPatientVital(@RequestBody PatientVitalSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(patientVitalService.searchPatientVital(searchDto));
      } else {
        return responseFactory.getResponse(patientVitalService.searchPatientVitalList(searchDto));
      }

    } catch (Exception e) {
      log.error("Error in getting all patient vital {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
