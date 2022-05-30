package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PatientAllergySearchDto;
import co.egen.somch.opd.dto.PrescriptionAllergyDto;
import co.egen.somch.opd.service.PatientAllergyService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
@RequestMapping(path = "/patient-allergy", produces = {"application/json"})
@Slf4j
public class PatientAllergyController {
  private final ApiResponseEntityFactory responseFactory;
  private final PatientAllergyService patientAllergyService;

  public PatientAllergyController(ApiResponseEntityFactory responseFactory, PatientAllergyService patientAllergyService) {
    this.responseFactory = responseFactory;
    this.patientAllergyService = patientAllergyService;
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<PrescriptionAllergyDto>> getById(@PathVariable("id") String id) {
    try {
      return responseFactory.getResponse(patientAllergyService.getPatientAllergyById(id));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in getting patient allergy info by id {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<PrescriptionAllergyDto>>> searchPatientAllergy(@RequestBody PatientAllergySearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(patientAllergyService.searchPatientAllergy(searchDto));
      } else {
        return responseFactory.getResponse(patientAllergyService.searchPatientAllergyList(searchDto));
      }

    } catch (Exception e) {
      log.error("Error in getting all patient allergy {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
