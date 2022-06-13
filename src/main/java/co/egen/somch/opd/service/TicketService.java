package co.egen.somch.opd.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.service.ReportService;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.common.utill.StringUtil;
import co.egen.somch.opd.controller.request_dto.TicketSearchDto;
import co.egen.somch.opd.controller.response_dto.TicketResponse;
import co.egen.somch.opd.dto.TicketDto;
import co.egen.somch.opd.entity.QTicket;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.enums.TicketStatus;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegInfoDto;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.repository.TicketRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.enums.TicketSortKey;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ResourceUtils;

import javax.imageio.ImageIO;
import javax.persistence.EntityManager;
import java.io.File;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import static co.egen.somch.opd.service.common.Utils.getPageable;
import static co.egen.somch.opd.service.predicate.TicketPredicateService.getTicketPredicate;
import static co.egen.somch.opd.service.transform.TicketTransform.prepareTicket;
import static co.egen.somch.opd.service.transform.TicketTransform.prepareTicketResponse;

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

      if(patientCanBuyCheck(ticketDto)){
        synchronized (this) {
          var patientRegInfoDto = this.getPatientRegInfoDto(
            PatientRegistrationSearch.builder()
              .patientRegId(ticketDto.getPatientRegId()).build()
          );
          ticketDto
            .setTicketNcId(this.generateTicketNcId())
            .setTicketStatus(TicketStatus.Pending);

          Ticket ticket = prepareTicket(new Ticket(), ticketDto);
          ticket.setPatientId(patientRegInfoDto.getId());
          ticket.setPatientRegId(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRegId());
          ticket.setPhoneNumber(patientRegInfoDto.getPatientRegInfoContactDto().getPhoneNumber());

          ticket.setInvoiceNumber(this.generateInvoiceNumber());// todo need to get it from billing services
          ticket = ticketRepository.save(ticket);
          return prepareTicketResponse(ticket, patientRegInfoDto);
        }
      }else {
        //todo: need to throw custom exception in here
        throw new NotFoundException("Patient can not buy more then one ticket a day for " + ticketDto.getDepartmentName());
      }
    }

  private boolean patientCanBuyCheck(TicketDto ticketDto) {
      //one ticket daily
    /*if (CollectionUtils.isEmpty(this.patientDailyTicketList(ticketDto))) {
      return true;
    }*/

    //one ticket per department daily
    if (CollectionUtils.isEmpty(this.patientDepartmentWiseDailyTicketList(ticketDto))) {
      return true;
    }
    return false;
  }

  private List<Ticket> patientDepartmentWiseDailyTicketList(TicketDto ticketDto) {
    final QTicket ticket = QTicket.ticket;
    final JPAQuery<Ticket> query = new JPAQuery<>(entityManager);
    return query.from(ticket)
      .where(
        ticket.ticketDate.eq(LocalDate.now())
          .and(ticket.patientRegId.eq(ticketDto.getPatientRegId()))
          .and(ticket.departmentId.eq(ticketDto.getDepartmentId()))
          .and(ticket.enabled.eq(true))
          .and(ticket.ticketStatus.ne(TicketStatus.Invalid))
      )
      .fetch();
  }

  private List<Ticket> patientDailyTicketList(TicketDto ticketDto) {
    final QTicket ticket = QTicket.ticket;
    final JPAQuery<Ticket> query = new JPAQuery<>(entityManager);
    return query.from(ticket)
      .where(
        ticket.ticketDate.eq(LocalDate.now())
          .and(ticket.patientRegId.eq(ticketDto.getPatientRegId()))
          .and(ticket.enabled.eq(true))
      )
      .fetch();
  }

  private String generateInvoiceNumber() {
        //todo: get this invoice number from billing services
        return "I" + new Random().nextInt(1000);
    }

    private String generateTicketNcId() {
        //todo: need to implement with distributed lock

        synchronized (this) {
            LocalDate localDate = LocalDate.now();
            String year = localDate.format(DateTimeFormatter.ofPattern("yy"));
            String month = localDate.format(DateTimeFormatter.ofPattern("MM"));
            String ticketValue = "T" + "01" + year + month;
            var ticketDb = this.getFirstTicketByTicketNcId(ticketValue);
            String ticketIdAuto;
            if (null != ticketDb) {
                ticketIdAuto = ticketValue + StringUtil.joinerStringLastPartIncrement(ticketDb.getTicketNcId(), 7, 1);
            } else {
                ticketIdAuto = ticketValue + StringUtil.intToZeroAddedString(1, 7);
            }
            return ticketIdAuto;
        }

    }

    private Ticket getFirstTicketByTicketNcId(String ticketValue) {
        synchronized (this) {
            final QTicket ticket = QTicket.ticket;
            final JPAQuery<Ticket> query = new JPAQuery<>(entityManager);

            return query.from(ticket)
                    .where(
                            ticket.ticketNcId.like("%" + ticketValue + "%")
                    )
                    .orderBy(ticket.ticketNcId.desc())
                    .fetchFirst();
        }
    }

    public TicketResponse getTicketById(String id) {
        var ticket = entityValidationService.validateTicket(id);
        var patientRegInfoDto = this.getPatientRegInfoDto(
                PatientRegistrationSearch.builder().patientRegId(ticket.getPatientRegId()).build()
        );
        return prepareTicketResponse(ticket, patientRegInfoDto);
    }

    public TicketResponse updateTicketById(String id, TicketDto ticketDto) {
        var ticket = entityValidationService.validateTicket(id);

        var patientRegInfoDto = this.getPatientRegInfoDto(
                PatientRegistrationSearch.builder().patientRegId(ticketDto.getPatientRegId()).build()
        );

        ticket.setPrice(ticketDto.getPrice());
        ticket.setDepartmentId(ticketDto.getDepartmentId());
        ticket.setDepartmentName(ticketDto.getDepartmentName());
        ticket.setChiefComplain(ticketDto.getChiefComplain());
        ticket.setTicketDate(ticketDto.getTicketDate() != null ? ticketDto.getTicketDate() : LocalDate.now());
        ticket.setTicketStatus(ticketDto.getTicketStatus());
        ticket = ticketRepository.save(ticket);

        return prepareTicketResponse(ticket, patientRegInfoDto);
    }

    public Page<TicketResponse> searchTicketPage(TicketSearchDto searchDto) {
        Predicate predicate = getTicketPredicate(searchDto);
        Pageable pageable = getPageable(searchDto, TicketSortKey.sortKeyMap);

        final QTicket t = QTicket.ticket;
        final JPAQuery<Ticket> query = new JPAQuery<>(entityManager);
        Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(Ticket.class));
        var ticketList = querydsl.applySorting(pageable.getSort(), query)
                .from(t)
                .where(predicate)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset())
                .fetch();

        var patientRegIdList = ticketList.stream()
                .map(ticket -> ticket.getPatientRegId())
                .distinct()
                .collect(Collectors.toList());

        var patientRegInfoDtoList = this.getPatientRegInfoList(
                PatientRegistrationSearch.builder().patientRegIdList(patientRegIdList).build()
        );
        var resultList = ticketList.stream()
                .map(ticket -> this.prepareTicketResponseDto(ticket, patientRegInfoDtoList))
                .collect(Collectors.toList());

        return new PageImpl<>(resultList, pageable, query.fetchCount());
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
        var resultList = ticketList.stream()
                .map(ticket -> this.prepareTicketResponseDto(ticket, patientRegInfoDtoList))
                .collect(Collectors.toList());

        return new PageImpl<>(resultList);
    }

    private TicketResponse prepareTicketResponseDto(Ticket ticket, List<PatientRegInfoDto> patientRegInfoDtoList) {
        var patientRegInfoDto = patientRegInfoDtoList.stream()
                .filter(prid -> Objects.equals(prid.getPatientRegInfoBasicDto().getPatientRegId(), ticket.getPatientRegId()))
                .findFirst().get();
        return prepareTicketResponse(ticket, patientRegInfoDto);
    }

    public PatientRegInfoDto getPatientRegInfoDto(PatientRegistrationSearch patientRegistrationSearch) {
        return registrationSupport.getPatientRegInfo(patientRegistrationSearch);
    }

    public List<PatientRegInfoDto> getPatientRegInfoList(PatientRegistrationSearch patientRegistrationSearch) {
        return registrationSupport.getPatientRegInfoList(patientRegistrationSearch);
    }

    public byte[] generateRegistrationTicket(String id, String ticketType) throws Exception {

        InputStream reportFile = null;

        if (ticketType.equals("bn")) {
            reportFile = this.getClass().getResourceAsStream("/reports/jrxml/opd_registration_ticket_bn.jrxml");
        } else if (ticketType.equals("en")) {
            reportFile = this.getClass().getResourceAsStream("/reports/jrxml/opd_registration_ticket_en.jrxml");
        } else {
            return new byte[0];
        }
        TicketResponse ticketResponse = getTicketById(id);
//        String age = getAge(ticketResponse.getDob());
//        ticketResponse.getDob(this.getAge());
        Map<String, Object> params = new HashMap<>();

        InputStream somchLogo = this.getClass().getResourceAsStream("/reports/images/somch_logo.png");
        InputStream eGenerationLogo = this.getClass().getResourceAsStream("/reports/images/eGeneration.png");
        InputStream marsLogo = this.getClass().getResourceAsStream("/reports/images/mars.png");

        params.put("age",getAge(ticketResponse.getDob()));
        params.put("price",ticketResponse.getPrice().toString());
        params.put("somchLogo", ImageIO.read(somchLogo));
        params.put("eGenerationLogo", ImageIO.read(eGenerationLogo));
        params.put("marsLogo", ImageIO.read(marsLogo));
        params.put("ticketNo", ticketResponse.getTicketNcId());
        params.put("appointmentDate", DateUtility.getStringFromDateTime(LocalDateTime.now(), "dd-MM-yyyy"));
        params.put("preparedAt", DateUtility.getStringFromDateTime(LocalDateTime.now(), "dd-MM-yyyy, hh:mm a"));
        params.put("preparedBy", "system admin");

        JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JRBeanCollectionDataSource(Collections.singleton(ticketResponse)));

//        return reportService.generateByte(jasperBuildFileLocation, params, new JRBeanCollectionDataSource(Collections.singleton(ticketResponse)));

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }


    public boolean ticketValidityCheck(Ticket ticket) {
        //todo need to rewrite the service to check ticket Validity
        //Ticket ticket = entityValidationService.validateTicket(ticketId);
        if (!Objects.equals(ticket.getTicketStatus(), TicketStatus.Invalid)) {
            return true;
        }
        return false;
    }


    private static String getAge(String dob) {
        Period period = Period.between(LocalDate.parse("1980-10-07"), LocalDate.now());
        StringBuilder sb = new StringBuilder().append(period.getYears() + "Y ")
                .append(period.getMonths() + "M ")
                .append(period.getDays() + "D");
        return sb.toString();
    }

}
