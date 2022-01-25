package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, String> {
}
