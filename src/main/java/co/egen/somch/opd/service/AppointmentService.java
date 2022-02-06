package co.egen.somch.opd.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.opd.constant.AppointmentType;
import co.egen.somch.opd.constant.TicketType;
import co.egen.somch.opd.dto.AppointmentRequest;
import co.egen.somch.opd.dto.AppointmentResponse;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.entity.QAppointment;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.proxy.registration_service.dto.PatientInfo;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.repository.AppointmentRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.DateUtility.getDateTime;
import static co.egen.somch.common.utill.DateUtility.getStringFromDateTime;
import static co.egen.somch.opd.service.transform.AppointmentTransform.convertToResponse;

@Service
@Transactional
@Slf4j
public class AppointmentService {
    public static final String SI = "SI";
    public static final String YYYY_MM_DD = "yyyy-MM-dd HH:mm:ss";
    private final EntityManager entityManager;
    private final EntityValidationService entityValidationService;
    private final AppointmentRepository appointmentRepository;
    private final RegistrationSupport registrationSupport;

    public AppointmentService(EntityManager entityManager, EntityValidationService entityValidationService, AppointmentRepository appointmentRepository, RegistrationSupport registrationSupport) {
        this.entityManager = entityManager;
        this.entityValidationService = entityValidationService;
        this.appointmentRepository = appointmentRepository;
        this.registrationSupport = registrationSupport;
    }

    public AppointmentResponse saveAppointment(AppointmentRequest appointmentRequest) {
        Ticket ticket = entityValidationService.validateTicket(appointmentRequest.getTicketId());
        if(ticket.getType().equals(TicketType.INVALID.getValue())){
            throw new RuntimeException("ticket is invalid");
        }
        LocalDateTime dt = getDateTime(appointmentRequest.getAppointmentDate(), YYYY_MM_DD);
        AppointmentResponse response = prepareAppointmentResponse(appointmentRequest, ticket, getSerialNo(appointmentRequest, dt), AppointmentType.PENDING.getValue());
        Appointment appointment = new ModelMapper().map(response, Appointment.class);
        appointment.setAppointmentDate(dt);
        appointment = appointmentRepository.save(appointment);
        return convertToResponse(appointment, response);
    }

    public AppointmentResponse getAppointmentById(String id) throws Exception {
        Appointment appointment = appointmentRepository.findById(id).orElseThrow(() -> new Exception("Appointment not found"));
        return prepareAppointmentResponse(appointment);
    }

    public AppointmentResponse updateAppointmentById(String id, AppointmentRequest appointmentRequest) {
        Optional<Appointment> appointmentOptional = appointmentRepository.findById(id);
        if (!appointmentOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Appointment not found with id [%s]", id));
        }
        var ref = new Object() {
            Appointment updatedAppointment;
        };
        AppointmentType appointmentType = AppointmentType.parse(appointmentRequest.getAppointmentStatus());
        appointmentOptional.ifPresent(a -> {
            a.setRoomId(appointmentRequest.getRoomId());
            a.setTicketId(appointmentRequest.getTicketId());
            a.setAppointmentDate(getDateTime(appointmentRequest.getAppointmentDate(), YYYY_MM_DD));
            a.setMajorComplaint(appointmentRequest.getMajorComplaint());
            a.setAppointmentStatus(appointmentType.getValue());
            ref.updatedAppointment = appointmentRepository.save(a);
        });
        if(isAppointmentUsed(appointmentType)){
            Ticket ticket = entityValidationService.validateTicket(appointmentRequest.getTicketId());
            ticket.setType(TicketType.INVALID.getValue());
        }
        return  new ModelMapper().map(ref.updatedAppointment, AppointmentResponse.class);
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

    public List<AppointmentResponse> getAppointmentsByTicketId(String ticketId){
        List<Appointment> appointmentList = appointmentRepository.findByTicketId(ticketId);
        return appointmentList.stream().map(a -> prepareAppointmentResponse(a))
                .collect(Collectors.toList());
    }

    private String getSerialNo(AppointmentRequest appointmentRequest, LocalDateTime dt) {
        List<Appointment> appointmentList = appointmentRepository.findByRoomIdAndAppointmentDate(appointmentRequest.getRoomId(), dt);
        return SI + (appointmentList.size() + 1);
    }

    private AppointmentResponse prepareAppointmentResponse(AppointmentRequest appointmentRequest, Ticket ticket, String serialNo, Integer appointmentStatus) {
        PatientInfo patientInfo = registrationSupport.getPatientRegInfo(PatientRegistrationSearch.builder()
                .registrationNo(ticket.getPatientRegId())
                .build());
        return AppointmentResponse.builder()
                .serialNo(serialNo)
                .ticketId(appointmentRequest.getTicketId())
                .roomId(appointmentRequest.getRoomId())
                .roomName(registrationSupport.getRoomName(appointmentRequest.getRoomId()))
                .majorComplaint(appointmentRequest.getMajorComplaint())
                .appointmentDate(appointmentRequest.getAppointmentDate())
                .appointmentStatus(appointmentStatus)
                .patientRegId(ticket.getPatientRegId())
                .patientName(patientInfo.getPatientName())
                .age(patientInfo.getAge())
                .gender(patientInfo.getGenderName())
                .departmentId(ticket.getDepartmentId())
                .departmentName(registrationSupport.getDepartmentName(ticket.getDepartmentId()))
                .build();
    }

    private AppointmentResponse prepareAppointmentResponse(Appointment appointment) {
        Ticket ticket = entityValidationService.validateTicket(appointment.getTicketId());
        PatientInfo patientInfo = registrationSupport.getPatientRegInfo(PatientRegistrationSearch.builder()
                .registrationNo(ticket.getPatientRegId())
                .build());
        return AppointmentResponse.builder()
                .id(appointment.getId())
                .serialNo(appointment.getSerialNo())
                .ticketId(appointment.getTicketId())
                .roomId(appointment.getRoomId())
                .roomName(registrationSupport.getRoomName(appointment.getRoomId()))
                .majorComplaint(appointment.getMajorComplaint())
                .appointmentDate(getStringFromDateTime(appointment.getAppointmentDate(), YYYY_MM_DD))
                .appointmentStatus(appointment.getAppointmentStatus())
                .patientRegId(ticket.getPatientRegId())
                .patientName(patientInfo.getPatientName())
                .age(patientInfo.getAge())
                .gender(patientInfo.getGenderName())
                .departmentId(ticket.getDepartmentId())
                .departmentName(registrationSupport.getDepartmentName(ticket.getDepartmentId()))
                .build();
    }

    private boolean isAppointmentUsed(AppointmentType appointmentType) {
        return !appointmentType.getValue().equals(AppointmentType.PENDING.getValue())
                && !appointmentType.getValue().equals(AppointmentType.ABSENT.getValue());
    }
}
