package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.dto.AppointmentRequest;
import co.egen.somch.opd.dto.AppointmentResponse;
import co.egen.somch.opd.dto.RoomStatusResponse;
import co.egen.somch.opd.service.AppointmentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

@RestController
@RequestMapping(path = "/appointment", produces = {"application/json"})
@Slf4j
public class AppointmentController {
    private final ApiResponseEntityFactory responseFactory;
    private final AppointmentService appointmentService;

    @Autowired
    public AppointmentController(ApiResponseEntityFactory responseFactory, AppointmentService appointmentService) {
        this.responseFactory = responseFactory;
        this.appointmentService = appointmentService;
    }

    @PostMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<AppointmentResponse>> save(@Valid @RequestBody AppointmentRequest appointmentRequest) {
        try {
            return responseFactory.saveResponse(
                    "appointment save success", appointmentService.saveAppointment(appointmentRequest));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in save appointment {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<AppointmentResponse>> update(
            @PathVariable("id") String id,
            @Valid @RequestBody AppointmentRequest appointmentRequest) {
        try {
            return responseFactory.updateResponse("Successfully Updated", appointmentService.updateAppointmentById(id, appointmentRequest));
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in updating appointment {}", e.getMessage());
            return responseFactory.errorResponse("Error");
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

    @GetMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Object>> getAll(@RequestParam(defaultValue = "0") Integer page,
                                                      @RequestParam(defaultValue = "10") Integer size) {
        try {
            if (Objects.nonNull(page)) {
                return responseFactory.getResponse(appointmentService.getAllPagedAppointment(page, size));
            } else {
                return responseFactory.getResponse(appointmentService.getAllAppointmentList());
            }
        } catch (Exception e) {
            log.error("Error in getting active grant service unit list {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @GetMapping("ticketId/{ticketId}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<List<AppointmentResponse>>> getAllByTicketId(@PathVariable("ticketId") String ticketId) {
        try {
            return responseFactory.getResponse(appointmentService.getAppointmentsByTicketId(ticketId));
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in getting appointments info by ticketId {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }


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

    @PostMapping("/search")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> search(@Valid @RequestBody AppointmentSearchDto searchDto) {
        try {

            return responseFactory.getResponse(appointmentService.searchAppointedPatient(searchDto));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in save appointment {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @GetMapping("/room-status/date/{date}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Map<String, RoomStatusResponse>>> roomStatus(@PathVariable String date) {
        try {
                return responseFactory.getResponse(appointmentService.getAllRoomStatus(date));
        } catch (Exception e) {
            log.error("Error in getting active grant service unit list {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
}
