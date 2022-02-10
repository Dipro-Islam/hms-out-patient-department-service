package co.egen.somch.opd.service.common;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.repository.AppointmentRepository;
import co.egen.somch.opd.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class EntityValidationService {
    private final TicketRepository ticketRepository;
    private final AppointmentRepository appointmentRepository;

    @Autowired
    public EntityValidationService(TicketRepository ticketRepository, AppointmentRepository appointmentRepository) {
        this.ticketRepository = ticketRepository;
        this.appointmentRepository = appointmentRepository;
    }

    public Ticket validateTicket(String id) {
        Objects.requireNonNull(id);
        return ticketRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Ticket not found with id: [%s]", id)));
    }

    public Appointment validateAppointment(String id) {
        Objects.requireNonNull(id);
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Appointment not found with id: [%s]", id)));
    }
}
