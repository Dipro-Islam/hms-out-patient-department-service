package co.egen.somch.opd.service.transform;


import co.egen.somch.opd.dto.TicketCollectionSummaryDTO;
import co.egen.somch.opd.entity.Ticket;
import org.springframework.stereotype.Component;

@Component
public class TicketCollectionTransform {

    public TicketCollectionSummaryDTO ticketCollectionSummaryDTO(Ticket ticket){
        TicketCollectionSummaryDTO ticketCollectionSummaryDTO = new TicketCollectionSummaryDTO();
        return null;
    }
}
