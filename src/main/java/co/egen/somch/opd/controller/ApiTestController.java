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

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.time.LocalDateTime;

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

  @PostMapping("/test-with-out-auth")
  public ResponseEntity<String> test() {
    return new ResponseEntity<>(profile, new HttpHeaders(), HttpStatus.OK);
  }


  @GetMapping("/test-with-out-auth-2")
  public ResponseEntity<String> getTest() {
    try {
      return new ResponseEntity<>(
        "server name " + InetAddress.getLocalHost().getHostName()
          + " time " + LocalDateTime.now(),
        new HttpHeaders(), HttpStatus.OK);
    } catch (UnknownHostException e) {
      throw new RuntimeException(e);
    }
  }

}
