package co.egen.somch.opd.controller;

import co.egen.somch.common.enums.opd_service.PrescriptionType;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.service.PrescriptionReportService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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

    @GetMapping("/print-general-prescription/{id}/{prescriptionType}")
    public ResponseEntity<?> printGeneralPrescription(@PathVariable("id") String id, @PathVariable("prescriptionType") PrescriptionType prescriptionType) {
        try {
            String fileName = UUID.randomUUID().toString().concat(".pdf");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", fileName);

            return ResponseEntity.status(HttpStatus.OK).headers(headers)
                    .body(prescriptionReportService.printPrescriptionGeneral(id, prescriptionType));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound();
        } catch (Exception e) {
            log.error("Error in AppointmentReportController:generateTicketAppointmentDetailReport {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

}
