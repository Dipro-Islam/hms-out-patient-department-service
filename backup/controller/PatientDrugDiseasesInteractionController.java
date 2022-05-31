package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PatientDrugDiseasesInteractionSearchDto;
import co.egen.somch.opd.dto.PatientDrugDiseasesInteractionDto;
import co.egen.somch.opd.service.PatientDrugDiseasesInteractionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
@RequestMapping(path = "/patient-drug-diseases", produces = {"application/json"})
@Slf4j
public class PatientDrugDiseasesInteractionController {
  private final ApiResponseEntityFactory responseFactory;
  private final PatientDrugDiseasesInteractionService patientDrugDiseasesInteractionService;

  public PatientDrugDiseasesInteractionController(ApiResponseEntityFactory responseFactory, PatientDrugDiseasesInteractionService patientDrugDiseasesInteractionService) {
    this.responseFactory = responseFactory;
    this.patientDrugDiseasesInteractionService = patientDrugDiseasesInteractionService;
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<PatientDrugDiseasesInteractionDto>> getById(@PathVariable("id") String id) {
    try {
      return responseFactory.getResponse(patientDrugDiseasesInteractionService.getPatientDrugDiseasesById(id));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in getting patient drug diseases interaction info by id {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<PatientDrugDiseasesInteractionDto>>> searchPatientDrugDiseasesInteraction(@RequestBody PatientDrugDiseasesInteractionSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(patientDrugDiseasesInteractionService.searchPatientDrugDiseases(searchDto));
      } else {
        return responseFactory.getResponse(patientDrugDiseasesInteractionService.searchPatientDrugDiseasesList(searchDto));
      }

    } catch (Exception e) {
      log.error("Error in getting all patient drug diseases interaction {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
