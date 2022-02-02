package co.egen.somch.opd.service.common;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class EntityValidationService {
    private final TicketRepository ticketRepository;

    @Autowired
    public EntityValidationService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public Ticket validateTicket(String id) {
        Objects.requireNonNull(id);
        return ticketRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Ticket not found with id: [%s]", id)));
    }
}
