package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.TicketSearchDto;
import co.egen.somch.opd.entity.QTicket;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;

import java.util.Objects;

public class TicketPredicateService {
  private static final QTicket ticket = QTicket.ticket;

  public static Predicate getTicketPredicate(TicketSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (Objects.nonNull(searchDto.getTicketTypeEnumKey())) {
      builder.and(ticket.ticketTypeEnumKey.eq(searchDto.getTicketTypeEnumKey()));
    }
    if (Objects.nonNull(searchDto.getPatientRegId())) {
      builder.and(ticket.patientRegId.containsIgnoreCase(searchDto.getPatientRegId()));
    }
    if(null != searchDto.getPatientRegIdList() && !searchDto.getPatientRegIdList().isEmpty()) {
      builder.and(ticket.patientRegId.in(searchDto.getPatientRegIdList()));
    }
    if (Objects.nonNull(searchDto.getDepartmentId())) {
      builder.and(ticket.departmentId.containsIgnoreCase(searchDto.getDepartmentId()));
    }
    if (Objects.nonNull(searchDto.getDepartmentName())) {
      builder.and(ticket.departmentName.containsIgnoreCase(searchDto.getDepartmentName()));
    }
    if (Objects.nonNull(searchDto.getTicketId())) {
      builder.and(ticket.ticketId.containsIgnoreCase(searchDto.getTicketId()));
    }
    if(null != searchDto.getTicketIdList() && !searchDto.getTicketIdList().isEmpty()) {
      builder.and(ticket.ticketId.in(searchDto.getTicketIdList()));
    }
    if (Objects.nonNull(searchDto.getFromDate()) && Objects.nonNull(searchDto.getToDate())) {
      builder.and(ticket.ticketDate.between(searchDto.getFromDate(), searchDto.getToDate()));
    }

    builder.and(ticket.enabled.eq(true));
    return builder;
  }
}
