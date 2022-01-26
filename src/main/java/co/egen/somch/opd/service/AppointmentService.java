package co.egen.somch.opd.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.opd.constant.AppointmentType;
import co.egen.somch.opd.dto.AppointmentRequest;
import co.egen.somch.opd.dto.AppointmentResponse;
import co.egen.somch.opd.dto.Room;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.entity.QAppointment;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.registrationapi.RegistrationAPI;
import co.egen.somch.opd.repository.AppointmentRepository;
import co.egen.somch.opd.repository.TicketRepository;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
@Slf4j
public class AppointmentService {
    public static final String SI = "SI";
    private final EntityManager entityManager;
    private final TicketRepository ticketRepository;
    private final AppointmentRepository appointmentRepository;
    private final RegistrationAPI registrationAPI;

    public AppointmentService(EntityManager entityManager, TicketRepository ticketRepository, AppointmentRepository appointmentRepository, RegistrationAPI registrationAPI) {
        this.entityManager = entityManager;
        this.ticketRepository = ticketRepository;
        this.appointmentRepository = appointmentRepository;
        this.registrationAPI = registrationAPI;
    }

    public Appointment saveAppointment(AppointmentRequest appointmentRequest) {
        Ticket ticket = ticketRepository.getById(appointmentRequest.getTicketId());
        LocalDate dt = LocalDate.parse(appointmentRequest.getAppointmentDate());
        AppointmentResponse response = prepareAppointmentResponse(appointmentRequest, ticket, getSerialNo(appointmentRequest, dt), AppointmentType.PENDING.getValue());
        Appointment appointment = new ModelMapper().map(response, Appointment.class);
        appointment.setAppointmentDate(dt);
        return appointmentRepository.save(appointment);
    }

    public AppointmentResponse getAppointmentById(String id) throws Exception {
        Appointment appointment = appointmentRepository.findById(id).orElseThrow(() -> new Exception("Appointment not found"));
        return prepareAppointmentResponse(appointment);
    }

    public void updateAppointmentById(String id, AppointmentRequest appointmentRequest) {
        Optional<Appointment> appointmentOptional = appointmentRepository.findById(id);
        if (!appointmentOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Appointment not found with id [%s]", id));
        }
        AppointmentType appointmentType = AppointmentType.parse(appointmentRequest.getAppointmentStatus());
        LocalDate dt = LocalDate.parse(appointmentRequest.getAppointmentDate());

        appointmentOptional.ifPresent(a -> {
            a.setRoomId(appointmentRequest.getRoomId());
            a.setTicketId(appointmentRequest.getTicketId());
            a.setAppointmentDate(dt);
            a.setMajorComplaint(appointmentRequest.getMajorComplaint());
            a.setAppointmentStatus(appointmentType.getValue());
            appointmentRepository.save(a);
        });
    }

    public List<AppointmentResponse> getAllAppointmentList() {
        return appointmentRepository.findAll().stream()
                .map(t -> prepareAppointmentResponse(t))
                .collect(Collectors.toList());
    }

    public Page<AppointmentResponse> getAllPagedAppointment(int page, int size) {
        final QAppointment appointment = QAppointment.appointment;
        Pageable pageable = PageRequest.of(page, size);
        final JPAQuery<Appointment> query = new JPAQuery<>(entityManager);
        query.from(appointment)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());
        List<AppointmentResponse> appointmentResponseList = query.fetch().stream()
                .map(t -> prepareAppointmentResponse(t))
                .collect(Collectors.toList());
        return new PageImpl<>(appointmentResponseList, pageable, query.fetchCount());
    }

    private String getSerialNo(AppointmentRequest appointmentRequest, LocalDate dt) {
        List<Appointment> appointmentList = appointmentRepository.findByRoomIdAndAppointmentDate(appointmentRequest.getRoomId(), dt);
        return SI + (appointmentList.size() + 1);
    }

    private AppointmentResponse prepareAppointmentResponse(AppointmentRequest appointmentRequest, Ticket ticket, String serialNo, Integer appointmentStatus) {
        return AppointmentResponse.builder()
                .serialNo(serialNo)
                .ticketId(appointmentRequest.getTicketId())
                .roomId(appointmentRequest.getRoomId())
                .roomName(getRoomName(appointmentRequest.getRoomId()))
                .majorComplaint(appointmentRequest.getMajorComplaint())
                .appointmentDate(appointmentRequest.getAppointmentDate())
                .appointmentStatus(appointmentStatus)
                .patientRegId(ticket.getPatientRegId())
                .patientName("patientName") // todo call api patientInfo(GET)
                .age(30)// todo call api patientInfo(GET)
                .gender("male")// todo call api patientInfo(GET)
                .departmentId(ticket.getDepartmentId())
                .departmentName("departmentName") //todo call api department(GET)
                .build();
    }

    private AppointmentResponse prepareAppointmentResponse(Appointment appointment) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("YYYY-MM-dd");
        Ticket ticket = ticketRepository.getById(appointment.getTicketId());
        return AppointmentResponse.builder()
                .id(appointment.getId())
                .serialNo(appointment.getSerialNo())
                .ticketId(appointment.getTicketId())
                .roomId(appointment.getRoomId())
                .roomName(getRoomName(appointment.getRoomId()))
                .majorComplaint(appointment.getMajorComplaint())
                .appointmentDate(formatter.format(appointment.getAppointmentDate()))
                .appointmentStatus(appointment.getAppointmentStatus())
                .patientRegId(ticket.getPatientRegId())
                .patientName("patientName") // todo call api patientInfo(GET)
                .age(30)// todo call api patientInfo(GET)
                .gender("male")// todo call api patientInfo(GET)
                .departmentId(ticket.getDepartmentId())
                .departmentName("departmentName") //todo call api department(GET)
                .build();
    }

    private String getRoomName(String roomId) {
        LinkedHashMap roomApiResponse =(LinkedHashMap) registrationAPI.getRoomById(roomId).getBody();
        LinkedHashMap room =(LinkedHashMap) roomApiResponse.get("data");
        String roomName =(String) room.get("name");
        return roomName;
    }
}
