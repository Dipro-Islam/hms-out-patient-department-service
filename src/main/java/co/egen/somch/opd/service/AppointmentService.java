package co.egen.somch.opd.service;

import co.egen.somch.opd.constant.AppointmentType;
import co.egen.somch.opd.dto.AppointmentRequest;
import co.egen.somch.opd.dto.AppointmentResponse;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.repository.AppointmentRepository;
import co.egen.somch.opd.repository.TicketRepository;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

@Service
@Transactional
@Slf4j
public class AppointmentService {
    private final EntityManager entityManager;
    private final TicketRepository ticketRepository;
    private final AppointmentRepository appointmentRepository;

    public AppointmentService(EntityManager entityManager, TicketRepository ticketRepository, AppointmentRepository appointmentRepository) {
        this.entityManager = entityManager;
        this.ticketRepository = ticketRepository;
        this.appointmentRepository = appointmentRepository;
    }

    public Appointment saveAppointment(AppointmentRequest appointmentRequest) {
        Ticket ticket = ticketRepository.getById(appointmentRequest.getTicketId());
        AppointmentResponse response = prepareAppointmentResponse(appointmentRequest, ticket);
        return appointmentRepository.save(new ModelMapper().map(response, Appointment.class));
    }

    private AppointmentResponse prepareAppointmentResponse(AppointmentRequest appointmentRequest, Ticket ticket) {
        return AppointmentResponse.builder()
                .ticketId(appointmentRequest.getTicketId())
                .serialNo("S1") //todo date wise + room count + 1
                .roomId(appointmentRequest.getRoomId())
                .roomName("roomName")// todo call api room(GET)
                .majorComplaint(appointmentRequest.getMajorComplaint())
                .appointmentDate(appointmentRequest.getAppointmentDate())
                .appointmentStatus(AppointmentType.PENDING.getValue())
                .patientRegId(ticket.getPatientRegId())
                .patientName("patientName") // todo call api patientInfo(GET)
                .age(30)// todo call api patientInfo(GET)
                .gender("male")// todo call api patientInfo(GET)
                .departmentId(ticket.getDepartmentId())
                .departmentName("departmentName") //todo call api department(GET)
                .build();
    }
}
