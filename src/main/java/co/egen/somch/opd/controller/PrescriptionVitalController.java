package co.egen.somch.opd.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PrescriptionAdviceSearchDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionVitalSearchDto;
import co.egen.somch.common.dto.opd_service.PrescriptionVitalDto;
import co.egen.somch.opd.service.PrescriptionVitalService;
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
@RequestMapping(path = "/prescription-vital", produces = {"application/json"})
@RequiredArgsConstructor
@Slf4j
public class PrescriptionVitalController {
  private final ApiResponseEntityFactory responseFactory;
  private final PrescriptionVitalService prescriptionVitalService;

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<PrescriptionVitalDto>>> searchPrescriptionVital(@RequestBody PrescriptionVitalSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(prescriptionVitalService.searchPrescriptionVitalPage(searchDto));
      } else {
        return responseFactory.getResponse(prescriptionVitalService.searchPrescriptionVitalList(searchDto));
      }
    } catch (Exception e) {
      log.error("Error in getting all prescription vital {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
