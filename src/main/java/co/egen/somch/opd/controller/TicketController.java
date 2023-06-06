package co.egen.somch.opd.controller;

import co.egen.somch.common.dto.opd_service.TicketDto;
import co.egen.somch.common.exception.BadRequestHandler;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.ShurjoPaymentVerifyDto;
import co.egen.somch.opd.controller.request_dto.TicketSearchDto;
import co.egen.somch.opd.controller.response_dto.TicketResponse;
import co.egen.somch.opd.service.TicketService;
import co.egen.somch.opd.shurjopay.ShurjoPayPaymentResponse;
import co.egen.somch.opd.shurjopay.ShurjoPaymentRetryResponse;
import co.egen.somch.opd.shurjopay.ShurjoPaymentVerifyRequest;
import co.egen.somch.opd.shurjopay.ShurjoPaymentVerifyResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;
import java.util.UUID;

@RestController
@RequestMapping(path = "/ticket")
@RequiredArgsConstructor
@Slf4j
public class TicketController extends BadRequestHandler {

    private final ApiResponseEntityFactory responseFactory;
    private final TicketService ticketService;

    @PostMapping()
    public ResponseEntity<ApiResponse<TicketResponse>> save(@Valid @RequestBody TicketDto ticketDto) {
        return responseFactory.saveResponse("Data Saved Successfully.",
                ticketService.saveTicket(ticketDto));
    }

    @PostMapping("/save/by-patient")
    public ResponseEntity<ApiResponse<ShurjoPayPaymentResponse>> saveTicketByPatient(@Valid @RequestBody TicketDto ticketDto) {
        try {
            return responseFactory.saveResponse("Data Saved Successfully.",
                    ticketService.saveTicketByPatient(ticketDto));
        } catch (Exception e) {
            e.printStackTrace();
            throw new UserInformException("error..");
        }
    }

    @PutMapping("/on-pay/by-patient")
    public ResponseEntity<ApiResponse<ShurjoPaymentVerifyResponse>> paymentVerify(
            @Valid @RequestBody ShurjoPaymentVerifyRequest paymentVerifyDto) {

        return responseFactory.getResponse(ticketService.onlinePayTicketByPatient(paymentVerifyDto));
    }

    @PutMapping("/on-retry/by-patient")
    public ResponseEntity<ApiResponse<ShurjoPaymentRetryResponse>> paymentRetry(
            @Valid @RequestBody ShurjoPaymentVerifyRequest paymentVerifyDto) {

        return responseFactory.getResponse(ticketService.paymentRetryByPatient(paymentVerifyDto));
    }

    @PutMapping()
    public ResponseEntity<ApiResponse<TicketResponse>> update(
            @RequestParam String id,
            @Valid @RequestBody TicketDto ticketDto) {
        return responseFactory.updateResponse("Successfully Updated",
                ticketService.updateTicketById(id, ticketDto));
    }

    @PostMapping("/search")
    public ResponseEntity<ApiResponse<Page<TicketResponse>>> searchTicket(@RequestBody TicketSearchDto searchDto) {
        if (Objects.isNull(searchDto.getPage())) {
            throw new UserInformException("Page must be not null");
        }
        if (Objects.isNull(searchDto.getSize()) || searchDto.getSize() > 300) {
            throw new UserInformException("Size must be from 0 to 300");
        }
        return responseFactory.getResponse(ticketService.searchTicketPage(searchDto));

    }

    @PostMapping("/patient/search")
    public ResponseEntity<ApiResponse<Page<TicketResponse>>> searchTicketForSearch(@RequestBody TicketSearchDto searchDto) {

        if (Objects.isNull(searchDto.getPage())) {
            throw new UserInformException("Page must be not null");
        }
        if (Objects.isNull(searchDto.getSize()) || searchDto.getSize() > 300) {
            throw new UserInformException("Size must be from 0 to 300");
        }
        return responseFactory.getResponse(ticketService.searchTicketPageForPatient(searchDto));
    }

    @PostMapping("/download-registration-ticket")
    public ResponseEntity<?> generateRegistrationTicket(@RequestBody TicketSearchDto searchDto) {
        try {
            String fileName = UUID.randomUUID().toString().concat(".pdf");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", fileName);
            return ResponseEntity.status(HttpStatus.OK).headers(headers)
                    .body(ticketService.generateRegistrationTicket(searchDto));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound();
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in TicketController:: generateRegistrationTicket [{}]", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PostMapping("/generate-emergency-ticket-collection-summary-report")
    public ResponseEntity<?> generateEmergencyTicketCollectionSummaryReport(@RequestBody TicketSearchDto searchDto) {
        try {
            String fileName = UUID.randomUUID().toString().concat(".pdf");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", fileName);
            return ResponseEntity.status(HttpStatus.OK).headers(headers)
                    .body(ticketService.generateEmergencyTicketCollectionSummaryReport(searchDto));
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in TicketController:: generateEmergencyTicketCollectionSummaryReport [{}]", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }


    @PostMapping("/download-emergency-registration-ticket")
    public ResponseEntity<?> generateEmergencyRegistrationTicket(@RequestBody TicketSearchDto searchDto) {
        try {
            String fileName = UUID.randomUUID().toString().concat(".pdf");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", fileName);
            return ResponseEntity.status(HttpStatus.OK).headers(headers)
                    .body(ticketService.generateEmergencyRegistrationTicket(searchDto));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound();
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in TicketController:: generateEmergencyRegistrationTicketWithAppointmentSlip [{}]", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

}
