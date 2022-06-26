package co.egen.somch.opd.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PrescriptionProcedureSearchDto;
import co.egen.somch.common.dto.opd_service.PrescriptionProcedureDto;
import co.egen.somch.opd.service.PrescriptionProcedureService;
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
@RequestMapping(path = "/prescription-procedure", produces = {"application/json"})
@RequiredArgsConstructor
@Slf4j
public class PrescriptionProcedureController {
  private final ApiResponseEntityFactory responseFactory;
  private final PrescriptionProcedureService prescriptionProcedureService;

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<PrescriptionProcedureDto>>> searchPrescriptionProcedure(@RequestBody PrescriptionProcedureSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(prescriptionProcedureService.searchPrescriptionProcedurePage(searchDto));
      } else {
        return responseFactory.getResponse(prescriptionProcedureService.searchPrescriptionProcedureList(searchDto));
      }
    } catch (Exception e) {
      log.error("Error in getting all prescription procedure {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
