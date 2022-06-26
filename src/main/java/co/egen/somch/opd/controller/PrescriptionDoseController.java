package co.egen.somch.opd.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PrescriptionDoseSearchDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDoseDto;
import co.egen.somch.opd.service.PrescriptionDoseService;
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
@RequestMapping(path = "/prescription-dose", produces = {"application/json"})
@RequiredArgsConstructor
@Slf4j
public class PrescriptionDoseController {
  private final ApiResponseEntityFactory responseFactory;
  private final PrescriptionDoseService prescriptionDoseService;

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<PrescriptionDoseDto>>> searchPrescriptionDose(@RequestBody PrescriptionDoseSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(prescriptionDoseService.searchPrescriptionDosePage(searchDto));
      } else {
        return responseFactory.getResponse(prescriptionDoseService.searchPrescriptionDoseList(searchDto));
      }
    } catch (Exception e) {
      log.error("Error in getting all prescription dose {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
