package co.egen.somch.opd.controller;

import co.egen.somch.common.dto.opd_service.request_dto.PrescriptionSearchDto;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.service.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping(path = "/prescription-report")
@RequiredArgsConstructor
@Slf4j
public class PrescriptionReportController {

    private final ApiResponseEntityFactory responseFactory;
    private final PrescriptionGeneralReportService prescriptionGeneralReportService;
    private final PrescriptionEmergencyReportService prescriptionEmergencyReportService;
    private final PrescriptionEyeReportService prescriptionEyeReportService;
    private final PrescriptionEyeSpectacleReportService prescriptionEyeSpectacleReportService;
    private final PrescriptionDentalReportService prescriptionDentalReportService;
    private final PrescriptionTherapyReportService prescriptionTherapyReportService;
    private final PrescriptionIpdReportService prescriptionIpdReportService;
    private final PrescriptionNurseReportService prescriptionNurseReportService;

    @GetMapping("/print-general-prescription")
    public ResponseEntity<?> printGeneralPrescription(@RequestParam("id") String id) {
        try {
            String fileName = UUID.randomUUID().toString().concat(".pdf");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", fileName);

            return ResponseEntity.status(HttpStatus.OK).headers(headers)
                    .body(prescriptionGeneralReportService.printGeneralPrescription(id));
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
                    .body(prescriptionEmergencyReportService.printEmergencyPrescription(id));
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
                    .body(prescriptionEyeReportService.printEyePrescription(id));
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
                .body(prescriptionEyeSpectacleReportService.printEyePrescriptionSpectacles(id));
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
                    .body(prescriptionDentalReportService.printDentalPrescription(id));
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
                    .body(prescriptionTherapyReportService.printTherapyPrescription(id));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound();
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in PrescriptionReportController:printTherapyPrescription {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PostMapping("/generate-emergency-prescription-list-report")
    public ResponseEntity<?> generateEmergencyPrescriptionListReport(@RequestBody PrescriptionSearchDto searchDto) {
        try {
            String fileName = UUID.randomUUID().toString().concat(".pdf");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", fileName);
            return ResponseEntity.status(HttpStatus.OK).headers(headers)
              .body(this.prescriptionEmergencyReportService.generateEmergencyPrescriptionListReport(searchDto));
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in PrescriptionController:: generateEmergencyPrescriptionListReport [{}]", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @GetMapping("/print-ipd-prescription")
    public ResponseEntity<?> printIpdPrescription(@RequestParam("id") String id) {
        try {
            String fileName = UUID.randomUUID().toString().concat(".pdf");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", fileName);

            return ResponseEntity.status(HttpStatus.OK).headers(headers)
                .body(prescriptionIpdReportService.printIpdPrescription(id));
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in PrescriptionReportController:printGeneralPrescription {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @GetMapping("/print-discharge-summary")
    public ResponseEntity<?> printDischargeSummaryReport(@RequestParam("id") String id) {
        try {
            String fileName = UUID.randomUUID().toString().concat(".pdf");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", fileName);

            return ResponseEntity.status(HttpStatus.OK).headers(headers)
                .body(prescriptionIpdReportService.printDischargeSummaryReport(id));
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in PrescriptionReportController:printDischargeSummaryReport {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @GetMapping("/print-nurse-prescription")
    public ResponseEntity<?> printNursePrescription(@RequestParam("id") String id) {
        try {
            String fileName = UUID.randomUUID().toString().concat(".pdf");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", fileName);

            return ResponseEntity.status(HttpStatus.OK).headers(headers)
                .body(prescriptionNurseReportService.printNursePrescription(id));
        } catch (Exception e) {
            log.error("Error in PrescriptionReportController:printNursePrescription {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
}
