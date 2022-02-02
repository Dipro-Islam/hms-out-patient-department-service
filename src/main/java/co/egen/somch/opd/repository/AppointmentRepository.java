package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, String> {
    List<Appointment> findByTicketId(String ticketId);

    List<Appointment> findByRoomIdAndAppointmentDate(String roomId, LocalDateTime appointmentDate);

}
