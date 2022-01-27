package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.dto.AppointmentRequest;
import co.egen.somch.opd.dto.TicketRequest;
import co.egen.somch.opd.service.AppointmentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;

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
//    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> saveAppointment(@Valid @RequestBody AppointmentRequest appointmentRequest) {
        try {
            return responseFactory.saveResponse("appointment save success", appointmentService.saveAppointment(appointmentRequest));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in Lookup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @GetMapping()
    public ResponseEntity<?> getAllAppointment(@RequestParam(defaultValue = "0") Integer page,
                                          @RequestParam(defaultValue = "10") Integer size) {
        try {
            if (Objects.nonNull(page)) {
                return responseFactory.getResponse(appointmentService.getAllPagedAppointment(page, size));
            } else {
                return responseFactory.getResponse(appointmentService.getAllAppointmentList());
            }
        } catch (Exception e) {
            log.error("Error in getting active grant service unit list {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @GetMapping("/id/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> getAppointmentById(@PathVariable("id") String id) {
        try {
            return responseFactory.getResponse(appointmentService.getAppointmentById(id));
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in getting ticket info by id {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @PutMapping("/id/{id}")
//    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> updateAppointmentById(
            @PathVariable("id") String id,
            @Valid @RequestBody AppointmentRequest appointmentRequest) {
        try {
            appointmentService.updateAppointmentById(id, appointmentRequest);
            return responseFactory.success("Successfully Updated", HttpStatus.OK);
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in Lookup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
}
