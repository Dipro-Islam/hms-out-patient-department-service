package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.TicketSearchDto;
import co.egen.somch.opd.entity.QTicket;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.time.LocalDate;
import java.util.Objects;

public class TicketPredicateService {
  private static final QTicket ticket = QTicket.ticket;

  public static Predicate getTicketPredicate(TicketSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (Objects.nonNull(searchDto.getTicketStatus())) {
      builder.and(ticket.ticketStatus.eq(searchDto.getTicketStatus()));
    }
    if (Objects.nonNull(searchDto.getPatientRegId())) {
      builder.and(ticket.patientRegId.containsIgnoreCase(searchDto.getPatientRegId()));
    }
    if(null != searchDto.getPatientRegIdList() && !searchDto.getPatientRegIdList().isEmpty()) {
      builder.and(ticket.patientRegId.in(searchDto.getPatientRegIdList()));
    }
    if (Objects.nonNull(searchDto.getPhoneNumber())) {
      builder.and(ticket.phoneNumber.containsIgnoreCase(searchDto.getPhoneNumber()));
    }
    if (Objects.nonNull(searchDto.getDepartmentId())) {
      builder.and(ticket.departmentId.containsIgnoreCase(searchDto.getDepartmentId()));
    }
    if (Objects.nonNull(searchDto.getDepartmentName())) {
      builder.and(ticket.departmentName.containsIgnoreCase(searchDto.getDepartmentName()));
    }
    if (Objects.nonNull(searchDto.getTicketId())) {
      builder.and(ticket.id.containsIgnoreCase(searchDto.getTicketId()));
    }
    if(null != searchDto.getTicketIdList() && !searchDto.getTicketIdList().isEmpty()) {
      builder.and(ticket.id.in(searchDto.getTicketIdList()));
    }

    if (Objects.nonNull(searchDto.getTicketNcId())) {
      builder.and(ticket.ticketNcId.containsIgnoreCase(searchDto.getTicketNcId()));
    }
    if(null != searchDto.getTicketNcIdList() && !searchDto.getTicketNcIdList().isEmpty()) {
      builder.and(ticket.ticketNcId.in(searchDto.getTicketNcIdList()));
    }
    if (Objects.nonNull(searchDto.getFromDate()) && Objects.nonNull(searchDto.getToDate())) {
      builder.and(ticket.ticketDate.between(searchDto.getFromDate(), searchDto.getToDate()));
    } else {
      builder.and(ticket.ticketDate.eq(LocalDate.now()));
    }

    builder.and(ticket.enabled.eq(true));
    return builder;
  }
}
