package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, String> , QuerydslPredicateExecutor<Appointment> {
    List<Appointment> findByTicketId(String ticketId);

//    List<Appointment> findByRoomIdAndAppointmentDate(String roomId, LocalDateTime appointmentDate);

//    LinkedList<Appointment> findByAppointmentDate(LocalDateTime appointmentDate);

}
