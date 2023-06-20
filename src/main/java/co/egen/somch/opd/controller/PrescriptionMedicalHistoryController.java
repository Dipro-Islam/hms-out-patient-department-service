package co.egen.somch.opd.controller;

import co.egen.somch.common.dto.opd_service.PrescriptionChiefComplaintDto;
import co.egen.somch.common.dto.opd_service.PrescriptionMedicalHistoryDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PrescriptionChiefComplaintSearchDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionMedicalHistorySearchDto;
import co.egen.somch.opd.service.PrescriptionChiefComplaintService;
import co.egen.somch.opd.service.PrescriptionMedicalHistoryService;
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
@RequestMapping(path = "/prescription-medical-history")
@RequiredArgsConstructor
@Slf4j
public class PrescriptionMedicalHistoryController {
  private final ApiResponseEntityFactory responseFactory;
  private final PrescriptionMedicalHistoryService prescriptionMedicalHistoryService;
  // ###use_pagination
  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<PrescriptionMedicalHistoryDto>>> searchPrescriptionChiefComplaint(
    @RequestBody PrescriptionMedicalHistorySearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(prescriptionMedicalHistoryService.searchPrescriptionMedicalHistoryPage(searchDto));
      } else {
        return responseFactory.getResponse(prescriptionMedicalHistoryService.searchPrescriptionMedicalHistoryList(searchDto));
      }
    } catch (Exception e) {
      log.error("Error in getting all prescription Medical History {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
