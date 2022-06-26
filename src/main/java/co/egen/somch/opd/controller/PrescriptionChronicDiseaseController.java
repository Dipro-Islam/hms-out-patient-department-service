package co.egen.somch.opd.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PrescriptionChronicDiseaseSearchDto;
import co.egen.somch.common.dto.opd_service.PrescriptionChronicDiseaseDto;
import co.egen.somch.opd.service.PrescriptionChronicDiseaseService;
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
@RequestMapping(path = "/prescription-chronic-disease", produces = {"application/json"})
@RequiredArgsConstructor
@Slf4j
public class PrescriptionChronicDiseaseController {
  private final ApiResponseEntityFactory responseFactory;
  private final PrescriptionChronicDiseaseService prescriptionChronicDiseaseService;

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<PrescriptionChronicDiseaseDto>>> searchPrescriptionChronicDisease(@RequestBody PrescriptionChronicDiseaseSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(prescriptionChronicDiseaseService.searchPrescriptionChronicDiseasePage(searchDto));
      } else {
        return responseFactory.getResponse(prescriptionChronicDiseaseService.searchPrescriptionChronicDiseaseList(searchDto));
      }
    } catch (Exception e) {
      log.error("Error in getting all prescription chronic disease {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
