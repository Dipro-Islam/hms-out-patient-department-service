package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.TicketResponse;
import co.egen.somch.opd.entity.Ticket;

public class TicketTransform {
    public static TicketResponse convertToResponse(Ticket ticket, TicketResponse response) {
        response.setId(ticket.getId());
        return response;
    }
}
