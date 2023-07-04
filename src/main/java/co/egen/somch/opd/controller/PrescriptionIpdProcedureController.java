package co.egen.somch.opd.controller;

import co.egen.somch.common.dto.opd_service.PrescriptionIpdProcedureDto;
import co.egen.somch.common.dto.opd_service.PrescriptionProcedureDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PrescriptionIpdProcedureSearchDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionProcedureSearchDto;
import co.egen.somch.opd.service.PrescriptionIpdProcedureService;
import co.egen.somch.opd.service.PrescriptionProcedureService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
@RequestMapping(path = "/prescription-ipd-procedure")
@RequiredArgsConstructor
@Slf4j
public class PrescriptionIpdProcedureController {
  private final ApiResponseEntityFactory responseFactory;
  private final PrescriptionIpdProcedureService prescriptionIpdProcedureService;

  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<PrescriptionIpdProcedureDto>>> searchPrescriptionIpdProcedure(@RequestBody PrescriptionIpdProcedureSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(prescriptionIpdProcedureService.searchPrescriptionIpdProcedurePage(searchDto));
      } else {
        return responseFactory.getResponse(prescriptionIpdProcedureService.searchPrescriptionIpdProcedureList(searchDto));
      }
    } catch (Exception e) {
      log.error("Error in getting all prescription procedure {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
