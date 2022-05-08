package co.egen.somch.opd.service.common;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class EntityValidationService {
    private final TicketRepository ticketRepository;
    private final AppointmentRepository appointmentRepository;
    private final OpdLookupRepository lookupRepository;
    private final OpdLookupDetailRepository lookupDetailRepository;
    private final AllergySetupRepository allergySetupRepository;

    @Autowired
    public EntityValidationService(TicketRepository ticketRepository, AppointmentRepository appointmentRepository, OpdLookupRepository lookupRepository, OpdLookupDetailRepository lookupDetailRepository, AllergySetupRepository allergySetupRepository) {
        this.ticketRepository = ticketRepository;
        this.appointmentRepository = appointmentRepository;
        this.lookupRepository = lookupRepository;
        this.lookupDetailRepository = lookupDetailRepository;
        this.allergySetupRepository = allergySetupRepository;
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

    public OpdLookup validateLookup(String id) {
        Objects.requireNonNull(id);
        return lookupRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Lookup not found with id: [%s]", id)));
    }

    public OpdLookupDetail validateLookupDetail(String id) {
        Objects.requireNonNull(id);
        return lookupDetailRepository.findById(id)
            .orElseThrow(() -> new NotFoundException(String
                .format("LookupDetail not found with id: [%s]", id)));
    }

    public AllergySetup validateAllergySetup(String id) {
        Objects.requireNonNull(id);
        return allergySetupRepository.findById(id)
            .orElseThrow(() -> new NotFoundException(String
                .format("AllergySetup not found with id: [%s]", id)));
    }
}
