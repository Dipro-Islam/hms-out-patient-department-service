package co.egen.somch.opd.controller;


import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.dto.TicketDto;
import co.egen.somch.opd.service.TicketService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;

@RestController
@RequestMapping(path = "/api/v1/opd/ticket", produces = {"application/json"})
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
    public ResponseEntity<?> save(@Valid @RequestBody TicketDto ticketDto) {
        try {
            return responseFactory.saveResponse("ticket save success", ticketService.saveTicket(ticketDto));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in Lookup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    
    @GetMapping()
    public ResponseEntity<?> getAll(@RequestParam(defaultValue = "0") Integer page,
                                    @RequestParam(defaultValue = "10") Integer size) {
        try {
            if (Objects.nonNull(page)) {
                return responseFactory.getResponse(ticketService.getAllTicketPage(page, size));
            } else {
                return responseFactory.getResponse(ticketService.getAllTicketList());
            }
        } catch (Exception e) {
            log.error("Error in getting active grant service unit list {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
        
    }



}
