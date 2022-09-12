package co.egen.somch.opd.controller;

import co.egen.somch.common.dto.opd_service.AppointmentDto;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.controller.request_dto.AppointmentStatusUpdateDto;
import co.egen.somch.opd.controller.response_dto.AppointmentResponse;
import co.egen.somch.opd.controller.response_dto.AppointmentRoomSummeryResponse;
import co.egen.somch.opd.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@RestController
@RequestMapping(path = "/appointment", produces = {"application/json"})
@RequiredArgsConstructor
@Slf4j
public class AppointmentController {
    private final ApiResponseEntityFactory responseFactory;
    private final AppointmentService appointmentService;

    @PostMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<AppointmentResponse>> save(@Valid @RequestBody AppointmentDto appointmentDto) {
        try {
            return responseFactory.saveResponse(
                    "appointment save success", appointmentService.saveAppointment(appointmentDto));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in save appointment {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

/*    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<AppointmentResponse>> update(
            @PathVariable("id") String id,
            @Valid @RequestBody AppointmentDto appointmentDto) {
        try {
            return responseFactory.updateResponse("Successfully Updated", appointmentService.updateAppointmentById(id, appointmentDto));
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in updating appointment {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }*/


    @PutMapping("/updateStatus")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Object>> appointmentStatusUpdate(
            @Valid @RequestBody AppointmentStatusUpdateDto appointmentStatusUpdateDto) {
        try {

          appointmentService.appointmentStatusUpdate(appointmentStatusUpdateDto);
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

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<AppointmentResponse>> getById(@PathVariable("id") String id) {
        try {
            return responseFactory.getResponse(appointmentService.getAppointmentById(id));
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in getting appointment info by id {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PostMapping("/search")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Page<AppointmentResponse>>> searchAppointment(@RequestBody AppointmentSearchDto searchDto) {
        try {
          var departmentIdList = appointmentService.getAllDepartmentForLoginEmployee();
          if(departmentIdList.size() == 0){
            return responseFactory.getResponse(null);
          }
          searchDto.setDepartmentIdList(departmentIdList);

          if (Objects.nonNull(searchDto.getPage())) {
              return responseFactory.getResponse(appointmentService.searchAppointment(searchDto));
          } else {
              return responseFactory.getResponse(appointmentService.getAllAppointmentList(searchDto));
          }
        } catch (Exception e) {
          e.printStackTrace();
            log.error("Error in getting appointments info {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

  @GetMapping("/appointmentRoomSummery/department/{departmentId}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<List<AppointmentRoomSummeryResponse>>> appointmentRoomSummery(
    @PathVariable String departmentId) {
    try {
      return responseFactory.getResponse(
        appointmentService.appointmentRoomSummery(departmentId)
      );
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in getting appointmentRoomSummery by departmentId {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }


/*    @PostMapping("/search-appointed-patient")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> searchAppointedPatient(@Valid @RequestBody AppointmentSearchDto searchDto) {
        try {
            return responseFactory.getResponse(appointmentService.searchAppointedPatient(searchDto));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in save appointment {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }*/


    @GetMapping("/download-department-serial-slip/{id}")
    public ResponseEntity<?> getDepartmentSerialSlip(@PathVariable String id) {
        try {
            String fileName = UUID.randomUUID().toString().concat(".pdf");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", fileName);
            return ResponseEntity.status(HttpStatus.OK).headers(headers)
                    .body(appointmentService.generateDepartmentSerialSlip(id));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound();
        } catch (Exception e) {
            log.error("Error in department serial slip {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }


    //todo need to remove the endpoint. use it with caution. do not use it on production.
  @GetMapping("/updateAllAppointmentDateToToday")
  @PreAuthorize("hasAnyRole('system-admin')")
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

  @GetMapping("/download-ticket-appointment-slip/{id}")
  public ResponseEntity<?> downloadTicketAppointmentSlip(@PathVariable String id) {
    try {
      String fileName = UUID.randomUUID().toString().concat(".pdf");
      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_PDF);
      headers.setContentDispositionFormData("filename", fileName);
      return ResponseEntity.status(HttpStatus.OK).headers(headers)
          .body(appointmentService.generateTicketAppointmentSlip(id));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound();
    } catch (Exception e) {
      log.error("Error in department serial slip {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

}
