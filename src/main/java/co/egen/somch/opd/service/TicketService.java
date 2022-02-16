package co.egen.somch.opd.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.service.ReportService;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.constant.AppointmentType;
import co.egen.somch.opd.constant.SortOrder;
import co.egen.somch.opd.constant.TicketSortKey;
import co.egen.somch.opd.constant.TicketType;
import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.controller.request_dto.TicketRequest;
import co.egen.somch.opd.controller.response_dto.TicketResponse;
import co.egen.somch.opd.controller.request_dto.TicketSearchDto;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.repository.TicketRepository;
import co.egen.somch.opd.service.transform.AppointmentTransform;
import co.egen.somch.opd.service.transform.TicketTransform;
import com.querydsl.core.types.Predicate;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ResourceUtils;

import javax.imageio.ImageIO;
import java.io.File;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.predicate.TicketPredicateService.getTicketPredicate;

@Service
@Transactional
public class TicketService {

    private final TicketRepository ticketRepository;
    private final TicketTransform ticketTransform;
    private final ReportService reportService;
    private final AppointmentTransform appointmentTransform;

    @Autowired
    public TicketService(TicketRepository ticketRepository, TicketTransform ticketTransform,
                         ReportService reportService, AppointmentTransform appointmentTransform) {
        this.ticketRepository = ticketRepository;
        this.ticketTransform = ticketTransform;
        this.reportService = reportService;
        this.appointmentTransform = appointmentTransform;
    }

    public TicketResponse saveTicket(TicketRequest ticketRequest) {
        TicketResponse response = ticketTransform.prepareTicketResponse(ticketRequest);
        Ticket ticket = ticketRepository.save(new ModelMapper().map(response, Ticket.class));
        response.setId(ticket.getId());
        return response;
    }

    public TicketResponse getTicketById(String id) throws Exception {
        Ticket ticket = ticketRepository.findById(id).orElseThrow(() -> new Exception("Ticket not found"));
        return ticketTransform.prepareTicketResponse(ticket, ticket.getType());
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
        AppointmentSearchDto searchDto = AppointmentSearchDto.builder().ticketId(id).build();
        Iterable<Appointment> iterable = appointmentTransform.retrieveAppointments(searchDto);
        List<Appointment> appointmentList = appointmentTransform.convertToAppointmentList(iterable);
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
        return ticketTransform.prepareTicketResponse(ref.updatedTicket, ref.updatedTicket.getType());
    }

    public Page<TicketResponse> getAllTicketList() {
        List<TicketResponse> resultList= ticketRepository.findAll().stream()
                .map(t -> ticketTransform.prepareTicketResponse(t, t.getType()))
                .collect(Collectors.toList());
        return new PageImpl<>(resultList);
    }

    public Page<TicketResponse> searchTicket(TicketSearchDto searchDto) {
        Predicate predicate = getTicketPredicate(searchDto);
        Pageable pageable = getPageable(searchDto);
        Page<Ticket> resultPageList = ticketRepository.findAll(predicate, pageable);
        var resultList = resultPageList.getContent().stream()
                .map(t -> ticketTransform.prepareTicketResponse(t, t.getType()))
                .collect(Collectors.toList());
        return new PageImpl<>(resultList, pageable, resultPageList.getTotalElements());
    }

    public byte[] generateRegistrationTicket(String id, String ticketType) throws Exception {
        String jasperBuildFileLocation;
        if (ticketType.equals("bn")) {
            jasperBuildFileLocation = "/reports/jrxml/opd_registration_ticket_bn.jrxml";
        } else if (ticketType.equals("en")) {
            jasperBuildFileLocation = "/reports/jrxml/opd_registration_ticket_en.jrxml";
        } else {
            return new byte[0];
        }
        TicketResponse ticketResponse = getTicketById(id);
        Map<String, Object> params = new HashMap<>();
        String somchLogo = ResourceUtils.getFile("classpath:reports/images/somch_logo.png").getAbsolutePath();
        String eGenerationLogo = ResourceUtils.getFile("classpath:reports/images/eGeneration.png").getAbsolutePath();
        String marsLogo = ResourceUtils.getFile("classpath:reports/images/mars.png").getAbsolutePath();
        params.put("somchLogo", ImageIO.read(new File(somchLogo)));
        params.put("eGenerationLogo", ImageIO.read(new File(eGenerationLogo)));
        params.put("marsLogo", ImageIO.read(new File(marsLogo)));
        params.put("appointmentDate", DateUtility.getStringFromDateTime(LocalDateTime.now(), "dd-MM-yyyy"));
        params.put("preparedAt", DateUtility.getStringFromDateTime(LocalDateTime.now(), "dd-MM-yyyy, hh:mm a"));
        params.put("preparedBy", "system admin");
        return reportService.generateByte(jasperBuildFileLocation, params, new JRBeanCollectionDataSource(Collections.singleton(ticketResponse)));
    }

    private String convertToSortKey(String key) {
        return TicketSortKey.sortKeyMap.get(key);
    }

    private Pageable getPageable(TicketSearchDto searchDto) {
        Pageable pageable;
        if (Objects.nonNull(searchDto.getSortKey())) {
            Sort sortCriteria;
            if (searchDto.getSortOrder().equals(SortOrder.DESC.getParamSortOrder())) {
                sortCriteria = Sort.by(convertToSortKey(searchDto.getSortKey())).descending();
            } else {
                sortCriteria = Sort.by(convertToSortKey(searchDto.getSortKey())).ascending();
            }
            pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize(), sortCriteria);
        } else {
            pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize());
        }
        return pageable;
    }
}
