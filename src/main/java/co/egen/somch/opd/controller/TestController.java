package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.TicketSearchDto;
import co.egen.somch.opd.controller.response_dto.TicketResponse;
import co.egen.somch.common.dto.opd_service.TicketDto;
import co.egen.somch.opd.service.TicketService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;
import java.util.UUID;

@RestController
@RequestMapping()
@Slf4j
public class TestController {

  private final ApiResponseEntityFactory responseFactory;
  private final TicketService ticketService;

  public TestController(ApiResponseEntityFactory responseFactory, TicketService ticketService) {
    this.responseFactory = responseFactory;
    this.ticketService = ticketService;
  }

  @PostMapping(path = "/test")
  public ResponseEntity<ApiResponse<String>> test() {
    try {
      return responseFactory.getResponse("test success");
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in save ticket {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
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
}
