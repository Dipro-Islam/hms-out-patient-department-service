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
import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
@Slf4j
public class AppointmentService {
    public static final String SI = "SI";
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
        LocalDate dt = LocalDate.parse(appointmentRequest.getAppointmentDate());
        AppointmentResponse response = prepareAppointmentResponse(appointmentRequest, ticket, getSerialNo(appointmentRequest, dt));
        Appointment appointment = new ModelMapper().map(response, Appointment.class);
        appointment.setAppointmentDate(dt);
        return appointmentRepository.save(appointment);
    }

    private String getSerialNo(AppointmentRequest appointmentRequest, LocalDate dt) {
        List<Appointment> appointmentList = appointmentRepository.findByRoomIdAndAppointmentDate(appointmentRequest.getRoomId(), dt);
        return SI + (appointmentList.size() + 1);
    }

    private AppointmentResponse prepareAppointmentResponse(AppointmentRequest appointmentRequest, Ticket ticket, String serialNo) {
        return AppointmentResponse.builder()
                .serialNo(serialNo)
                .ticketId(appointmentRequest.getTicketId())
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
