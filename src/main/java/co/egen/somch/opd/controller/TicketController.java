package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.TicketRequest;
import co.egen.somch.opd.controller.response_dto.TicketResponse;
import co.egen.somch.opd.controller.request_dto.TicketSearchDto;
import co.egen.somch.opd.service.TicketService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;
import java.util.UUID;

@RestController
@RequestMapping(path = "/ticket", produces = {"application/json"})
@Slf4j
public class TicketController {

    private final ApiResponseEntityFactory responseFactory;
    private final TicketService ticketService;

    public TicketController(ApiResponseEntityFactory responseFactory, TicketService ticketService) {
        this.responseFactory = responseFactory;
        this.ticketService = ticketService;
    }

    @PostMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<TicketResponse>> save(@Valid @RequestBody TicketRequest ticketRequest) {
        try {
            return responseFactory.saveResponse("ticket save success", ticketService.saveTicket(ticketRequest));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in save ticket {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<TicketResponse>> update(
            @PathVariable("id") String id,
            @Valid @RequestBody TicketRequest ticketRequest) {
        try {
            return responseFactory.updateResponse("Successfully Updated", ticketService.updateTicketById(id, ticketRequest));
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in updating ticket {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<TicketResponse>> getById(@PathVariable("id") String id) {
        try {
            return responseFactory.getResponse(ticketService.getTicketById(id));
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in getting ticket info by id {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PostMapping("/search")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Page<TicketResponse>>> searchTicket(@RequestBody TicketSearchDto searchDto) {
        try {
            if (Objects.nonNull(searchDto.getPage())) {
                return responseFactory.getResponse(ticketService.searchTicket(searchDto));
            } else {
                return responseFactory.getResponse(ticketService.getAllTicketList());
            }
        } catch (Exception e) {
            log.error("Error in getting all ticket {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PreAuthorize("hasAnyRole('system-admin')")
    @GetMapping("/download-registration-ticket/{id}/{ticketType}")
    public ResponseEntity<?> getDepartmentSerialSlip(@PathVariable String id, @PathVariable String ticketType) {
        try {
            String fileName = UUID.randomUUID().toString().concat(".pdf");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", fileName);
            return ResponseEntity.status(HttpStatus.OK).headers(headers)
                    .body(ticketService.generateRegistrationTicket(id, ticketType));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound();
        } catch (Exception e) {
            log.error("Error in registration ticket {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
}
