package co.egen.somch.opd.service.query;

import co.egen.somch.opd.controller.request_dto.TicketSearchDto;
import co.egen.somch.opd.entity.QTicket;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.service.predicate.TicketPredicateService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketQueryService {

  private final EntityManager entityManager;

  public List<Ticket> searchList(TicketSearchDto searchDto) {
    final QTicket ticket = QTicket.ticket;
    return new JPAQuery<Ticket>(entityManager).from(ticket)
        .where(TicketPredicateService.getTicketPredicate(searchDto))
        .fetch();
  }

  public List<Ticket> getTicketList(TicketSearchDto searchDto) {
    Predicate predicate = TicketPredicateService
        .printEmergencyTicketCollectionDetailReport(searchDto);

    final QTicket ticket = QTicket.ticket;
    return new JPAQuery<Ticket>(entityManager)
        .from(ticket)
        .where(predicate)
        .fetch();
  }

  public Long getTotalTicketCount(TicketSearchDto searchDto) {
    final QTicket qTicket = QTicket.ticket;
    return new JPAQueryFactory(entityManager)
      .select(qTicket.count())
      .from(qTicket)
      .where(TicketPredicateService.getTicketPredicate(searchDto))
      .fetchOne();
  }
}
