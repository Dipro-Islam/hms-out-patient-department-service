package co.egen.somch.opd.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PrescriptionAllergySearchDto;
import co.egen.somch.common.dto.opd_service.PrescriptionAllergyDto;
import co.egen.somch.opd.service.PrescriptionAllergyService;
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
@RequestMapping(path = "/prescription-allergy", produces = {"application/json"})
@RequiredArgsConstructor
@Slf4j
public class PrescriptionAllergyController {
  private final ApiResponseEntityFactory responseFactory;
  private final PrescriptionAllergyService prescriptionAllergyService;

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<PrescriptionAllergyDto>>> searchPrescriptionAllergy(@RequestBody PrescriptionAllergySearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(prescriptionAllergyService.searchPrescriptionAllergyPage(searchDto));
      } else {
        return responseFactory.getResponse(prescriptionAllergyService.searchPrescriptionAllergyList(searchDto));
      }
    } catch (Exception e) {
      log.error("Error in getting all prescription allergy {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
