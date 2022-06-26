package co.egen.somch.opd.service.transform;


import co.egen.somch.common.dto.opd_service.TicketCollectionSummaryDto;
import co.egen.somch.opd.entity.Ticket;
import org.springframework.stereotype.Component;

@Component
public class TicketCollectionTransform {

    public TicketCollectionSummaryDto ticketCollectionSummaryDTO(Ticket ticket){
        TicketCollectionSummaryDto ticketCollectionSummaryDTO = new TicketCollectionSummaryDto();
        return null;
    }
}
