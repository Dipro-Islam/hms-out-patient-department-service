package co.egen.somch.opd.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.controller.request_dto.TicketSearchDto;
import co.egen.somch.opd.dto.response.TotalAppointmentDepartmentWiseResponse;
import co.egen.somch.opd.dto.response.TotalAppointmentResponse;
import co.egen.somch.opd.dto.response.TotalTicketDepartmentWiseResponse;
import co.egen.somch.opd.dto.response.TotalTicketResponse;
import co.egen.somch.opd.service.AppointmentDashboardService;
import co.egen.somch.opd.service.TicketDashboardService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/appointment-dashboard")
@Slf4j
@AllArgsConstructor
public class AppointmentDashboardController {

  private final ApiResponseEntityFactory responseFactory;
  private final AppointmentDashboardService appointmentDashboardService;

  @PostMapping("/total-appointment")
  public ResponseEntity<ApiResponse<TotalAppointmentResponse>> getTotalAppointment(
      @RequestBody AppointmentSearchDto searchDto) {
    return responseFactory.getResponse(appointmentDashboardService.getTotalAppointment(searchDto));
  }

  @PostMapping("/department/total-appointment")
  public ResponseEntity<ApiResponse<List<TotalAppointmentDepartmentWiseResponse>>> getDepartmentWiseTotalAppointment(
      @RequestBody AppointmentSearchDto searchDto) {
    return responseFactory.getResponse(appointmentDashboardService.getDepartmentWiseTotalAppointment(searchDto));
  }

}
