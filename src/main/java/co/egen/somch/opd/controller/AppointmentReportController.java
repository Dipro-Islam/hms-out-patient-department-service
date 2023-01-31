package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.controller.request_dto.TicketSearchDto;
import co.egen.somch.opd.service.AppointmentReportService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping(path = "/appointment-report")
@AllArgsConstructor
@Slf4j
public class AppointmentReportController {

    private final ApiResponseEntityFactory responseFactory;
    private final AppointmentReportService appointmentReportService;

    @PostMapping("/generate-ticket-appointment-detail-report")
    public ResponseEntity<?> generateTicketAppointmentDetailReport(@RequestBody AppointmentSearchDto searchDto) {
        try {
            String fileName = UUID.randomUUID().toString().concat(".pdf");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", fileName);

            return ResponseEntity.status(HttpStatus.OK).headers(headers)
                    .body(appointmentReportService.generateTicketAppointmentDetailReport(searchDto));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound();
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in AppointmentReportController:generateTicketAppointmentDetailReport {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PostMapping("/generate-ticket-collection-summary-report")
    public ResponseEntity<?> generateTicketCollectionSummaryReport(@RequestBody AppointmentSearchDto searchDto) {
        try {
            String fileName = UUID.randomUUID().toString().concat(".pdf");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", fileName);

            return ResponseEntity.status(HttpStatus.OK).headers(headers)
                    .body(appointmentReportService.generateTicketSummaryReport(searchDto));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound();
        } catch (Exception e) {
            log.error("Error in AppointmentReportController:generateTicketAppointmentDetailReport {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }


    @PostMapping("/generate-ticket-appointment-summary-report")
    public ResponseEntity<?> generateTicketAppointmentSummaryReport(@RequestBody AppointmentSearchDto searchDto) {
        try {
            String fileName = UUID.randomUUID().toString().concat(".pdf");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", fileName);

            return ResponseEntity.status(HttpStatus.OK).headers(headers)
                    .body(appointmentReportService.generateTicketAppointmentSummaryReport(searchDto));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound();
        } catch (Exception e) {
            log.error("Error in AppointmentReportController:generateTicketAppointmentSummaryReport {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }


    @PostMapping("/generate-ticket-collection-detail-report")
    public ResponseEntity<?> generateTicketDetailReport(@RequestBody AppointmentSearchDto searchDto) {
        try {
            String fileName = UUID.randomUUID().toString().concat(".pdf");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", fileName);
            return ResponseEntity.status(HttpStatus.OK).headers(headers)
                    .body(appointmentReportService.generateTicketDetailReport(searchDto));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound();
        } catch (Exception e) {
            log.error("Error in AppointmentReportController:generateTicketAppointmentSummaryReport {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PostMapping("/print-emergency-department-patient-appointment-detail-report")
    public ResponseEntity<?> printEmergencyDepartmentPatientAppointmentDetailReport(@RequestBody AppointmentSearchDto searchDto) {
        try {
            String fileName = UUID.randomUUID().toString().concat(".pdf");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", fileName);
            return ResponseEntity.status(HttpStatus.OK).headers(headers)
                .body(appointmentReportService.printEmergencyDepartmentPatientAppointmentDetailReport(searchDto));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound();
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in AppointmentReportController:generateTicketAppointmentSummaryReport {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PostMapping("/print-emergency-department-patient-appointment-summary-report")
    public ResponseEntity<?> printEmergencyDepartmentPatientAppointmentSummaryReport(@RequestBody AppointmentSearchDto searchDto) {
        try {
            String fileName = UUID.randomUUID().toString().concat(".pdf");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", fileName);
            return ResponseEntity.status(HttpStatus.OK).headers(headers)
                .body(appointmentReportService.printEmergencyDepartmentPatientAppointmentSummaryReport(searchDto));
        } catch (Exception e) {
            log.error("Error in AppointmentReportController:printEmergencyDepartmentPatientAppointmentSummaryReport [{}]", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PostMapping("/print-emergency-ticket-collection-detail-report")
    public ResponseEntity<?> printEmergencyTicketCollectionDetailReport(@RequestBody TicketSearchDto searchDto) {
        try {
            String fileName = UUID.randomUUID().toString().concat(".pdf");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", fileName);
            return ResponseEntity.status(HttpStatus.OK).headers(headers)
                .body(appointmentReportService.printEmergencyTicketCollectionDetailReport(searchDto));
        } catch (Exception e) {
            log.error("Error in AppointmentReportController:printEmergencyDepartmentPatientAppointmentSummaryReport [{}]", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
}
