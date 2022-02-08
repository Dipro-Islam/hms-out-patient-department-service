package co.egen.somch.opd.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.opd.constant.AppointmentType;
import co.egen.somch.opd.constant.TicketType;
import co.egen.somch.opd.dto.TicketRequest;
import co.egen.somch.opd.dto.TicketResponse;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.entity.QTicket;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.proxy.registration_service.dto.PatientInfo;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.repository.AppointmentRepository;
import co.egen.somch.opd.repository.TicketRepository;
import com.querydsl.jpa.impl.JPAQuery;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.transform.TicketTransform.convertToResponse;

@Service
@Transactional
public class TicketService {

    private final EntityManager entityManager;
    private final TicketRepository ticketRepository;
    private final AppointmentRepository appointmentRepository;
    private final RegistrationSupport registrationSupport;

    @Autowired
    public TicketService(EntityManager entityManager, TicketRepository ticketRepository, AppointmentRepository appointmentRepository, RegistrationSupport registrationSupport) {
        this.entityManager = entityManager;
        this.ticketRepository = ticketRepository;
        this.appointmentRepository = appointmentRepository;
        this.registrationSupport = registrationSupport;
    }

    public TicketResponse saveTicket(TicketRequest ticketRequest) {
        TicketResponse response = prepareTicketResponse(ticketRequest);
        Ticket ticket = ticketRepository.save(new ModelMapper().map(response, Ticket.class));
        return convertToResponse(ticket, response);
    }

    public TicketResponse getTicketById(String id) throws Exception {
        Ticket ticket = ticketRepository.findById(id).orElseThrow(() -> new Exception("Ticket not found"));
        return prepareTicketResponse(ticket, ticket.getType());
    }

    public TicketResponse updateTicketById(String id, TicketRequest ticketRequest) {
        Optional<Ticket> ticketOptional = ticketRepository.findById(id);
        if (ticketOptional.isEmpty()) {
            throw new NotFoundException(String
                    .format("Ticket not found with id [%s]", id));
        }
        var ref = new Object() {
            Ticket updatedTicket;
        };
        AtomicReference<Integer> ticketType = new AtomicReference<>(TicketType.VALID.getValue());
        List<Appointment> appointmentList = appointmentRepository.findByTicketId(id);
        Optional<Appointment> appointmentOptional = appointmentList.stream()
                .filter(t -> !t.getAppointmentStatus().equals(AppointmentType.PENDING.getValue())
                        && !t.getAppointmentStatus().equals(AppointmentType.ABSENT.getValue())).findFirst();
        Optional.ofNullable(appointmentOptional);
        appointmentOptional.ifPresent(a -> {
            ticketType.set(TicketType.INVALID.getValue());
        });
        ticketOptional.ifPresent(t -> {
            t.setDepartmentId(ticketRequest.getDepartmentId());
            t.setPatientRegId(ticketRequest.getPatientRegId());
            t.setType(ticketType.get());
            t.setPrice(ticketRequest.getPrice());
            ref.updatedTicket = ticketRepository.save(t);
        });
        return prepareTicketResponse(ref.updatedTicket, ref.updatedTicket.getType());
    }

    public List<TicketResponse> getAllTicketList() {
        return ticketRepository.findAll().stream()
                .map(t -> prepareTicketResponse(t, t.getType()))
                .collect(Collectors.toList());
    }

    public Page<TicketResponse> getAllPagedTicket(int page, int size) {
        final QTicket ticket = QTicket.ticket;
        Pageable pageable = PageRequest.of(page, size);
        final JPAQuery<Ticket> query = new JPAQuery<>(entityManager);
        query.from(ticket)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());
        List<TicketResponse> ticketResponseList = query.fetch().stream()
                .map(t -> prepareTicketResponse(t, t.getType()))
                .collect(Collectors.toList());
        return new PageImpl<>(ticketResponseList, pageable, query.fetchCount());
    }

    private TicketResponse prepareTicketResponse(TicketRequest ticketRequest) {
        PatientInfo patientInfo = registrationSupport.getPatientRegInfo(PatientRegistrationSearch.builder()
                .registrationNo(ticketRequest.getPatientRegId())
                .build());
        return TicketResponse.builder()
                .departmentId(ticketRequest.getDepartmentId())
                .patientRegId(ticketRequest.getPatientRegId())
                .price(ticketRequest.getPrice())
                .departmentName(registrationSupport.getDepartmentName(ticketRequest.getDepartmentId()))
                .patientName(patientInfo.getPatientName())
                .age(patientInfo.getAge())
                .type(TicketType.VALID.getValue())
                .gender(patientInfo.getGenderName())
                .phone(patientInfo.getPhoneNumber())
                .district(patientInfo.getPermanentAddressDistrict())
                .upozila(patientInfo.getPresentAddressUpazila())
                .thana(patientInfo.getPresentAddressThana())
                .address(patientInfo.getPresentAddress())
                .patientType("General")// todo need to call api
                .build();
    }

    private TicketResponse prepareTicketResponse(Ticket ticket, Integer ticketType) {
        PatientInfo patientInfo = registrationSupport.getPatientRegInfo(PatientRegistrationSearch.builder()
                .registrationNo(ticket.getPatientRegId())
                .build());
        return TicketResponse.builder()
                .id(ticket.getId())
                .departmentId(ticket.getDepartmentId())
                .patientRegId(ticket.getPatientRegId())
                .price(ticket.getPrice())
                .type(ticketType)
                .departmentName(ticket.getDepartmentName())
                .patientName(patientInfo.getPatientName())
                .age(patientInfo.getAge())
                .gender(patientInfo.getGenderName())
                .phone(patientInfo.getPhoneNumber())
                .district(patientInfo.getPermanentAddressDistrict())
                .upozila(patientInfo.getPresentAddressUpazila())
                .thana(patientInfo.getPresentAddressThana())
                .address(patientInfo.getPresentAddress())
                .patientType("General")// todo need to call api
                .build();
    }
}
