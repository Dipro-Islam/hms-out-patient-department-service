package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.dto.AppointmentRequest;
import co.egen.somch.opd.dto.TicketRequest;
import co.egen.somch.opd.service.AppointmentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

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
}
