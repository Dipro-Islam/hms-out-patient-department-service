package co.egen.somch.opd.controller;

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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping(path = "/prescription-report")
@RequiredArgsConstructor
@Slf4j
public class PrescriptionReportController {

    private final ApiResponseEntityFactory responseFactory;
    private final PrescriptionReportService prescriptionReportService;

    @GetMapping("/print-general-prescription")
    public ResponseEntity<?> printGeneralPrescription(@RequestParam("id") String id) {
        try {
            String fileName = UUID.randomUUID().toString().concat(".pdf");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", fileName);

            return ResponseEntity.status(HttpStatus.OK).headers(headers)
                    .body(prescriptionReportService.printGeneralPrescription(id));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound();
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in PrescriptionReportController:printGeneralPrescription {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @GetMapping("/print-emergency-prescription")
    public ResponseEntity<?> printEmergencyPrescription(@RequestParam("id") String id) {
        try {
            String fileName = UUID.randomUUID().toString().concat(".pdf");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", fileName);

            return ResponseEntity.status(HttpStatus.OK).headers(headers)
                    .body(prescriptionReportService.printEmergencyPrescription(id));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound();
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in PrescriptionReportController:printEmergencyPrescription {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @GetMapping("/print-eye-prescription")
    public ResponseEntity<?> printEyePrescription(@RequestParam("id") String id) {
        try {
            String fileName = UUID.randomUUID().toString().concat(".pdf");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", fileName);

            return ResponseEntity.status(HttpStatus.OK).headers(headers)
                    .body(prescriptionReportService.printEyePrescription(id));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound();
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in PrescriptionReportController:printEyePrescription {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @GetMapping("/print-eye-prescription/spectacles")
    public ResponseEntity<?> printEyePrescriptionSpectacles(@RequestParam("id") String id) {
        try {
            String fileName = UUID.randomUUID().toString().concat(".pdf");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", fileName);

            return ResponseEntity.status(HttpStatus.OK).headers(headers)
                .body(prescriptionReportService.printEyePrescriptionSpectacles(id));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound();
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in PrescriptionReportController:printEyePrescriptionSpectacles {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @GetMapping("/print-dental-prescription")
    public ResponseEntity<?> printDentalPrescription(@RequestParam("id") String id) {
        try {
            String fileName = UUID.randomUUID().toString().concat(".pdf");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", fileName);

            return ResponseEntity.status(HttpStatus.OK).headers(headers)
                    .body(prescriptionReportService.printDentalPrescription(id));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound();
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in PrescriptionReportController:printDentalPrescription {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @GetMapping("/print-therapy-prescription")
    public ResponseEntity<?> printTherapyPrescription(@RequestParam("id") String id) {
        try {
            String fileName = UUID.randomUUID().toString().concat(".pdf");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", fileName);

            return ResponseEntity.status(HttpStatus.OK).headers(headers)
                    .body(prescriptionReportService.printTherapyPrescription(id));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound();
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in PrescriptionReportController:printTherapyPrescription {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
}
