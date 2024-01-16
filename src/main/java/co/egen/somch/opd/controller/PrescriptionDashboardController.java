package co.egen.somch.opd.controller;

import co.egen.somch.common.dto.opd_service.request_dto.PrescriptionSearchDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.dto.response.TotalPrescriptionDepartmentWiseResponse;
import co.egen.somch.opd.dto.response.TotalPrescriptionDoctorWiseResponse;
import co.egen.somch.opd.dto.response.TotalPrescriptionResponse;
import co.egen.somch.opd.service.PrescriptionDashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/prescription-dashboard")
@RequiredArgsConstructor
public class PrescriptionDashboardController {

  private final ApiResponseEntityFactory responseFactory;
  private final PrescriptionDashboardService prescriptionDashboardService;

  @PostMapping("/total-prescription")
  public ResponseEntity<ApiResponse<TotalPrescriptionResponse>> getTotalPrescription(
      @RequestBody PrescriptionSearchDto searchDto) {
    return responseFactory.getResponse(prescriptionDashboardService.getTotalPrescription(searchDto));
  }

  @PostMapping("/department/total-prescription")
  public ResponseEntity<ApiResponse<List<TotalPrescriptionDepartmentWiseResponse>>> getDepartmentWiseTotalPrescription(
      @RequestBody PrescriptionSearchDto searchDto) {
    return responseFactory.getResponse(prescriptionDashboardService.getDepartmentWiseTotalPrescription(searchDto));
  }

  @PostMapping("/doctor/total-prescription")
  public ResponseEntity<ApiResponse<List<TotalPrescriptionDoctorWiseResponse>>> getDoctorWiseTotalPrescription(
      @RequestBody PrescriptionSearchDto searchDto) {
    return responseFactory.getResponse(prescriptionDashboardService.getDoctorWiseTotalPrescription(searchDto));
  }

}
