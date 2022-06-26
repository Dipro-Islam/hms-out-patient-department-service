package co.egen.somch.opd.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PrescriptionAdviceSearchDto;
import co.egen.somch.common.dto.opd_service.PrescriptionAdviceDto;
import co.egen.somch.opd.service.PrescriptionAdviceService;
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
@RequestMapping(path = "/prescription-advice", produces = {"application/json"})
@RequiredArgsConstructor
@Slf4j
public class PrescriptionAdviceController {
  private final ApiResponseEntityFactory responseFactory;
  private final PrescriptionAdviceService prescriptionAdviceService;

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<PrescriptionAdviceDto>>> searchPrescriptionAdvice(@RequestBody PrescriptionAdviceSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(prescriptionAdviceService.searchPrescriptionAdvicePage(searchDto));
      } else {
        return responseFactory.getResponse(prescriptionAdviceService.searchPrescriptionAdviceList(searchDto));
      }
    } catch (Exception e) {
      log.error("Error in getting all prescription advice {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
