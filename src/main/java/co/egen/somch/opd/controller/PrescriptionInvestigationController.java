package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.BadRequestHandler;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PrescriptionInvestigationSearchDto;
import co.egen.somch.common.dto.opd_service.PrescriptionInvestigationDto;
import co.egen.somch.opd.service.PrescriptionInvestigationService;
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
@RequestMapping(path = "/prescription-investigation")
@RequiredArgsConstructor
@Slf4j
public class PrescriptionInvestigationController extends BadRequestHandler {
  private final ApiResponseEntityFactory responseFactory;
  private final PrescriptionInvestigationService prescriptionInvestigationService;
  // ###use_pagination
  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<PrescriptionInvestigationDto>>> searchPrescriptionInvestigation(
    @RequestBody PrescriptionInvestigationSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(prescriptionInvestigationService.searchPrescriptionInvestigationPage(searchDto));
      } else {
        return responseFactory.getResponse(prescriptionInvestigationService.searchPrescriptionInvestigationList(searchDto));
      }
    } catch (Exception e) {
      log.error("Error in getting all prescription investigation {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
