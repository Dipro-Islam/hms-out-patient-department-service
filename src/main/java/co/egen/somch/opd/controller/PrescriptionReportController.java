package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.service.PrescriptionReportService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping(path = "/prescription-report", produces = {"application/json"})
@RequiredArgsConstructor
@Slf4j
public class PrescriptionReportController {

    private final ApiResponseEntityFactory responseFactory;
    private final PrescriptionReportService prescriptionReportService;

    @PostMapping("/print-general-prescription")
    public ResponseEntity<?> printGeneralPrescription() {
        try {
            String fileName = UUID.randomUUID().toString().concat(".pdf");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", fileName);

            return ResponseEntity.status(HttpStatus.OK).headers(headers)
                    .body(prescriptionReportService.printPrescriptionGeneral());
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound();
        } catch (Exception e) {
            log.error("Error in AppointmentReportController:generateTicketAppointmentDetailReport {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

}
