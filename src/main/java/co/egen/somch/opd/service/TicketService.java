package co.egen.somch.opd.service;

import co.egen.somch.common.service.ReportService;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.common.utill.StringUtil;
import co.egen.somch.opd.controller.request_dto.TicketSearchDto;
import co.egen.somch.opd.controller.response_dto.TicketResponse;
import co.egen.somch.opd.dto.TicketDto;
import co.egen.somch.opd.entity.QTicket;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.enums.SortOrder;
import co.egen.somch.opd.enums.TicketSortKey;
import co.egen.somch.opd.enums.TicketStatus;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegInfoDto;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.repository.TicketRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.transform.TicketTransform;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ResourceUtils;

import javax.imageio.ImageIO;
import javax.persistence.EntityManager;
import java.io.File;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import static co.egen.somch.opd.service.predicate.TicketPredicateService.getTicketPredicate;

@Service
@Transactional
@AllArgsConstructor
public class TicketService {

  private final EntityManager entityManager;
  private final TicketRepository ticketRepository;
  private final RegistrationSupport registrationSupport;
  private final ReportService reportService;
  private final EntityValidationService entityValidationService;

  public TicketResponse saveTicket(TicketDto ticketDto) {
    synchronized (this) {
      var patientRegInfoDto = this.getPatientRegInfoDto(
        PatientRegistrationSearch.builder()
          .patientRegId(ticketDto.getPatientRegId()).build()
      );
      ticketDto
        .setTicketId(this.generateTicketId())
        .setTicketStatus(TicketStatus.Valid);

      Ticket ticket = TicketTransform.prepareTicket(new Ticket(), ticketDto);
      ticket = ticketRepository.save(ticket);
      return TicketTransform.prepareTicketResponse(ticket, patientRegInfoDto);
    }
  }

  private String generateTicketId() {
    //todo: need to implement with distributed lock

    synchronized (this) {
      LocalDate localDate = LocalDate.now();
      String year = localDate.format(DateTimeFormatter.ofPattern("yy"));
      String month = localDate.format(DateTimeFormatter.ofPattern("MM"));
      String ticketValue = "T" + "01" + year + month;
      var ticketDb = this.getFirstTicketByTicketId(ticketValue);
      String ticketIdAuto;
      if (null != ticketDb) {
        ticketIdAuto = ticketValue + StringUtil.joinerStringLastPartIncrement(ticketDb.getTicketId(), 7, 1);
      } else {
        ticketIdAuto = ticketValue + StringUtil.intToZeroAddedString(1, 7);
      }
      return ticketIdAuto;
    }

  }

  private Ticket getFirstTicketByTicketId(String ticketValue) {
    synchronized (this) {
      final QTicket ticket = QTicket.ticket;
      final JPAQuery<Ticket> query = new JPAQuery<>(entityManager);

      return query.from(ticket)
        .where(
          ticket.ticketId.like("%" + ticketValue + "%")
        )
        .orderBy(ticket.ticketId.desc())
        .fetchFirst();
    }
  }

  public TicketResponse getTicketById(String id){
      var ticket = entityValidationService.validateTicket(id);
      var patientRegInfoDto = this.getPatientRegInfoDto(
        PatientRegistrationSearch.builder().patientRegId(ticket.getPatientRegId()).build()
      );
        return TicketTransform.prepareTicketResponse(ticket, patientRegInfoDto);
    }

    public TicketResponse updateTicketById(String id, TicketDto ticketDto) {
      var ticket = entityValidationService.validateTicket(id);

      var patientRegInfoDto = this.getPatientRegInfoDto(
        PatientRegistrationSearch.builder().patientRegId(ticketDto.getPatientRegId()).build()
      );


      /*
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
        });*/

      ticket.setPrice(ticketDto.getPrice());
      ticket.setDepartmentId(ticketDto.getDepartmentId());
      ticket.setDepartmentName(ticketDto.getDepartmentName());
      ticket.setChiefComplain(ticketDto.getChiefComplain());
      ticket.setTicketDate(ticketDto.getTicketDate() != null ? ticketDto.getTicketDate() : LocalDate.now());
      ticket.setTicketStatus(ticketDto.getTicketStatus());

      ticket = ticketRepository.save(ticket);

      return TicketTransform.prepareTicketResponse(ticket, patientRegInfoDto);
    }

  public Page<TicketResponse> searchTicketPage(TicketSearchDto searchDto) {
    Predicate predicate = getTicketPredicate(searchDto);
    Pageable pageable = getPageable(searchDto);
    Page<Ticket> ticketPage = ticketRepository.findAll(predicate, pageable);

    var patientRegIdList = ticketPage.getContent().stream()
      .map(ticket -> ticket.getPatientRegId())
      .distinct()
      .collect(Collectors.toList());

    var patientRegInfoDtoList = this.getPatientRegInfoList(
      PatientRegistrationSearch.builder().patientRegIdList(patientRegIdList).build()
    );
    var resultList =  ticketPage.getContent().stream()
      .map(ticket -> this.prepareTicketResponseDto(ticket, patientRegInfoDtoList))
      .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, ticketPage.getTotalElements());
  }

  public Page<TicketResponse> searchTicketList(TicketSearchDto searchDto) {

    Predicate predicate = getTicketPredicate(searchDto);
    List<Ticket> ticketList = StreamSupport.stream(
      ticketRepository.findAll(predicate).spliterator(), false
      )
      .collect(Collectors.toList());

    var patientRegIdList = ticketList.stream()
      .map(ticket -> ticket.getPatientRegId())
      .distinct()
      .collect(Collectors.toList());

    var patientRegInfoDtoList = this.getPatientRegInfoList(
      PatientRegistrationSearch.builder().patientRegIdList(patientRegIdList).build()
    );
    var resultList =  ticketList.stream()
      .map(ticket -> this.prepareTicketResponseDto(ticket, patientRegInfoDtoList))
      .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  private TicketResponse prepareTicketResponseDto(Ticket ticket, List<PatientRegInfoDto> patientRegInfoDtoList) {
    var patientRegInfoDto = patientRegInfoDtoList.stream()
      .filter(prid -> Objects.equals(prid.getPatientRegInfoBasicDto().getPatientRegId(),ticket.getPatientRegId()))
      .findFirst().get();
    return TicketTransform.prepareTicketResponse(ticket, patientRegInfoDto);
  }

  public PatientRegInfoDto getPatientRegInfoDto( PatientRegistrationSearch patientRegistrationSearch){
    return registrationSupport.getPatientRegInfo(patientRegistrationSearch);
  }

  public List<PatientRegInfoDto> getPatientRegInfoList( PatientRegistrationSearch patientRegistrationSearch){
    return registrationSupport.getPatientRegInfoList(patientRegistrationSearch);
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


  public boolean ticketValidityCheck(Ticket ticket) {
    //todo need to rewrite the service to check ticket Validity
    //Ticket ticket = entityValidationService.validateTicket(ticketId);
    if (Objects.equals(ticket.getTicketStatus(), TicketStatus.Valid)){
      return true;
    }
    return false;
  }

}
