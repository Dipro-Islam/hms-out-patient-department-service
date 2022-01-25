package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.dto.TicketRequest;
import co.egen.somch.opd.service.TicketService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;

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
//    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> saveTicket(@Valid @RequestBody TicketRequest ticketRequest) {
        try {
            return responseFactory.saveResponse("ticket save success", ticketService.saveTicket(ticketRequest));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in Lookup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    
    @GetMapping()
    public ResponseEntity<?> getAllTicket(@RequestParam(defaultValue = "0") Integer page,
                                    @RequestParam(defaultValue = "10") Integer size) {
        try {
            if (Objects.nonNull(page)) {
                return responseFactory.getResponse(ticketService.getAllPagedTicket(page, size));
            } else {
                return responseFactory.getResponse(ticketService.getAllTicketList());
            }
        } catch (Exception e) {
            log.error("Error in getting active grant service unit list {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
        
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<?> getTicketById(@PathVariable("id") String id) {
        try {
            return responseFactory.getResponse(ticketService.getTicketById(id));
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
    public ResponseEntity<?> updateTicketById(
            @PathVariable("id") String id,
            @Valid @RequestBody TicketRequest ticketRequest) {
        try {
            ticketService.updateTicketById(id, ticketRequest);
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
