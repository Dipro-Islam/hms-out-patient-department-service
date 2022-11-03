package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.service.AppointmentService;
import co.egen.somch.opd.service.TicketService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping()
@Slf4j
@RequiredArgsConstructor
public class ApiTestController {

  private final ApiResponseEntityFactory responseFactory;
  private final TicketService ticketService;

  private final AppointmentService appointmentService;



  @Value("${spring.profiles.active}")
  private String profile;

  @PostMapping("/test")
  public ResponseEntity<String> test() {
    return new ResponseEntity<>(profile, new HttpHeaders(), HttpStatus.OK);
  }

  @PostMapping(path = "/test1")
  public ResponseEntity<ApiResponse<String>> test1() {
    try {
      return responseFactory.getResponse("test1 success");
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in save ticket {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping(path = "/test1/{id}")
  public ResponseEntity<ApiResponse<String>> test11(@PathVariable String id) {
    try {
      System.out.println("id:"+id);
      return responseFactory.getResponse(id);
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in save ticket {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping(path = "/test1/1")
  public ResponseEntity<ApiResponse<String>> test12() {
    try {
      return responseFactory.getResponse("1");
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in save ticket {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }



  //todo need to remove the endpoint. use it with caution. do not use it on production.
  @GetMapping("/updateAllAppointmentDateToToday")
  public ResponseEntity<ApiResponse<Object>> updateAllAppointmentDateToToday() {
    try {
      appointmentService.updateAllAppointmentDateToToday();
      return responseFactory.updateResponse("Successfully Updated");
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in updating appointment {}", e.getMessage());
      return responseFactory.errorResponse("Failed to Update. Please try again.");
    }
  }
}
