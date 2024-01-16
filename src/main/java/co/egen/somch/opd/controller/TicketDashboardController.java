package co.egen.somch.opd.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.TicketSearchDto;
import co.egen.somch.opd.dto.response.TotalTicketDepartmentWiseResponse;
import co.egen.somch.opd.dto.response.TotalTicketResponse;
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
@RequestMapping(path = "/ticket-dashboard")
@Slf4j
@AllArgsConstructor
public class TicketDashboardController {

  private final ApiResponseEntityFactory responseFactory;
  private final TicketDashboardService ticketDashboardService;

  @PostMapping("/total-ticket")
  public ResponseEntity<ApiResponse<TotalTicketResponse>> getTotalTicket(
      @RequestBody TicketSearchDto searchDto) {
    return responseFactory.getResponse(ticketDashboardService.getTotalTicket(searchDto));
  }

  @PostMapping("/department/total-ticket")
  public ResponseEntity<ApiResponse<List<TotalTicketDepartmentWiseResponse>>> getDepartmentWiseTotalTicket(
      @RequestBody TicketSearchDto searchDto) {
    return responseFactory.getResponse(ticketDashboardService.getDepartmentWiseTotalTicket(searchDto));
  }

}
