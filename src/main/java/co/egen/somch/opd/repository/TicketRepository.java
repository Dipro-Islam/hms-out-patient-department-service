package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, String> , QuerydslPredicateExecutor<Ticket> {

  Optional<Ticket> findByTicketNcId(String ticketNcId);
  Optional<Ticket> findByOnlineTransactionId(String onlineTransactionId);
}
