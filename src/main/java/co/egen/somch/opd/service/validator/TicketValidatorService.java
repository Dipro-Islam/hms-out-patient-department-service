package co.egen.somch.opd.service.validator;

import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class TicketValidatorService {

  private final TicketRepository ticketRepository;

  public Ticket ifFoundByIdReturnElseThrow(String id) {
    Objects.requireNonNull(id);
    return ticketRepository.findById(id)
        .orElseThrow(() -> new UserInformException(String
            .format("Ticket not found with id [%s] !!!", id)));
  }

  public void ifTicketNotPaidThrow(Ticket ticket) {
    Objects.requireNonNull(ticket);
    if(!ticket.getPaidFlag()) {
      throw new UserInformException(String
          .format("Ticket [%s] not paid.", ticket.getTicketNcId()));
    }
  }

}
